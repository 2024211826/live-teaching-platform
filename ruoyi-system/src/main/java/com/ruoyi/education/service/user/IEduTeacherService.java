package com.ruoyi.education.service.user;

import java.util.List;
import com.ruoyi.education.domain.EduTeacher;

/**
 * 教师Service接口
 *
 * @author ruoyi
 */
public interface IEduTeacherService
{
    public EduTeacher selectEduTeacherByTeacherId(Long teacherId);

    public EduTeacher selectEduTeacherByUserId(Long userId);

    public List<EduTeacher> selectEduTeacherList(EduTeacher eduTeacher);

    public int insertEduTeacher(EduTeacher eduTeacher);

    public int updateEduTeacher(EduTeacher eduTeacher);

    public int deleteEduTeacherByTeacherIds(Long[] teacherIds);

    public int deleteEduTeacherByTeacherId(Long teacherId);
}

