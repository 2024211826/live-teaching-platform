package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduCourseEnroll;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;

/**
 * 课程报名Service接口
 *
 * @author ruoyi
 */
public interface IEduCourseEnrollService
{
    public EduCourseEnroll selectEduCourseEnrollByEnrollId(Long enrollId);

    public EduCourseEnroll selectEduCourseEnrollByStudentCourse(Long studentId, Long courseId);

    public List<EduCourseEnroll> selectEduCourseEnrollList(EduCourseEnroll eduCourseEnroll);

    public CourseAccessResult checkCourseAccess(Long studentId, Long courseId);

    public EduCourseEnroll enrollCourse(Long studentId, Long courseId, String enrollType);

    public int insertEduCourseEnroll(EduCourseEnroll eduCourseEnroll);

    public int updateEduCourseEnroll(EduCourseEnroll eduCourseEnroll);

    public int updateEduCourseEnrollStatus(Long enrollId, String status);

    public int deleteEduCourseEnrollByEnrollIds(Long[] enrollIds);

    public int deleteEduCourseEnrollByEnrollId(Long enrollId);
}

