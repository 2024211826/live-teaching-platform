package com.ruoyi.education.service.impl.live;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播间状态流转服务
 *
 * @author ruoyi
 */
@Service
public class LiveRoomStateService
{
    public static final String STATUS_PENDING = "pending";

    public static final String STATUS_LIVING = "living";

    public static final String STATUS_PAUSED = "paused";

    public static final String STATUS_ENDED = "ended";

    public static final String STATUS_CANCELLED = "cancelled";

    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    public int start(Long roomId)
    {
        return transition(roomId, STATUS_LIVING);
    }

    public int pause(Long roomId)
    {
        return transition(roomId, STATUS_PAUSED);
    }

    public int resume(Long roomId)
    {
        return transition(roomId, STATUS_LIVING);
    }

    public int end(Long roomId)
    {
        return transition(roomId, STATUS_ENDED);
    }

    public int cancel(Long roomId)
    {
        return transition(roomId, STATUS_CANCELLED);
    }

    private int transition(Long roomId, String targetStatus)
    {
        EduLiveRoom room = requireRoom(roomId);
        String currentStatus = normalizeStatus(room.getStatus());
        if (!canTransition(currentStatus, targetStatus))
        {
            throw new ServiceException("直播状态不允许从" + statusText(currentStatus) + "切换为" + statusText(targetStatus));
        }

        int rows = updateState(roomId, currentStatus, targetStatus);
        if (rows <= 0)
        {
            throw new ServiceException("直播状态已变化，请刷新后重试");
        }
        return rows;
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

    private boolean canTransition(String currentStatus, String targetStatus)
    {
        if (STATUS_PENDING.equals(currentStatus))
        {
            return STATUS_LIVING.equals(targetStatus) || STATUS_CANCELLED.equals(targetStatus);
        }
        if (STATUS_LIVING.equals(currentStatus))
        {
            return STATUS_PAUSED.equals(targetStatus) || STATUS_ENDED.equals(targetStatus) || STATUS_CANCELLED.equals(targetStatus);
        }
        if (STATUS_PAUSED.equals(currentStatus))
        {
            return STATUS_LIVING.equals(targetStatus) || STATUS_ENDED.equals(targetStatus) || STATUS_CANCELLED.equals(targetStatus);
        }
        return false;
    }

    private int updateState(Long roomId, String currentStatus, String targetStatus)
    {
        if (STATUS_LIVING.equals(targetStatus))
        {
            if (STATUS_PAUSED.equals(currentStatus))
            {
                return eduLiveRoomMapper.resumeEduLiveRoom(roomId);
            }
            return eduLiveRoomMapper.startEduLiveRoom(roomId);
        }
        if (STATUS_PAUSED.equals(targetStatus))
        {
            return eduLiveRoomMapper.pauseEduLiveRoom(roomId);
        }
        if (STATUS_ENDED.equals(targetStatus))
        {
            return eduLiveRoomMapper.endEduLiveRoom(roomId);
        }
        if (STATUS_CANCELLED.equals(targetStatus))
        {
            return eduLiveRoomMapper.cancelEduLiveRoom(roomId);
        }
        throw new ServiceException("未知直播状态：" + targetStatus);
    }

    private String normalizeStatus(String status)
    {
        return StringUtils.defaultIfBlank(status, STATUS_PENDING);
    }

    private String statusText(String status)
    {
        if (STATUS_PENDING.equals(status))
        {
            return "未开始";
        }
        if (STATUS_LIVING.equals(status))
        {
            return "直播中";
        }
        if (STATUS_PAUSED.equals(status))
        {
            return "已暂停";
        }
        if (STATUS_ENDED.equals(status))
        {
            return "已结束";
        }
        if (STATUS_CANCELLED.equals(status))
        {
            return "已取消";
        }
        return status;
    }
}
