package com.ruoyi.education.service.user;

import java.util.List;
import com.ruoyi.education.domain.EduStudent;

/**
 * 学生Service接口
 *
 * @author ruoyi
 */
public interface IEduStudentService
{
    public EduStudent selectEduStudentByStudentId(Long studentId);

    public EduStudent selectEduStudentByUserId(Long userId);

    public List<EduStudent> selectEduStudentList(EduStudent eduStudent);

    public int insertEduStudent(EduStudent eduStudent);

    public int updateEduStudent(EduStudent eduStudent);

    public int deleteEduStudentByStudentIds(Long[] studentIds);

    public int deleteEduStudentByStudentId(Long studentId);
}

