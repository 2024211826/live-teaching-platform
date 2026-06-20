package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.domain.vo.study.CourseStudySummaryVO;
import com.ruoyi.education.domain.vo.study.StudentStudySummaryVO;

/**
 * 学习记录Service接口
 *
 * @author ruoyi
 */
public interface IEduStudyRecordService
{
    public EduStudyRecord selectEduStudyRecordByRecordId(Long recordId);

    public List<EduStudyRecord> selectEduStudyRecordList(EduStudyRecord eduStudyRecord);

    public StudentStudySummaryVO selectStudentStudySummary(Long studentId);

    public CourseStudySummaryVO selectCourseStudySummary(Long courseId);

    public int saveOrUpdateEduStudyRecord(EduStudyRecord eduStudyRecord);

    public int insertEduStudyRecord(EduStudyRecord eduStudyRecord);

    public int updateEduStudyRecord(EduStudyRecord eduStudyRecord);

    public int deleteEduStudyRecordByRecordIds(Long[] recordIds);

    public int deleteEduStudyRecordByRecordId(Long recordId);
}

