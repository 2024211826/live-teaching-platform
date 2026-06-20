package com.ruoyi.education.domain.vo.statistics;

import java.io.Serializable;

/**
 * 学生统计
 *
 * @author ruoyi
 */
public class StudentStatisticsVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long studentId;

    private String studentNo;

    private String realName;

    private String memberLevel;

    private String status;

    private Long enrollCount;

    private Long studyCourseCount;

    private Long completedCount;

    private Long totalStudyDuration;

    private Long totalLiveWatchDuration;

    public Long getStudentId()
    {
        return studentId;
    }

    public void setStudentId(Long studentId)
    {
        this.studentId = studentId;
    }

    public String getStudentNo()
    {
        return studentNo;
    }

    public void setStudentNo(String studentNo)
    {
        this.studentNo = studentNo;
    }

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public String getMemberLevel()
    {
        return memberLevel;
    }

    public void setMemberLevel(String memberLevel)
    {
        this.memberLevel = memberLevel;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Long getEnrollCount()
    {
        return enrollCount;
    }

    public void setEnrollCount(Long enrollCount)
    {
        this.enrollCount = enrollCount;
    }

    public Long getStudyCourseCount()
    {
        return studyCourseCount;
    }

    public void setStudyCourseCount(Long studyCourseCount)
    {
        this.studyCourseCount = studyCourseCount;
    }

    public Long getCompletedCount()
    {
        return completedCount;
    }

    public void setCompletedCount(Long completedCount)
    {
        this.completedCount = completedCount;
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
}
