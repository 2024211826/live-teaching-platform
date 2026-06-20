package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduCourse;

/**
 * 课程Mapper接口
 *
 * @author ruoyi
 */
public interface EduCourseMapper
{
    public EduCourse selectEduCourseByCourseId(Long courseId);

    public List<EduCourse> selectEduCourseList(EduCourse eduCourse);

    public int insertEduCourse(EduCourse eduCourse);

    public int updateEduCourse(EduCourse eduCourse);

    public int deleteEduCourseByCourseId(Long courseId);

    public int deleteEduCourseByCourseIds(Long[] courseIds);
}
