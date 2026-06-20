package com.ruoyi.education.service.user;

import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.domain.EduTeacher;

/**
 * 教育模块当前登录用户解析服务
 *
 * @author ruoyi
 */
public interface IEduCurrentUserService
{
    public Long getCurrentUserId();

    public EduStudent getCurrentStudent();

    public Long resolveStudentId();

    public EduTeacher getCurrentTeacher();

    public Long resolveTeacherId();

    public boolean isActiveStudent(EduStudent student);

    public boolean isActiveTeacher(EduTeacher teacher);
}

