package com.ruoyi.web.controller.education.live;

import com.ruoyi.education.domain.EduLiveChatMessage;
import com.ruoyi.web.controller.education.live.websocket.LiveChatMessageHandler;
import com.ruoyi.web.controller.education.live.websocket.LiveSocketClientInfo;
import com.ruoyi.web.controller.education.live.websocket.LiveSocketMessageUtils;
import com.ruoyi.web.controller.education.live.websocket.LiveSocketSessionManager;
import jakarta.websocket.CloseReason;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.PathParam;
import jakarta.websocket.server.ServerEndpoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播间WebSocket互动通道
 *
 * @author ruoyi
 */
@Component
@ServerEndpoint("/ws/live/{roomId}")
public class EduLiveRoomWebSocket
{
    private static LiveSocketSessionManager sessionManager;

    private static LiveChatMessageHandler chatMessageHandler;

    @Autowired
    public void setSessionManager(LiveSocketSessionManager sessionManager)
    {
        EduLiveRoomWebSocket.sessionManager = sessionManager;
    }

    @Autowired
    public void setChatMessageHandler(LiveChatMessageHandler chatMessageHandler)
    {
        EduLiveRoomWebSocket.chatMessageHandler = chatMessageHandler;
    }

    @OnOpen
    public void onOpen(Session session, @PathParam("roomId") String roomIdText)
    {
        Long roomId = LiveSocketMessageUtils.toLong(roomIdText);
        if (roomId == null)
        {
            sessionManager.sendError(session, "直播间ID不正确");
            sessionManager.closeSession(session, CloseReason.CloseCodes.CANNOT_ACCEPT, "直播间ID不正确");
            return;
        }
        try
        {
            sessionManager.open(session, roomId);
        }
        catch (Exception e)
        {
            sessionManager.sendError(session, e.getMessage());
            sessionManager.closeSession(session, CloseReason.CloseCodes.CANNOT_ACCEPT, e.getMessage());
        }
    }

    @OnMessage
    public void onMessage(String message, Session session, @PathParam("roomId") String roomIdText)
    {
        Long roomId = LiveSocketMessageUtils.toLong(roomIdText);
        LiveSocketClientInfo client = sessionManager.getClient(session);
        if (roomId == null || client == null)
        {
            sessionManager.sendError(session, "连接信息已失效，请重新进入直播间");
            return;
        }

        try
        {
            EduLiveChatMessage chatMessage = chatMessageHandler.handleTextMessage(roomId, client, message, session);
            sessionManager.broadcastMessage(roomId, chatMessage);
        }
        catch (Exception e)
        {
            sessionManager.sendError(session, e.getMessage());
        }
    }

    @OnClose
    public void onClose(Session session, @PathParam("roomId") String roomIdText)
    {
        sessionManager.close(session, LiveSocketMessageUtils.toLong(roomIdText));
    }

    @OnError
    public void onError(Session session, Throwable error)
    {
        if (session != null && session.isOpen() && error != null)
        {
            sessionManager.sendError(session, error.getMessage());
        }
    }
}
