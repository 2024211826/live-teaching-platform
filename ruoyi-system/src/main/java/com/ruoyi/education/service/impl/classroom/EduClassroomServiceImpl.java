package com.ruoyi.education.service.impl.classroom;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduClassroom;
import com.ruoyi.education.mapper.EduClassroomMapper;
import com.ruoyi.education.service.classroom.IEduClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 教室Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduClassroomServiceImpl implements IEduClassroomService
{
    @Autowired
    private EduClassroomMapper eduClassroomMapper;

    @Override
    public EduClassroom selectEduClassroomByClassroomId(Long classroomId)
    {
        return eduClassroomMapper.selectEduClassroomByClassroomId(classroomId);
    }

    @Override
    public List<EduClassroom> selectEduClassroomList(EduClassroom eduClassroom)
    {
        return eduClassroomMapper.selectEduClassroomList(eduClassroom);
    }

    @Override
    public int insertEduClassroom(EduClassroom eduClassroom)
    {
        eduClassroom.setCreateTime(DateUtils.getNowDate());
        if (eduClassroom.getStatus() == null)
        {
            eduClassroom.setStatus(EduStatusConstants.CLASSROOM_NORMAL);
        }
        if (eduClassroom.getClassroomType() == null)
        {
            eduClassroom.setClassroomType("virtual");
        }
        if (eduClassroom.getCapacity() == null)
        {
            eduClassroom.setCapacity(0);
        }
        return eduClassroomMapper.insertEduClassroom(eduClassroom);
    }

    @Override
    public int updateEduClassroom(EduClassroom eduClassroom)
    {
        eduClassroom.setUpdateTime(DateUtils.getNowDate());
        return eduClassroomMapper.updateEduClassroom(eduClassroom);
    }

    @Override
    public int deleteEduClassroomByClassroomIds(Long[] classroomIds)
    {
        return eduClassroomMapper.deleteEduClassroomByClassroomIds(classroomIds);
    }

    @Override
    public int deleteEduClassroomByClassroomId(Long classroomId)
    {
        return eduClassroomMapper.deleteEduClassroomByClassroomId(classroomId);
    }
}


