package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.domain.vo.live.LiveRoomWatchSummaryVO;

/**
 * 直播记录Mapper接口
 *
 * @author ruoyi
 */
public interface EduLiveRecordMapper
{
    public EduLiveRecord selectEduLiveRecordByRecordId(Long recordId);

    public EduLiveRecord selectOpenEduLiveRecord(@Param("roomId") Long roomId, @Param("studentId") Long studentId, @Param("userId") Long userId);

    public List<EduLiveRecord> selectEduLiveRecordList(EduLiveRecord eduLiveRecord);

    public LiveRoomWatchSummaryVO selectLiveRoomWatchSummary(Long roomId);

    public int insertEduLiveRecord(EduLiveRecord eduLiveRecord);

    public int updateEduLiveRecord(EduLiveRecord eduLiveRecord);

    public int updateEduLiveRecordLeave(EduLiveRecord eduLiveRecord);

    public int deleteEduLiveRecordByRecordId(Long recordId);

    public int deleteEduLiveRecordByRecordIds(Long[] recordIds);
}
