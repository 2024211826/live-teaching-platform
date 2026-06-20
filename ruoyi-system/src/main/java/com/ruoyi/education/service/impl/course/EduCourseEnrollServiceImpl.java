package com.ruoyi.education.service.impl.course;

import java.util.Date;
import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduCourseEnroll;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.mapper.EduCourseEnrollMapper;
import com.ruoyi.education.mapper.EduCourseMapper;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 课程报名Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduCourseEnrollServiceImpl implements IEduCourseEnrollService
{
    @Autowired
    private EduCourseEnrollMapper eduCourseEnrollMapper;

    @Autowired
    private EduCourseMapper eduCourseMapper;

    @Override
    public EduCourseEnroll selectEduCourseEnrollByEnrollId(Long enrollId)
    {
        return eduCourseEnrollMapper.selectEduCourseEnrollByEnrollId(enrollId);
    }

    @Override
    public EduCourseEnroll selectEduCourseEnrollByStudentCourse(Long studentId, Long courseId)
    {
        return eduCourseEnrollMapper.selectEduCourseEnrollByStudentCourse(studentId, courseId);
    }

    @Override
    public List<EduCourseEnroll> selectEduCourseEnrollList(EduCourseEnroll eduCourseEnroll)
    {
        return eduCourseEnrollMapper.selectEduCourseEnrollList(eduCourseEnroll);
    }

    @Override
    public CourseAccessResult checkCourseAccess(Long studentId, Long courseId)
    {
        EduCourse course = eduCourseMapper.selectEduCourseByCourseId(courseId);
        if (course == null)
        {
            return CourseAccessResult.denied("课程不存在");
        }
        if (!EduStatusConstants.COURSE_PUBLISHED.equals(course.getStatus()))
        {
            return CourseAccessResult.denied("课程未发布");
        }
        if (EduStatusConstants.YES.equals(course.getIsFree()))
        {
            return CourseAccessResult.allowed("免费课程");
        }
        EduCourseEnroll enroll = eduCourseEnrollMapper.selectEduCourseEnrollByStudentCourse(studentId, courseId);
        if (enroll == null)
        {
            return CourseAccessResult.denied("未报名或未授权");
        }
        if (!EduStatusConstants.ENROLL_ACTIVE.equals(enroll.getStatus()))
        {
            return CourseAccessResult.denied("报名记录不可用");
        }
        Date expireTime = enroll.getExpireTime();
        if (expireTime != null && expireTime.before(DateUtils.getNowDate()))
        {
            return CourseAccessResult.denied("报名已过期");
        }
        return CourseAccessResult.allowed("已报名", enroll);
    }

    @Override
    @Transactional
    public EduCourseEnroll enrollCourse(Long studentId, Long courseId, String enrollType)
    {
        EduCourse course = eduCourseMapper.selectEduCourseByCourseId(courseId);
        if (course == null || !EduStatusConstants.COURSE_PUBLISHED.equals(course.getStatus()))
        {
            throw new ServiceException("课程不存在或未发布");
        }
        EduCourseEnroll oldEnroll = eduCourseEnrollMapper.selectEduCourseEnrollByStudentCourse(studentId, courseId);
        if (oldEnroll != null)
        {
            if (!EduStatusConstants.ENROLL_ACTIVE.equals(oldEnroll.getStatus()))
            {
                oldEnroll.setStatus(EduStatusConstants.ENROLL_ACTIVE);
                oldEnroll.setUpdateTime(DateUtils.getNowDate());
                eduCourseEnrollMapper.updateEduCourseEnroll(oldEnroll);
                refreshSummary(studentId, courseId);
            }
            return oldEnroll;
        }
        EduCourseEnroll enroll = new EduCourseEnroll();
        enroll.setStudentId(studentId);
        enroll.setCourseId(courseId);
        enroll.setEnrollType(enrollType == null ? (EduStatusConstants.YES.equals(course.getIsFree())
                ? EduStatusConstants.ENROLL_TYPE_FREE : EduStatusConstants.ENROLL_TYPE_MANUAL) : enrollType);
        enroll.setStatus(EduStatusConstants.ENROLL_ACTIVE);
        enroll.setCreateTime(DateUtils.getNowDate());
        eduCourseEnrollMapper.insertEduCourseEnroll(enroll);
        refreshSummary(studentId, courseId);
        return enroll;
    }

    @Override
    @Transactional
    public int insertEduCourseEnroll(EduCourseEnroll eduCourseEnroll)
    {
        eduCourseEnroll.setCreateTime(DateUtils.getNowDate());
        if (eduCourseEnroll.getEnrollType() == null)
        {
            eduCourseEnroll.setEnrollType(EduStatusConstants.ENROLL_TYPE_MANUAL);
        }
        if (eduCourseEnroll.getStatus() == null)
        {
            eduCourseEnroll.setStatus(EduStatusConstants.ENROLL_ACTIVE);
        }
        int rows = eduCourseEnrollMapper.insertEduCourseEnroll(eduCourseEnroll);
        refreshSummary(eduCourseEnroll.getStudentId(), eduCourseEnroll.getCourseId());
        return rows;
    }

    @Override
    @Transactional
    public int updateEduCourseEnroll(EduCourseEnroll eduCourseEnroll)
    {
        EduCourseEnroll old = eduCourseEnrollMapper.selectEduCourseEnrollByEnrollId(eduCourseEnroll.getEnrollId());
        eduCourseEnroll.setUpdateTime(DateUtils.getNowDate());
        int rows = eduCourseEnrollMapper.updateEduCourseEnroll(eduCourseEnroll);
        if (old != null)
        {
            refreshSummary(old.getStudentId(), old.getCourseId());
        }
        refreshSummary(eduCourseEnroll.getStudentId(), eduCourseEnroll.getCourseId());
        return rows;
    }

    @Override
    @Transactional
    public int updateEduCourseEnrollStatus(Long enrollId, String status)
    {
        EduCourseEnroll enroll = eduCourseEnrollMapper.selectEduCourseEnrollByEnrollId(enrollId);
        int rows = eduCourseEnrollMapper.updateEduCourseEnrollStatus(enrollId, status);
        if (enroll != null)
        {
            refreshSummary(enroll.getStudentId(), enroll.getCourseId());
        }
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduCourseEnrollByEnrollIds(Long[] enrollIds)
    {
        for (Long enrollId : enrollIds)
        {
            deleteEduCourseEnrollByEnrollId(enrollId);
        }
        return enrollIds.length;
    }

    @Override
    @Transactional
    public int deleteEduCourseEnrollByEnrollId(Long enrollId)
    {
        EduCourseEnroll enroll = eduCourseEnrollMapper.selectEduCourseEnrollByEnrollId(enrollId);
        int rows = eduCourseEnrollMapper.deleteEduCourseEnrollByEnrollId(enrollId);
        if (enroll != null)
        {
            refreshSummary(enroll.getStudentId(), enroll.getCourseId());
        }
        return rows;
    }

    private void refreshSummary(Long studentId, Long courseId)
    {
        if (courseId != null)
        {
            eduCourseEnrollMapper.updateCourseStudentCount(courseId);
        }
        if (studentId != null)
        {
            eduCourseEnrollMapper.updateStudentCourseCount(studentId);
        }
    }
}


