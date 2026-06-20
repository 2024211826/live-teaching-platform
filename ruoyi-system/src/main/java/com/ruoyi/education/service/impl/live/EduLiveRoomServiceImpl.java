package com.ruoyi.education.service.impl.live;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import com.ruoyi.education.service.live.IEduLiveRoomService;
import com.ruoyi.education.service.impl.live.LiveRoomStateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播间Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLiveRoomServiceImpl implements IEduLiveRoomService
{
    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    @Autowired
    private LiveRoomStateService liveRoomStateService;

    @Override
    public EduLiveRoom selectEduLiveRoomByRoomId(Long roomId)
    {
        return eduLiveRoomMapper.selectEduLiveRoomByRoomId(roomId);
    }

    @Override
    public List<EduLiveRoom> selectEduLiveRoomList(EduLiveRoom eduLiveRoom)
    {
        return eduLiveRoomMapper.selectEduLiveRoomList(eduLiveRoom);
    }

    @Override
    public int insertEduLiveRoom(EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setCreateTime(DateUtils.getNowDate());
        eduLiveRoom.setStatus(LiveRoomStateService.STATUS_PENDING);
        if (eduLiveRoom.getLiveType() == null)
        {
            eduLiveRoom.setLiveType("public");
        }
        if (eduLiveRoom.getIsRecord() == null)
        {
            eduLiveRoom.setIsRecord(EduStatusConstants.YES);
        }
        if (eduLiveRoom.getCurrentViewers() == null)
        {
            eduLiveRoom.setCurrentViewers(0);
        }
        if (eduLiveRoom.getMaxViewers() == null)
        {
            eduLiveRoom.setMaxViewers(0);
        }
        if (eduLiveRoom.getTotalViewers() == null)
        {
            eduLiveRoom.setTotalViewers(0);
        }
        if (eduLiveRoom.getLikeCount() == null)
        {
            eduLiveRoom.setLikeCount(0);
        }
        return eduLiveRoomMapper.insertEduLiveRoom(eduLiveRoom);
    }

    @Override
    public int updateEduLiveRoom(EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setUpdateTime(DateUtils.getNowDate());
        eduLiveRoom.setStatus(null);
        eduLiveRoom.setCurrentViewers(null);
        eduLiveRoom.setMaxViewers(null);
        eduLiveRoom.setTotalViewers(null);
        return eduLiveRoomMapper.updateEduLiveRoom(eduLiveRoom);
    }

    @Override
    public int startEduLiveRoom(Long roomId)
    {
        return liveRoomStateService.start(roomId);
    }

    @Override
    public int endEduLiveRoom(Long roomId)
    {
        return liveRoomStateService.end(roomId);
    }

    @Override
    public int pauseEduLiveRoom(Long roomId)
    {
        return liveRoomStateService.pause(roomId);
    }

    @Override
    public int resumeEduLiveRoom(Long roomId)
    {
        return liveRoomStateService.resume(roomId);
    }

    @Override
    public int cancelEduLiveRoom(Long roomId)
    {
        return liveRoomStateService.cancel(roomId);
    }

    @Override
    public int correctEduLiveRoomViewer(EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setUpdateTime(DateUtils.getNowDate());
        eduLiveRoom.setCurrentViewers(null);
        eduLiveRoom.setLikeCount(null);
        return eduLiveRoomMapper.correctEduLiveRoomViewer(eduLiveRoom);
    }

    @Override
    public int deleteEduLiveRoomByRoomIds(Long[] roomIds)
    {
        return eduLiveRoomMapper.deleteEduLiveRoomByRoomIds(roomIds);
    }

    @Override
    public int deleteEduLiveRoomByRoomId(Long roomId)
    {
        return eduLiveRoomMapper.deleteEduLiveRoomByRoomId(roomId);
    }
}


