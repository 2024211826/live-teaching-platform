package com.ruoyi.education.service.impl.course;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.mapper.EduCourseMapper;
import com.ruoyi.education.service.course.IEduCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 课程Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduCourseServiceImpl implements IEduCourseService
{
    @Autowired
    private EduCourseMapper eduCourseMapper;

    @Override
    public EduCourse selectEduCourseByCourseId(Long courseId)
    {
        return eduCourseMapper.selectEduCourseByCourseId(courseId);
    }

    @Override
    public List<EduCourse> selectEduCourseList(EduCourse eduCourse)
    {
        return eduCourseMapper.selectEduCourseList(eduCourse);
    }

    @Override
    public int insertEduCourse(EduCourse eduCourse)
    {
        eduCourse.setCreateTime(DateUtils.getNowDate());
        if (eduCourse.getStatus() == null)
        {
            eduCourse.setStatus(EduStatusConstants.COURSE_DRAFT);
        }
        if (eduCourse.getIsFree() == null)
        {
            eduCourse.setIsFree(EduStatusConstants.NO);
        }
        if (eduCourse.getDuration() == null)
        {
            eduCourse.setDuration(0);
        }
        if (eduCourse.getLessonCount() == null)
        {
            eduCourse.setLessonCount(0);
        }
        if (eduCourse.getStudentCount() == null)
        {
            eduCourse.setStudentCount(0);
        }
        if (eduCourse.getViewCount() == null)
        {
            eduCourse.setViewCount(0);
        }
        return eduCourseMapper.insertEduCourse(eduCourse);
    }

    @Override
    public int updateEduCourse(EduCourse eduCourse)
    {
        eduCourse.setUpdateTime(DateUtils.getNowDate());
        return eduCourseMapper.updateEduCourse(eduCourse);
    }

    @Override
    public int deleteEduCourseByCourseIds(Long[] courseIds)
    {
        return eduCourseMapper.deleteEduCourseByCourseIds(courseIds);
    }

    @Override
    public int deleteEduCourseByCourseId(Long courseId)
    {
        return eduCourseMapper.deleteEduCourseByCourseId(courseId);
    }
}


