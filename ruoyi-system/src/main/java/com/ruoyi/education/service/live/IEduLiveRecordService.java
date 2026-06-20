package com.ruoyi.education.service.live;

import java.util.List;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.domain.vo.live.LiveRoomWatchSummaryVO;

/**
 * 直播记录Service接口
 *
 * @author ruoyi
 */
public interface IEduLiveRecordService
{
    public EduLiveRecord selectEduLiveRecordByRecordId(Long recordId);

    public List<EduLiveRecord> selectEduLiveRecordList(EduLiveRecord eduLiveRecord);

    public LiveRoomWatchSummaryVO selectLiveRoomWatchSummary(Long roomId);

    public int insertEduLiveRecord(EduLiveRecord eduLiveRecord);

    public int updateEduLiveRecord(EduLiveRecord eduLiveRecord);

    public int leaveEduLiveRecord(Long recordId);

    public int deleteEduLiveRecordByRecordIds(Long[] recordIds);

    public int deleteEduLiveRecordByRecordId(Long recordId);
}

