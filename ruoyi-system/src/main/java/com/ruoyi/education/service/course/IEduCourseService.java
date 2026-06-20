package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduCourse;

/**
 * 课程Service接口
 *
 * @author ruoyi
 */
public interface IEduCourseService
{
    public EduCourse selectEduCourseByCourseId(Long courseId);

    public List<EduCourse> selectEduCourseList(EduCourse eduCourse);

    public int insertEduCourse(EduCourse eduCourse);

    public int updateEduCourse(EduCourse eduCourse);

    public int deleteEduCourseByCourseIds(Long[] courseIds);

    public int deleteEduCourseByCourseId(Long courseId);
}

