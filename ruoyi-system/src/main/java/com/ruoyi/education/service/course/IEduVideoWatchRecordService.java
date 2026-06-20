package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduVideoWatchRecord;

/**
 * 视频播放记录Service接口
 *
 * @author ruoyi
 */
public interface IEduVideoWatchRecordService
{
    public EduVideoWatchRecord selectEduVideoWatchRecordByWatchId(Long watchId);

    public List<EduVideoWatchRecord> selectEduVideoWatchRecordList(EduVideoWatchRecord eduVideoWatchRecord);

    public int saveOrUpdateEduVideoWatchRecord(EduVideoWatchRecord eduVideoWatchRecord);

    public int deleteEduVideoWatchRecordByWatchIds(Long[] watchIds);
}

