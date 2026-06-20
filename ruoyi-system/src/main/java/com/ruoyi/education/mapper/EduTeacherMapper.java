package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduTeacher;

/**
 * 教师Mapper接口
 *
 * @author ruoyi
 */
public interface EduTeacherMapper
{
    public EduTeacher selectEduTeacherByTeacherId(Long teacherId);

    public EduTeacher selectEduTeacherByUserId(Long userId);

    public List<EduTeacher> selectEduTeacherList(EduTeacher eduTeacher);

    public int insertEduTeacher(EduTeacher eduTeacher);

    public int updateEduTeacher(EduTeacher eduTeacher);

    public int deleteEduTeacherByTeacherId(Long teacherId);

    public int deleteEduTeacherByTeacherIds(Long[] teacherIds);
}
