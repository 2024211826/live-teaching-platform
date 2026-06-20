package com.ruoyi.education.domain.vo.study;

import java.io.Serializable;

/**
 * 学生学习汇总
 *
 * @author ruoyi
 */
public class StudentStudySummaryVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long totalStudyDuration;

    private Long recordCount;

    private Long courseCount;

    private Long completedCount;

    public Long getTotalStudyDuration()
    {
        return totalStudyDuration;
    }

    public void setTotalStudyDuration(Long totalStudyDuration)
    {
        this.totalStudyDuration = totalStudyDuration;
    }

    public Long getRecordCount()
    {
        return recordCount;
    }

    public void setRecordCount(Long recordCount)
    {
        this.recordCount = recordCount;
    }

    public Long getCourseCount()
    {
        return courseCount;
    }

    public void setCourseCount(Long courseCount)
    {
        this.courseCount = courseCount;
    }

    public Long getCompletedCount()
    {
        return completedCount;
    }

    public void setCompletedCount(Long completedCount)
    {
        this.completedCount = completedCount;
    }
}
