package com.ruoyi.web.controller.education.live.websocket;

/**
 * 直播WebSocket客户端连接信息
 *
 * @author ruoyi
 */
public class LiveSocketClientInfo
{
    private final Long roomId;
    private final Long userId;
    private final Long studentId;
    private final String senderName;
    private final String senderType;

    public LiveSocketClientInfo(Long roomId, Long userId, Long studentId, String senderName, String senderType)
    {
        this.roomId = roomId;
        this.userId = userId;
        this.studentId = studentId;
        this.senderName = senderName;
        this.senderType = senderType;
    }

    public Long getRoomId()
    {
        return roomId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public Long getStudentId()
    {
        return studentId;
    }

    public String getSenderName()
    {
        return senderName;
    }

    public String getSenderType()
    {
        return senderType;
    }
}
