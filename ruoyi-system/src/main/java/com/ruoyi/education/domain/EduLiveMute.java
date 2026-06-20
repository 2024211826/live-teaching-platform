package com.ruoyi.education.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 直播禁言对象 edu_live_mute
 *
 * @author ruoyi
 */
public class EduLiveMute extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 禁言ID */
    private Long muteId;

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

    /** 被禁言人名称 */
    @Excel(name = "被禁言人")
    private String targetName;

    /** 禁言原因 */
    @Excel(name = "禁言原因")
    private String muteReason;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 状态（0生效 1解除 2过期） */
    @Excel(name = "状态", readConverterExp = "0=生效,1=解除,2=过期")
    private String status;

    public Long getMuteId()
    {
        return muteId;
    }

    public void setMuteId(Long muteId)
    {
        this.muteId = muteId;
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

    public String getTargetName()
    {
        return targetName;
    }

    public void setTargetName(String targetName)
    {
        this.targetName = targetName;
    }

    public String getMuteReason()
    {
        return muteReason;
    }

    public void setMuteReason(String muteReason)
    {
        this.muteReason = muteReason;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }
}
