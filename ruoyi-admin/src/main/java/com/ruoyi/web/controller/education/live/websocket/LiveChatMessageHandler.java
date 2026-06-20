package com.ruoyi.web.controller.education.live.websocket;

import java.util.Map;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLiveChatMessage;
import com.ruoyi.education.domain.EduLiveMute;
import com.ruoyi.education.service.live.IEduLiveChatMessageService;
import jakarta.websocket.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播聊天消息处理
 *
 * @author ruoyi
 */
@Component
public class LiveChatMessageHandler
{
    @Autowired
    private IEduLiveChatMessageService chatMessageService;

    @Autowired
    private LiveMuteChecker liveMuteChecker;

    public EduLiveChatMessage handleTextMessage(Long roomId, LiveSocketClientInfo client, String message, Session session)
    {
        Map<String, Object> payload = LiveSocketMessageUtils.parsePayload(message);
        String content = LiveSocketMessageUtils.firstText(payload, "content", "message", "text");
        if (StringUtils.isBlank(content))
        {
            throw new ServiceException("消息内容不能为空");
        }

        Long userId = client.getUserId();
        Long studentId = client.getStudentId();
        EduLiveMute mute = liveMuteChecker.selectActiveMute(roomId, userId, studentId);
        if (mute != null)
        {
            throw new ServiceException(StringUtils.defaultIfBlank(mute.getMuteReason(), "当前已被禁言，暂不能发送消息"));
        }

        EduLiveChatMessage chatMessage = new EduLiveChatMessage();
        chatMessage.setRoomId(roomId);
        chatMessage.setUserId(userId);
        chatMessage.setStudentId(studentId);
        chatMessage.setSenderName(client.getSenderName());
        chatMessage.setSenderType(client.getSenderType());
        chatMessage.setMessageType("text");
        chatMessage.setContent(content);
        chatMessage.setStatus(EduStatusConstants.LIVE_MESSAGE_NORMAL);
        chatMessageService.insertEduLiveChatMessage(chatMessage);

        EduLiveChatMessage savedMessage = chatMessageService.selectEduLiveChatMessageByMessageId(chatMessage.getMessageId());
        return savedMessage == null ? chatMessage : savedMessage;
    }
}

