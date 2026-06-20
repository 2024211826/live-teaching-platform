package com.ruoyi.education.service.impl.user;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.mapper.EduStudentMapper;
import com.ruoyi.education.service.user.IEduStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 学生Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduStudentServiceImpl implements IEduStudentService
{
    @Autowired
    private EduStudentMapper eduStudentMapper;

    @Override
    public EduStudent selectEduStudentByStudentId(Long studentId)
    {
        return eduStudentMapper.selectEduStudentByStudentId(studentId);
    }

    @Override
    public EduStudent selectEduStudentByUserId(Long userId)
    {
        return eduStudentMapper.selectEduStudentByUserId(userId);
    }

    @Override
    public List<EduStudent> selectEduStudentList(EduStudent eduStudent)
    {
        return eduStudentMapper.selectEduStudentList(eduStudent);
    }

    @Override
    public int insertEduStudent(EduStudent eduStudent)
    {
        eduStudent.setCreateTime(DateUtils.getNowDate());
        if (eduStudent.getStatus() == null)
        {
            eduStudent.setStatus(EduStatusConstants.ENABLED);
        }
        if (eduStudent.getMemberLevel() == null)
        {
            eduStudent.setMemberLevel("0");
        }
        if (eduStudent.getTotalStudyTime() == null)
        {
            eduStudent.setTotalStudyTime(0);
        }
        if (eduStudent.getCourseCount() == null)
        {
            eduStudent.setCourseCount(0);
        }
        return eduStudentMapper.insertEduStudent(eduStudent);
    }

    @Override
    public int updateEduStudent(EduStudent eduStudent)
    {
        eduStudent.setUpdateTime(DateUtils.getNowDate());
        return eduStudentMapper.updateEduStudent(eduStudent);
    }

    @Override
    public int deleteEduStudentByStudentIds(Long[] studentIds)
    {
        return eduStudentMapper.deleteEduStudentByStudentIds(studentIds);
    }

    @Override
    public int deleteEduStudentByStudentId(Long studentId)
    {
        return eduStudentMapper.deleteEduStudentByStudentId(studentId);
    }
}


