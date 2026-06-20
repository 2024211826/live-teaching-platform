package com.ruoyi.education.service.portal;

import java.util.List;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;

/**
 * 教师端门户Service接口
 *
 * @author ruoyi
 */
public interface IEduPortalTeacherService
{
    public Long resolveCurrentTeacherId();

    public List<EduCourse> selectTeacherCourseList(EduCourse eduCourse);

    public List<EduCourse> selectTeacherCourseList(EduCourse eduCourse, Long teacherId);

    public List<EduLiveRoom> selectTeacherLiveRoomList(EduLiveRoom eduLiveRoom);

    public List<EduLiveRoom> selectTeacherLiveRoomList(EduLiveRoom eduLiveRoom, Long teacherId);

    public EduLiveRoom selectTeacherLiveRoom(Long roomId);

    public int insertTeacherLiveRoom(EduLiveRoom eduLiveRoom);

    public int updateTeacherLiveRoom(EduLiveRoom eduLiveRoom);

    public int deleteTeacherLiveRoom(Long roomId);

    public int startTeacherLiveRoom(Long roomId);

    public int pauseTeacherLiveRoom(Long roomId);

    public int resumeTeacherLiveRoom(Long roomId);

    public int endTeacherLiveRoom(Long roomId);

    public StreamAddressVO generateTeacherLiveStream(Long roomId, Integer expireMinutes, Boolean persist);
}

