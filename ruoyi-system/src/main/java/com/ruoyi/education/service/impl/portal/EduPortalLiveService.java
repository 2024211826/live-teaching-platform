package com.ruoyi.education.service.impl.portal;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.domain.vo.live.LivePlayInfoVO;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
import com.ruoyi.education.service.live.IEduLiveStreamService;
import com.ruoyi.education.service.impl.live.LivePresenceService;
import com.ruoyi.education.service.impl.live.LiveRoomStateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学生端直播观看服务
 *
 * @author ruoyi
 */
@Service
public class EduPortalLiveService
{
    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    @Autowired
    private IEduCourseEnrollService eduCourseEnrollService;

    @Autowired
    private IEduLiveStreamService eduLiveStreamService;

    @Autowired
    private LivePresenceService livePresenceService;

    public LivePlayInfoVO selectLivePlayInfo(Long roomId, Long studentId, String password)
    {
        EduLiveRoom room = validateLiveAccess(roomId, studentId, password);
        StreamAddressVO streamInfo = eduLiveStreamService.generateStreamAddress(room.getRoomId(), 30, false);
        LivePlayInfoVO result = new LivePlayInfoVO();
        result.setRoomId(room.getRoomId());
        result.setRoomName(room.getRoomName());
        result.setCourseId(room.getCourseId());
        result.setCourseName(room.getCourseName());
        result.setTeacherId(room.getTeacherId());
        result.setTeacherName(room.getTeacherName());
        result.setStatus(room.getStatus());
        result.setLiveType(room.getLiveType());
        result.setPlayUrl(streamInfo.getPlayUrl());
        result.setStreamExpireAt(streamInfo.getExpireAt());
        result.setStreamExpireTime(streamInfo.getExpireTime());
        result.setRecordUrl(room.getRecordUrl());
        result.setCurrentViewers(room.getCurrentViewers());
        result.setTotalViewers(room.getTotalViewers());
        return result;
    }

    @Transactional
    public EduLiveRecord enterLiveRoom(Long roomId, Long studentId, Long userId, String password, String deviceType, String ipAddress)
    {
        validateLiveAccess(roomId, studentId, password);
        return livePresenceService.enterLiveRoom(roomId, studentId, userId, deviceType, ipAddress);
    }

    @Transactional
    public EduLiveRecord leaveLiveRoom(Long roomId, Long recordId, Long studentId, Long userId)
    {
        return livePresenceService.leaveLiveRoom(roomId, recordId, studentId, userId);
    }

    private EduLiveRoom validateLiveAccess(Long roomId, Long studentId, String password)
    {
        EduLiveRoom room = eduLiveRoomMapper.selectEduLiveRoomByRoomId(roomId);
        if (room == null)
        {
            throw new ServiceException("直播间不存在");
        }
        if (!LiveRoomStateService.STATUS_LIVING.equals(room.getStatus()))
        {
            throw new ServiceException("直播未开始或已结束");
        }
        if ("password".equals(room.getLiveType()) && (password == null || !password.equals(room.getPassword())))
        {
            throw new ServiceException("直播密码不正确");
        }
        if (room.getCourseId() != null)
        {
            CourseAccessResult access = eduCourseEnrollService.checkCourseAccess(studentId, room.getCourseId());
            if (!access.isHasAccess())
            {
                throw new ServiceException(access.getReason());
            }
        }
        return room;
    }
}

