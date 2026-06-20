package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduCourseEnroll;

/**
 * 课程报名Mapper接口
 *
 * @author ruoyi
 */
public interface EduCourseEnrollMapper
{
    public EduCourseEnroll selectEduCourseEnrollByEnrollId(Long enrollId);

    public EduCourseEnroll selectEduCourseEnrollByStudentCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    public List<EduCourseEnroll> selectEduCourseEnrollList(EduCourseEnroll eduCourseEnroll);

    public int insertEduCourseEnroll(EduCourseEnroll eduCourseEnroll);

    public int updateEduCourseEnroll(EduCourseEnroll eduCourseEnroll);

    public int updateEduCourseEnrollStatus(@Param("enrollId") Long enrollId, @Param("status") String status);

    public int deleteEduCourseEnrollByEnrollId(Long enrollId);

    public int deleteEduCourseEnrollByEnrollIds(Long[] enrollIds);

    public int updateCourseStudentCount(Long courseId);

    public int updateStudentCourseCount(Long studentId);
}
