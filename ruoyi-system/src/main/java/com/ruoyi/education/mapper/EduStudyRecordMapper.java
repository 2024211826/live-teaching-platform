package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.domain.vo.study.CourseStudySummaryVO;
import com.ruoyi.education.domain.vo.study.StudentStudySummaryVO;

/**
 * 学习记录Mapper接口
 *
 * @author ruoyi
 */
public interface EduStudyRecordMapper
{
    public EduStudyRecord selectEduStudyRecordByRecordId(Long recordId);

    public EduStudyRecord selectEduStudyRecordByStudentLesson(@Param("studentId") Long studentId, @Param("lessonId") Long lessonId);

    public EduStudyRecord selectEduStudyRecordByStudentCourseWithoutLesson(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    public List<EduStudyRecord> selectEduStudyRecordList(EduStudyRecord eduStudyRecord);

    public List<Long> selectStudentIdsByRecordIds(Long[] recordIds);

    public StudentStudySummaryVO selectStudentStudySummary(Long studentId);

    public CourseStudySummaryVO selectCourseStudySummary(Long courseId);

    public int updateStudentStudySummary(Long studentId);

    public int insertEduStudyRecord(EduStudyRecord eduStudyRecord);

    public int updateEduStudyRecord(EduStudyRecord eduStudyRecord);

    public int deleteEduStudyRecordByRecordId(Long recordId);

    public int deleteEduStudyRecordByRecordIds(Long[] recordIds);
}
