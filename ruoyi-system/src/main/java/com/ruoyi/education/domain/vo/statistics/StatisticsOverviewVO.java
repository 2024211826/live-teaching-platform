package com.ruoyi.education.domain.vo.statistics;

import java.io.Serializable;

/**
 * 教学统计总览
 *
 * @author ruoyi
 */
public class StatisticsOverviewVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long studentCount;

    private Long teacherCount;

    private Long courseCount;

    private Long publishedCourseCount;

    private Long liveRoomCount;

    private Long livingRoomCount;

    private Long todayLiveCount;

    private Long enrollCount;

    private Long totalStudyDuration;

    private Long totalLiveWatchDuration;

    private Long totalLiveViewers;

    public Long getStudentCount()
    {
        return studentCount;
    }

    public void setStudentCount(Long studentCount)
    {
        this.studentCount = studentCount;
    }

    public Long getTeacherCount()
    {
        return teacherCount;
    }

    public void setTeacherCount(Long teacherCount)
    {
        this.teacherCount = teacherCount;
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

    public Long getLiveRoomCount()
    {
        return liveRoomCount;
    }

    public void setLiveRoomCount(Long liveRoomCount)
    {
        this.liveRoomCount = liveRoomCount;
    }

    public Long getLivingRoomCount()
    {
        return livingRoomCount;
    }

    public void setLivingRoomCount(Long livingRoomCount)
    {
        this.livingRoomCount = livingRoomCount;
    }

    public Long getTodayLiveCount()
    {
        return todayLiveCount;
    }

    public void setTodayLiveCount(Long todayLiveCount)
    {
        this.todayLiveCount = todayLiveCount;
    }

    public Long getEnrollCount()
    {
        return enrollCount;
    }

    public void setEnrollCount(Long enrollCount)
    {
        this.enrollCount = enrollCount;
    }

    public Long getTotalStudyDuration()
    {
        return totalStudyDuration;
    }

    public void setTotalStudyDuration(Long totalStudyDuration)
    {
        this.totalStudyDuration = totalStudyDuration;
    }

    public Long getTotalLiveWatchDuration()
    {
        return totalLiveWatchDuration;
    }

    public void setTotalLiveWatchDuration(Long totalLiveWatchDuration)
    {
        this.totalLiveWatchDuration = totalLiveWatchDuration;
    }

    public Long getTotalLiveViewers()
    {
        return totalLiveViewers;
    }

    public void setTotalLiveViewers(Long totalLiveViewers)
    {
        this.totalLiveViewers = totalLiveViewers;
    }
}
