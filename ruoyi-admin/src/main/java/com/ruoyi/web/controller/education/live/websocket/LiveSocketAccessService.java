package com.ruoyi.web.controller.education.live.websocket;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.mapper.EduLiveRecordMapper;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import com.ruoyi.education.service.impl.live.LiveRoomStateService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播WebSocket连接准入校验
 *
 * @author ruoyi
 */
@Component
public class LiveSocketAccessService
{
    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    @Autowired
    private EduLiveRecordMapper eduLiveRecordMapper;

    public void validate(Long roomId, LiveSocketClientInfo client)
    {
        EduLiveRoom room = requireRoom(roomId);
        String status = StringUtils.defaultIfBlank(room.getStatus(), LiveRoomStateService.STATUS_PENDING);

        if (isStudent(client))
        {
            validateStudentAccess(roomId, client, status);
            return;
        }

        validateTeacherAccess(status);
    }

    private EduLiveRoom requireRoom(Long roomId)
    {
        if (roomId == null)
        {
            throw new ServiceException("直播间ID不能为空");
        }

        EduLiveRoom room = eduLiveRoomMapper.selectEduLiveRoomByRoomId(roomId);
        if (room == null)
        {
            throw new ServiceException("直播间不存在");
        }
        return room;
    }

    private void validateStudentAccess(Long roomId, LiveSocketClientInfo client, String status)
    {
        if (!LiveRoomStateService.STATUS_LIVING.equals(status))
        {
            throw new ServiceException("直播尚未开始或已结束");
        }

        EduLiveRecord record = eduLiveRecordMapper.selectOpenEduLiveRecord(roomId, client.getStudentId(),
                client.getUserId());
        if (record == null)
        {
            throw new ServiceException("请先进入直播间");
        }
    }

    private void validateTeacherAccess(String status)
    {
        if (LiveRoomStateService.STATUS_ENDED.equals(status) || LiveRoomStateService.STATUS_CANCELLED.equals(status))
        {
            throw new ServiceException("直播已结束，不能建立连接");
        }
    }

    private boolean isStudent(LiveSocketClientInfo client)
    {
        return client != null && "student".equals(client.getSenderType());
    }
}
