package com.ruoyi.education.domain.vo.study;

import java.io.Serializable;
import java.util.List;
import com.ruoyi.education.domain.EduStudyRecord;

/**
 * 学生学习报告
 *
 * @author ruoyi
 */
public class StudentStudyReportVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private StudentStudySummaryVO summary;

    private List<EduStudyRecord> records;

    public StudentStudySummaryVO getSummary()
    {
        return summary;
    }

    public void setSummary(StudentStudySummaryVO summary)
    {
        this.summary = summary;
    }

    public List<EduStudyRecord> getRecords()
    {
        return records;
    }

    public void setRecords(List<EduStudyRecord> records)
    {
        this.records = records;
    }
}
