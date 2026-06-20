package com.ruoyi.education.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 直播聊天消息对象 edu_live_chat_message
 *
 * @author ruoyi
 */
public class EduLiveChatMessage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 消息ID */
    private Long messageId;

    /** 直播间ID */
    private Long roomId;

    /** 直播间名称 */
    @Excel(name = "直播间")
    private String roomName;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 学生ID */
    private Long studentId;

    /** 学生姓名 */
    @Excel(name = "学生")
    private String studentName;

    /** 发送人名称 */
    @Excel(name = "发送人")
    private String senderName;

    /** 发送人类型（student学生 teacher教师 admin管理员 system系统） */
    @Excel(name = "发送人类型", readConverterExp = "student=学生,teacher=教师,admin=管理员,system=系统")
    private String senderType;

    /** 消息类型（text文本 system系统） */
    @Excel(name = "消息类型", readConverterExp = "text=文本,system=系统")
    private String messageType;

    /** 消息内容 */
    @Excel(name = "消息内容")
    private String content;

    /** 状态（0正常 1隐藏） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=隐藏")
    private String status;

    /** IP地址 */
    @Excel(name = "IP地址")
    private String ipAddress;

    public Long getMessageId()
    {
        return messageId;
    }

    public void setMessageId(Long messageId)
    {
        this.messageId = messageId;
    }

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public String getRoomName()
    {
        return roomName;
    }

    public void setRoomName(String roomName)
    {
        this.roomName = roomName;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getStudentId()
    {
        return studentId;
    }

    public void setStudentId(Long studentId)
    {
        this.studentId = studentId;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public String getSenderName()
    {
        return senderName;
    }

    public void setSenderName(String senderName)
    {
        this.senderName = senderName;
    }

    public String getSenderType()
    {
        return senderType;
    }

    public void setSenderType(String senderType)
    {
        this.senderType = senderType;
    }

    public String getMessageType()
    {
        return messageType;
    }

    public void setMessageType(String messageType)
    {
        this.messageType = messageType;
    }

    public String getContent()
    {
        return content;
    }

    public void setContent(String content)
    {
        this.content = content;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getIpAddress()
    {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }
}
