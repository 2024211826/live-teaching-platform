package com.ruoyi.education.service.impl.portal;

import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;
import com.ruoyi.education.service.course.IEduCourseService;
import com.ruoyi.education.service.user.IEduCurrentUserService;
import com.ruoyi.education.service.live.IEduLiveRoomService;
import com.ruoyi.education.service.live.IEduLiveStreamService;
import com.ruoyi.education.service.portal.IEduPortalTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 教师端门户Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduPortalTeacherService implements IEduPortalTeacherService
{
    @Autowired
    private IEduCurrentUserService eduCurrentUserService;

    @Autowired
    private IEduCourseService eduCourseService;

    @Autowired
    private IEduLiveRoomService eduLiveRoomService;

    @Autowired
    private IEduLiveStreamService eduLiveStreamService;

    @Override
    public Long resolveCurrentTeacherId()
    {
        return currentTeacherId();
    }

    @Override
    public List<EduCourse> selectTeacherCourseList(EduCourse eduCourse)
    {
        return selectTeacherCourseList(eduCourse, currentTeacherId());
    }

    @Override
    public List<EduCourse> selectTeacherCourseList(EduCourse eduCourse, Long teacherId)
    {
        if (eduCourse == null)
        {
            eduCourse = new EduCourse();
        }
        eduCourse.setTeacherId(teacherId);
        return eduCourseService.selectEduCourseList(eduCourse);
    }

    @Override
    public List<EduLiveRoom> selectTeacherLiveRoomList(EduLiveRoom eduLiveRoom)
    {
        return selectTeacherLiveRoomList(eduLiveRoom, currentTeacherId());
    }

    @Override
    public List<EduLiveRoom> selectTeacherLiveRoomList(EduLiveRoom eduLiveRoom, Long teacherId)
    {
        if (eduLiveRoom == null)
        {
            eduLiveRoom = new EduLiveRoom();
        }
        eduLiveRoom.setTeacherId(teacherId);
        return eduLiveRoomService.selectEduLiveRoomList(eduLiveRoom);
    }

    @Override
    public EduLiveRoom selectTeacherLiveRoom(Long roomId)
    {
        return requireOwnedRoom(roomId);
    }

    @Override
    @Transactional
    public int insertTeacherLiveRoom(EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setTeacherId(currentTeacherId());
        eduLiveRoom.setStatus("pending");
        eduLiveRoom.setCurrentViewers(0);
        eduLiveRoom.setMaxViewers(0);
        eduLiveRoom.setTotalViewers(0);
        return eduLiveRoomService.insertEduLiveRoom(eduLiveRoom);
    }

    @Override
    @Transactional
    public int updateTeacherLiveRoom(EduLiveRoom eduLiveRoom)
    {
        EduLiveRoom oldRoom = requireOwnedRoom(eduLiveRoom.getRoomId());
        if ("living".equals(oldRoom.getStatus()) || "paused".equals(oldRoom.getStatus()))
        {
            throw new ServiceException("直播进行中不能编辑基础信息");
        }
        eduLiveRoom.setTeacherId(oldRoom.getTeacherId());
        eduLiveRoom.setStatus(oldRoom.getStatus());
        eduLiveRoom.setCurrentViewers(oldRoom.getCurrentViewers());
        eduLiveRoom.setMaxViewers(oldRoom.getMaxViewers());
        eduLiveRoom.setTotalViewers(oldRoom.getTotalViewers());
        return eduLiveRoomService.updateEduLiveRoom(eduLiveRoom);
    }

    @Override
    @Transactional
    public int deleteTeacherLiveRoom(Long roomId)
    {
        EduLiveRoom room = requireOwnedRoom(roomId);
        if ("living".equals(room.getStatus()) || "paused".equals(room.getStatus()))
        {
            throw new ServiceException("直播进行中无法删除");
        }
        return eduLiveRoomService.deleteEduLiveRoomByRoomId(roomId);
    }

    @Override
    @Transactional
    public int startTeacherLiveRoom(Long roomId)
    {
        requireOwnedRoom(roomId);
        return eduLiveRoomService.startEduLiveRoom(roomId);
    }

    @Override
    @Transactional
    public int pauseTeacherLiveRoom(Long roomId)
    {
        requireOwnedRoom(roomId);
        return eduLiveRoomService.pauseEduLiveRoom(roomId);
    }

    @Override
    @Transactional
    public int resumeTeacherLiveRoom(Long roomId)
    {
        requireOwnedRoom(roomId);
        return eduLiveRoomService.resumeEduLiveRoom(roomId);
    }

    @Override
    @Transactional
    public int endTeacherLiveRoom(Long roomId)
    {
        requireOwnedRoom(roomId);
        return eduLiveRoomService.endEduLiveRoom(roomId);
    }

    @Override
    @Transactional
    public StreamAddressVO generateTeacherLiveStream(Long roomId, Integer expireMinutes, Boolean persist)
    {
        requireOwnedRoom(roomId);
        return eduLiveStreamService.generateStreamAddress(roomId, expireMinutes, persist == null || persist);
    }

    private Long currentTeacherId()
    {
        return eduCurrentUserService.resolveTeacherId();
    }

    private EduLiveRoom requireOwnedRoom(Long roomId)
    {
        Long teacherId = currentTeacherId();
        EduLiveRoom room = eduLiveRoomService.selectEduLiveRoomByRoomId(roomId);
        if (room == null)
        {
            throw new ServiceException("直播间不存在");
        }
        if (!teacherId.equals(room.getTeacherId()))
        {
            throw new ServiceException("无权操作该直播间");
        }
        return room;
    }
}

