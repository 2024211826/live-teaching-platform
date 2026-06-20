package com.ruoyi.education.service.impl.live;

import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.domain.vo.live.LiveRoomWatchSummaryVO;
import com.ruoyi.education.mapper.EduLiveRecordMapper;
import com.ruoyi.education.service.live.IEduLiveRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播记录Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLiveRecordServiceImpl implements IEduLiveRecordService
{
    @Autowired
    private EduLiveRecordMapper eduLiveRecordMapper;

    @Override
    public EduLiveRecord selectEduLiveRecordByRecordId(Long recordId)
    {
        return eduLiveRecordMapper.selectEduLiveRecordByRecordId(recordId);
    }

    @Override
    public List<EduLiveRecord> selectEduLiveRecordList(EduLiveRecord eduLiveRecord)
    {
        return eduLiveRecordMapper.selectEduLiveRecordList(eduLiveRecord);
    }

    @Override
    public LiveRoomWatchSummaryVO selectLiveRoomWatchSummary(Long roomId)
    {
        return eduLiveRecordMapper.selectLiveRoomWatchSummary(roomId);
    }

    @Override
    public int insertEduLiveRecord(EduLiveRecord eduLiveRecord)
    {
        if (eduLiveRecord.getJoinTime() == null)
        {
            eduLiveRecord.setJoinTime(DateUtils.getNowDate());
        }
        if (eduLiveRecord.getCreateTime() == null)
        {
            eduLiveRecord.setCreateTime(DateUtils.getNowDate());
        }
        if (eduLiveRecord.getWatchDuration() == null)
        {
            eduLiveRecord.setWatchDuration(0);
        }
        return eduLiveRecordMapper.insertEduLiveRecord(eduLiveRecord);
    }

    @Override
    public int updateEduLiveRecord(EduLiveRecord eduLiveRecord)
    {
        if (eduLiveRecord.getJoinTime() != null && eduLiveRecord.getLeaveTime() != null)
        {
            eduLiveRecord.setWatchDuration(calcWatchDuration(eduLiveRecord));
        }
        return eduLiveRecordMapper.updateEduLiveRecord(eduLiveRecord);
    }

    @Override
    public int leaveEduLiveRecord(Long recordId)
    {
        EduLiveRecord record = eduLiveRecordMapper.selectEduLiveRecordByRecordId(recordId);
        if (record == null)
        {
            throw new ServiceException("直播观看记录不存在");
        }
        if (record.getLeaveTime() == null)
        {
            record.setLeaveTime(DateUtils.getNowDate());
        }
        record.setWatchDuration(calcWatchDuration(record));
        return eduLiveRecordMapper.updateEduLiveRecordLeave(record);
    }

    @Override
    public int deleteEduLiveRecordByRecordIds(Long[] recordIds)
    {
        return eduLiveRecordMapper.deleteEduLiveRecordByRecordIds(recordIds);
    }

    @Override
    public int deleteEduLiveRecordByRecordId(Long recordId)
    {
        return eduLiveRecordMapper.deleteEduLiveRecordByRecordId(recordId);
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
}


