package com.ruoyi.education.service.impl.live;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.mapper.EduLiveRecordMapper;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 直播在线状态与观看记录服务
 *
 * @author ruoyi
 */
@Service
public class LivePresenceService
{
    @Autowired
    private EduLiveRecordMapper eduLiveRecordMapper;

    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    @Transactional
    public EduLiveRecord enterLiveRoom(Long roomId, Long studentId, Long userId, String deviceType, String ipAddress)
    {
        EduLiveRecord oldRecord = eduLiveRecordMapper.selectOpenEduLiveRecord(roomId, studentId, userId);
        if (oldRecord != null)
        {
            return oldRecord;
        }

        EduLiveRecord record = new EduLiveRecord();
        record.setRoomId(roomId);
        record.setStudentId(studentId);
        record.setUserId(userId);
        record.setJoinTime(DateUtils.getNowDate());
        record.setWatchDuration(0);
        record.setDeviceType(deviceType);
        record.setIpAddress(ipAddress);
        record.setCreateTime(DateUtils.getNowDate());
        eduLiveRecordMapper.insertEduLiveRecord(record);
        eduLiveRoomMapper.incrementEduLiveRoomTotalViewer(roomId);
        return eduLiveRecordMapper.selectEduLiveRecordByRecordId(record.getRecordId());
    }

    @Transactional
    public EduLiveRecord leaveLiveRoom(Long roomId, Long recordId, Long studentId, Long userId)
    {
        EduLiveRecord record = resolveLeaveRecord(roomId, recordId, studentId, userId);
        return closeRecord(record);
    }

    @Transactional
    public void viewerOnline(Long roomId, Long studentId, Long userId, int onlineCount)
    {
        EduLiveRecord record = eduLiveRecordMapper.selectOpenEduLiveRecord(roomId, studentId, userId);
        if (record == null)
        {
            throw new ServiceException("请先进入直播间");
        }
        syncRoomOnlineCount(roomId, onlineCount, 0);
    }

    @Transactional
    public void viewerOffline(Long roomId, Long studentId, Long userId, int onlineCount)
    {
        closeOpenRecord(roomId, studentId, userId);
        syncRoomOnlineCount(roomId, onlineCount, 0);
    }

    @Transactional
    public void syncViewerOnlineCount(Long roomId, int onlineCount)
    {
        syncRoomOnlineCount(roomId, onlineCount, 0);
    }

    private EduLiveRecord resolveLeaveRecord(Long roomId, Long recordId, Long studentId, Long userId)
    {
        EduLiveRecord record = recordId == null ? eduLiveRecordMapper.selectOpenEduLiveRecord(roomId, studentId, userId)
                : eduLiveRecordMapper.selectEduLiveRecordByRecordId(recordId);
        if (record == null)
        {
            throw new ServiceException("直播观看记录不存在或已离开");
        }
        return record;
    }

    private void closeOpenRecord(Long roomId, Long studentId, Long userId)
    {
        EduLiveRecord record = eduLiveRecordMapper.selectOpenEduLiveRecord(roomId, studentId, userId);
        if (record != null)
        {
            closeRecord(record);
        }
    }

    private EduLiveRecord closeRecord(EduLiveRecord record)
    {
        if (record.getLeaveTime() == null)
        {
            record.setLeaveTime(DateUtils.getNowDate());
            record.setWatchDuration(calcWatchDuration(record));
            eduLiveRecordMapper.updateEduLiveRecordLeave(record);
        }
        return eduLiveRecordMapper.selectEduLiveRecordByRecordId(record.getRecordId());
    }

    private int calcWatchDuration(EduLiveRecord record)
    {
        if (record.getJoinTime() == null || record.getLeaveTime() == null)
        {
            return 0;
        }
        long seconds = (record.getLeaveTime().getTime() - record.getJoinTime().getTime()) / 1000;
        return (int) Math.max(0, seconds);
    }

    private void syncRoomOnlineCount(Long roomId, int onlineCount, int totalIncrement)
    {
        eduLiveRoomMapper.syncEduLiveRoomPresence(roomId, Math.max(0, onlineCount), Math.max(0, totalIncrement));
    }
}
