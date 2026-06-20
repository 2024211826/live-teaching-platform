package com.ruoyi.education.domain.vo.statistics;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 直播统计
 *
 * @author ruoyi
 */
public class LiveStatisticsVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long roomId;

    private String roomName;

    private String courseName;

    private String teacherName;

    private String status;

    private Date startTime;

    private Integer currentViewers;

    private Integer maxViewers;

    private Integer totalViewers;

    private Long enterCount;

    private Long totalWatchDuration;

    private BigDecimal avgWatchDuration;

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

    public String getCourseName()
    {
        return courseName;
    }

    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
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

    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Integer getCurrentViewers()
    {
        return currentViewers;
    }

    public void setCurrentViewers(Integer currentViewers)
    {
        this.currentViewers = currentViewers;
    }

    public Integer getMaxViewers()
    {
        return maxViewers;
    }

    public void setMaxViewers(Integer maxViewers)
    {
        this.maxViewers = maxViewers;
    }

    public Integer getTotalViewers()
    {
        return totalViewers;
    }

    public void setTotalViewers(Integer totalViewers)
    {
        this.totalViewers = totalViewers;
    }

    public Long getEnterCount()
    {
        return enterCount;
    }

    public void setEnterCount(Long enterCount)
    {
        this.enterCount = enterCount;
    }

    public Long getTotalWatchDuration()
    {
        return totalWatchDuration;
    }

    public void setTotalWatchDuration(Long totalWatchDuration)
    {
        this.totalWatchDuration = totalWatchDuration;
    }

    public BigDecimal getAvgWatchDuration()
    {
        return avgWatchDuration;
    }

    public void setAvgWatchDuration(BigDecimal avgWatchDuration)
    {
        this.avgWatchDuration = avgWatchDuration;
    }
}
