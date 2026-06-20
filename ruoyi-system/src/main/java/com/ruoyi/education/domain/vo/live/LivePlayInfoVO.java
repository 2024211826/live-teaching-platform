package com.ruoyi.education.domain.vo.live;

import java.io.Serializable;
import java.util.Date;

/**
 * 学生端直播播放信息
 *
 * @author ruoyi
 */
public class LivePlayInfoVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long roomId;

    private String roomName;

    private Long courseId;

    private String courseName;

    private Long teacherId;

    private String teacherName;

    private String status;

    private String liveType;

    private String playUrl;

    private Long streamExpireAt;

    private Date streamExpireTime;

    private String recordUrl;

    private Integer currentViewers;

    private Integer totalViewers;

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

    public Long getCourseId()
    {
        return courseId;
    }

    public void setCourseId(Long courseId)
    {
        this.courseId = courseId;
    }

    public String getCourseName()
    {
        return courseName;
    }

    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
    }

    public Long getTeacherId()
    {
        return teacherId;
    }

    public void setTeacherId(Long teacherId)
    {
        this.teacherId = teacherId;
    }

    public String getTeacherName()
    {
        return teacherName;
    }

    public void setTeacherName(String teacherName)
    {
        this.teacherName = teacherName;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getLiveType()
    {
        return liveType;
    }

    public void setLiveType(String liveType)
    {
        this.liveType = liveType;
    }

    public String getPlayUrl()
    {
        return playUrl;
    }

    public void setPlayUrl(String playUrl)
    {
        this.playUrl = playUrl;
    }

    public Long getStreamExpireAt()
    {
        return streamExpireAt;
    }

    public void setStreamExpireAt(Long streamExpireAt)
    {
        this.streamExpireAt = streamExpireAt;
    }

    public Date getStreamExpireTime()
    {
        return streamExpireTime;
    }

    public void setStreamExpireTime(Date streamExpireTime)
    {
        this.streamExpireTime = streamExpireTime;
    }

    public String getRecordUrl()
    {
        return recordUrl;
    }

    public void setRecordUrl(String recordUrl)
    {
        this.recordUrl = recordUrl;
    }

    public Integer getCurrentViewers()
    {
        return currentViewers;
    }

    public void setCurrentViewers(Integer currentViewers)
    {
        this.currentViewers = currentViewers;
    }

    public Integer getTotalViewers()
    {
        return totalViewers;
    }

    public void setTotalViewers(Integer totalViewers)
    {
        this.totalViewers = totalViewers;
    }
}
