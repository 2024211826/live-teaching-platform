package com.ruoyi.education.domain.vo.statistics;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 教师统计
 *
 * @author ruoyi
 */
public class TeacherStatisticsVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long teacherId;

    private String teacherNo;

    private String realName;

    private String status;

    private Long courseCount;

    private Long publishedCourseCount;

    private Long enrollCount;

    private Long liveRoomCount;

    private Long totalLiveViewers;

    private BigDecimal avgRating;

    public Long getTeacherId()
    {
        return teacherId;
    }

    public void setTeacherId(Long teacherId)
    {
        this.teacherId = teacherId;
    }

    public String getTeacherNo()
    {
        return teacherNo;
    }

    public void setTeacherNo(String teacherNo)
    {
        this.teacherNo = teacherNo;
    }

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Long getCourseCount()
    {
        return courseCount;
    }

    public void setCourseCount(Long courseCount)
    {
        this.courseCount = courseCount;
    }

    public Long getPublishedCourseCount()
    {
        return publishedCourseCount;
    }

    public void setPublishedCourseCount(Long publishedCourseCount)
    {
        this.publishedCourseCount = publishedCourseCount;
    }

    public Long getEnrollCount()
    {
        return enrollCount;
    }

    public void setEnrollCount(Long enrollCount)
    {
        this.enrollCount = enrollCount;
    }

    public Long getLiveRoomCount()
    {
        return liveRoomCount;
    }

    public void setLiveRoomCount(Long liveRoomCount)
    {
        this.liveRoomCount = liveRoomCount;
    }

    public Long getTotalLiveViewers()
    {
        return totalLiveViewers;
    }

    public void setTotalLiveViewers(Long totalLiveViewers)
    {
        this.totalLiveViewers = totalLiveViewers;
    }

    public BigDecimal getAvgRating()
    {
        return avgRating;
    }

    public void setAvgRating(BigDecimal avgRating)
    {
        this.avgRating = avgRating;
    }
}
