package com.ruoyi.education.service.classroom;

import java.util.List;
import com.ruoyi.education.domain.EduClassroom;

/**
 * 教室Service接口
 *
 * @author ruoyi
 */
public interface IEduClassroomService
{
    public EduClassroom selectEduClassroomByClassroomId(Long classroomId);

    public List<EduClassroom> selectEduClassroomList(EduClassroom eduClassroom);

    public int insertEduClassroom(EduClassroom eduClassroom);

    public int updateEduClassroom(EduClassroom eduClassroom);

    public int deleteEduClassroomByClassroomIds(Long[] classroomIds);

    public int deleteEduClassroomByClassroomId(Long classroomId);
}

