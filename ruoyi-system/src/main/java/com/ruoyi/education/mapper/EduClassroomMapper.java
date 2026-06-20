package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduClassroom;

/**
 * 教室Mapper接口
 *
 * @author ruoyi
 */
public interface EduClassroomMapper
{
    public EduClassroom selectEduClassroomByClassroomId(Long classroomId);

    public List<EduClassroom> selectEduClassroomList(EduClassroom eduClassroom);

    public int insertEduClassroom(EduClassroom eduClassroom);

    public int updateEduClassroom(EduClassroom eduClassroom);

    public int deleteEduClassroomByClassroomId(Long classroomId);

    public int deleteEduClassroomByClassroomIds(Long[] classroomIds);
}
