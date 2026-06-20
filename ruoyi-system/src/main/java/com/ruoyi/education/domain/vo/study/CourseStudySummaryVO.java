package com.ruoyi.education.domain.vo.study;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 课程学习汇总
 *
 * @author ruoyi
 */
public class CourseStudySummaryVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long studentCount;

    private Long completedRecordCount;

    private Long completedStudentCount;

    private BigDecimal avgProgress;

    public Long getStudentCount()
    {
        return studentCount;
    }

    public void setStudentCount(Long studentCount)
    {
        this.studentCount = studentCount;
    }

    public Long getCompletedRecordCount()
    {
        return completedRecordCount;
    }

    public void setCompletedRecordCount(Long completedRecordCount)
    {
        this.completedRecordCount = completedRecordCount;
    }

    public Long getCompletedStudentCount()
    {
        return completedStudentCount;
    }

    public void setCompletedStudentCount(Long completedStudentCount)
    {
        this.completedStudentCount = completedStudentCount;
    }

    public BigDecimal getAvgProgress()
    {
        return avgProgress;
    }

    public void setAvgProgress(BigDecimal avgProgress)
    {
        this.avgProgress = avgProgress;
    }
}
