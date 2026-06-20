package com.ruoyi.web.controller.education.live.websocket;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.domain.EduLiveChatMessage;
import com.ruoyi.education.domain.vo.live.LiveOnlineInfoVO;
import com.ruoyi.education.service.impl.live.LivePresenceService;
import jakarta.websocket.CloseReason;
import jakarta.websocket.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播WebSocket会话管理
 *
 * @author ruoyi
 */
@Component
public class LiveSocketSessionManager
{
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private final Map<Long, Set<Session>> roomSessions = new ConcurrentHashMap<>();

    private final Map<String, LiveSocketClientInfo> clients = new ConcurrentHashMap<>();

    @Autowired
    private LiveSocketAuthService liveSocketAuthService;

    @Autowired
    private LiveSocketAccessService liveSocketAccessService;

    @Autowired
    private LivePresenceService livePresenceService;

    public LiveSocketClientInfo open(Session session, Long roomId)
    {
        LiveSocketClientInfo client = liveSocketAuthService.authenticate(roomId, session);
        liveSocketAccessService.validate(roomId, client);
        clients.put(session.getId(), client);
        roomSessions.computeIfAbsent(roomId, key -> ConcurrentHashMap.newKeySet()).add(session);
        try
        {
            int onlineCount = getOnlineCount(roomId);
            if (isStudent(client))
            {
                livePresenceService.viewerOnline(roomId, client.getStudentId(), client.getUserId(), onlineCount);
            }
            sendConnected(session, roomId);
            broadcastOnline(roomId);
        }
        catch (RuntimeException e)
        {
            clients.remove(session.getId());
            removeLocalSession(session, roomId);
            throw e;
        }
        return client;
    }

    public void close(Session session, Long fallbackRoomId)
    {
        LiveSocketClientInfo client = clients.remove(session.getId());
        Long realRoomId = client == null ? fallbackRoomId : client.getRoomId();
        if (realRoomId == null)
        {
            return;
        }

        removeLocalSession(session, realRoomId);
        int onlineCount = getOnlineCount(realRoomId);
        if (isStudent(client))
        {
            if (hasActiveStudentConnection(realRoomId, client))
            {
                livePresenceService.syncViewerOnlineCount(realRoomId, onlineCount);
            }
            else
            {
                livePresenceService.viewerOffline(realRoomId, client.getStudentId(), client.getUserId(), onlineCount);
            }
        }
        broadcastOnline(realRoomId);
    }

    public LiveSocketClientInfo getClient(Session session)
    {
        return session == null ? null : clients.get(session.getId());
    }

    public LiveOnlineInfoVO getOnlineInfo(Long roomId)
    {
        LiveOnlineInfoVO result = new LiveOnlineInfoVO();
        result.setRoomId(roomId);
        result.setOnlineCount(getOnlineCount(roomId));
        result.setUserCount(getDistinctUserCount(roomId));
        result.setStudentCount(getDistinctStudentCount(roomId));
        return result;
    }

    public boolean hasActiveStudentConnection(Long roomId, Long studentId, Long userId)
    {
        Set<Session> sessions = roomSessions.get(roomId);
        if (sessions == null || studentId == null)
        {
            return false;
        }
        sessions.removeIf(item -> item == null || !item.isOpen());
        for (Session item : sessions)
        {
            LiveSocketClientInfo client = clients.get(item.getId());
            if (isStudent(client) && equalsLong(client.getStudentId(), studentId)
                    && equalsLong(client.getUserId(), userId))
            {
                return true;
            }
        }
        return false;
    }

    public void broadcastMessage(Long roomId, EduLiveChatMessage chatMessage)
    {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "message");
        event.put("message", chatMessage);
        event.put("onlineCount", getOnlineCount(roomId));
        broadcast(roomId, event);
    }

    public void broadcastOnline(Long roomId)
    {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "online");
        event.put("roomId", roomId);
        event.put("onlineCount", getOnlineCount(roomId));
        broadcast(roomId, event);
    }

    public void sendConnected(Session session, Long roomId)
    {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "connected");
        event.put("roomId", roomId);
        event.put("onlineCount", getOnlineCount(roomId));
        sendJson(session, event);
    }

    public void sendError(Session session, String message)
    {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "error");
        event.put("message", StringUtils.defaultIfBlank(message, "消息发送失败"));
        sendJson(session, event);
    }

    public void closeSession(Session session, CloseReason.CloseCode code, String reason)
    {
        try
        {
            session.close(new CloseReason(code, reason));
        }
        catch (Exception ignored)
        {
        }
    }

    private void broadcast(Long roomId, Map<String, Object> event)
    {
        Set<Session> sessions = roomSessions.get(roomId);
        if (sessions == null || sessions.isEmpty())
        {
            return;
        }
        try
        {
            String text = OBJECT_MAPPER.writeValueAsString(event);
            sessions.removeIf(item -> item == null || !item.isOpen());
            for (Session item : sessions)
            {
                sendText(item, text);
            }
        }
        catch (Exception ignored)
        {
        }
    }

    private void sendJson(Session session, Map<String, Object> event)
    {
        try
        {
            sendText(session, OBJECT_MAPPER.writeValueAsString(event));
        }
        catch (Exception ignored)
        {
        }
    }

    private void sendText(Session session, String text)
    {
        if (session == null || !session.isOpen())
        {
            return;
        }
        synchronized (session)
        {
            try
            {
                session.getBasicRemote().sendText(text);
            }
            catch (IOException ignored)
            {
            }
        }
    }

    private int getOnlineCount(Long roomId)
    {
        return getDistinctStudentCount(roomId);
    }

    private boolean hasActiveStudentConnection(Long roomId, LiveSocketClientInfo targetClient)
    {
        return isStudent(targetClient)
                && hasActiveStudentConnection(roomId, targetClient.getStudentId(), targetClient.getUserId());
    }

    private int getDistinctUserCount(Long roomId)
    {
        Set<Session> sessions = roomSessions.get(roomId);
        if (sessions == null)
        {
            return 0;
        }
        sessions.removeIf(item -> item == null || !item.isOpen());
        Set<Long> userIds = new HashSet<>();
        for (Session item : sessions)
        {
            LiveSocketClientInfo client = clients.get(item.getId());
            if (client != null && client.getUserId() != null)
            {
                userIds.add(client.getUserId());
            }
        }
        return userIds.size();
    }

    private int getDistinctStudentCount(Long roomId)
    {
        Set<Session> sessions = roomSessions.get(roomId);
        if (sessions == null)
        {
            return 0;
        }
        sessions.removeIf(item -> item == null || !item.isOpen());
        Set<Long> studentIds = new HashSet<>();
        for (Session item : sessions)
        {
            LiveSocketClientInfo client = clients.get(item.getId());
            if (isStudent(client) && client.getStudentId() != null)
            {
                studentIds.add(client.getStudentId());
            }
        }
        return studentIds.size();
    }

    private void removeLocalSession(Session session, Long roomId)
    {
        Set<Session> sessions = roomSessions.get(roomId);
        if (sessions == null)
        {
            return;
        }
        sessions.remove(session);
        if (sessions.isEmpty())
        {
            roomSessions.remove(roomId);
        }
    }

    private boolean isStudent(LiveSocketClientInfo client)
    {
        return client != null && "student".equals(client.getSenderType());
    }

    private boolean equalsLong(Long left, Long right)
    {
        return left == null ? right == null : left.equals(right);
    }
}
