package com.ruoyi.education.service.impl.user;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduTeacher;
import com.ruoyi.education.mapper.EduTeacherMapper;
import com.ruoyi.education.service.user.IEduTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 教师Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduTeacherServiceImpl implements IEduTeacherService
{
    @Autowired
    private EduTeacherMapper eduTeacherMapper;

    @Override
    public EduTeacher selectEduTeacherByTeacherId(Long teacherId)
    {
        return eduTeacherMapper.selectEduTeacherByTeacherId(teacherId);
    }

    @Override
    public EduTeacher selectEduTeacherByUserId(Long userId)
    {
        return eduTeacherMapper.selectEduTeacherByUserId(userId);
    }

    @Override
    public List<EduTeacher> selectEduTeacherList(EduTeacher eduTeacher)
    {
        return eduTeacherMapper.selectEduTeacherList(eduTeacher);
    }

    @Override
    public int insertEduTeacher(EduTeacher eduTeacher)
    {
        eduTeacher.setCreateTime(DateUtils.getNowDate());
        if (eduTeacher.getStatus() == null)
        {
            eduTeacher.setStatus(EduStatusConstants.ENABLED);
        }
        if (eduTeacher.getTeachingYears() == null)
        {
            eduTeacher.setTeachingYears(0);
        }
        if (eduTeacher.getTotalCourses() == null)
        {
            eduTeacher.setTotalCourses(0);
        }
        if (eduTeacher.getTotalStudents() == null)
        {
            eduTeacher.setTotalStudents(0);
        }
        return eduTeacherMapper.insertEduTeacher(eduTeacher);
    }

    @Override
    public int updateEduTeacher(EduTeacher eduTeacher)
    {
        eduTeacher.setUpdateTime(DateUtils.getNowDate());
        return eduTeacherMapper.updateEduTeacher(eduTeacher);
    }

    @Override
    public int deleteEduTeacherByTeacherIds(Long[] teacherIds)
    {
        return eduTeacherMapper.deleteEduTeacherByTeacherIds(teacherIds);
    }

    @Override
    public int deleteEduTeacherByTeacherId(Long teacherId)
    {
        return eduTeacherMapper.deleteEduTeacherByTeacherId(teacherId);
    }
}


