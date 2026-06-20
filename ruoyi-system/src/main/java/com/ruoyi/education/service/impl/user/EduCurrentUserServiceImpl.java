package com.ruoyi.education.service.impl.user;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.domain.EduTeacher;
import com.ruoyi.education.service.user.IEduCurrentUserService;
import com.ruoyi.education.service.user.IEduStudentService;
import com.ruoyi.education.service.user.IEduTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 教育模块当前登录用户解析服务
 *
 * @author ruoyi
 */
@Service
public class EduCurrentUserServiceImpl implements IEduCurrentUserService
{
    @Autowired
    private IEduStudentService eduStudentService;

    @Autowired
    private IEduTeacherService eduTeacherService;

    @Override
    public Long getCurrentUserId()
    {
        return SecurityUtils.getUserId();
    }

    @Override
    public EduStudent getCurrentStudent()
    {
        EduStudent student = eduStudentService.selectEduStudentByUserId(getCurrentUserId());
        return isActiveStudent(student) ? student : null;
    }

    @Override
    public Long resolveStudentId()
    {
        EduStudent student = getCurrentStudent();
        if (student != null)
        {
            return student.getStudentId();
        }
        throw new ServiceException(buildUnavailableMessage("学生"));
    }

    @Override
    public EduTeacher getCurrentTeacher()
    {
        EduTeacher teacher = eduTeacherService.selectEduTeacherByUserId(getCurrentUserId());
        return isActiveTeacher(teacher) ? teacher : null;
    }

    @Override
    public Long resolveTeacherId()
    {
        EduTeacher teacher = getCurrentTeacher();
        if (teacher != null)
        {
            return teacher.getTeacherId();
        }
        throw new ServiceException(buildUnavailableMessage("教师"));
    }

    @Override
    public boolean isActiveStudent(EduStudent student)
    {
        return student != null && EduStatusConstants.ENABLED.equals(student.getStatus());
    }

    @Override
    public boolean isActiveTeacher(EduTeacher teacher)
    {
        return teacher != null && EduStatusConstants.ENABLED.equals(teacher.getStatus());
    }

    private String buildUnavailableMessage(String roleName)
    {
        return "当前登录用户未绑定可用的" + roleName + "，请先在" + roleName + "管理中绑定 user_id 并启用";
    }
}


