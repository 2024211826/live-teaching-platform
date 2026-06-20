package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduStudent;

/**
 * 学生Mapper接口
 *
 * @author ruoyi
 */
public interface EduStudentMapper
{
    public EduStudent selectEduStudentByStudentId(Long studentId);

    public EduStudent selectEduStudentByUserId(Long userId);

    public List<EduStudent> selectEduStudentList(EduStudent eduStudent);

    public int insertEduStudent(EduStudent eduStudent);

    public int updateEduStudent(EduStudent eduStudent);

    public int deleteEduStudentByStudentId(Long studentId);

    public int deleteEduStudentByStudentIds(Long[] studentIds);
}
