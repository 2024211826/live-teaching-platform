package com.ruoyi.education.service.impl.course;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import com.ruoyi.education.mapper.EduVideoMapper;
import com.ruoyi.education.mapper.EduVideoWatchRecordMapper;
import com.ruoyi.education.service.course.IEduVideoWatchRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 视频播放记录Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduVideoWatchRecordServiceImpl implements IEduVideoWatchRecordService
{
    @Autowired
    private EduVideoWatchRecordMapper eduVideoWatchRecordMapper;

    @Autowired
    private EduVideoMapper eduVideoMapper;

    @Override
    public EduVideoWatchRecord selectEduVideoWatchRecordByWatchId(Long watchId)
    {
        return eduVideoWatchRecordMapper.selectEduVideoWatchRecordByWatchId(watchId);
    }

    @Override
    public List<EduVideoWatchRecord> selectEduVideoWatchRecordList(EduVideoWatchRecord eduVideoWatchRecord)
    {
        return eduVideoWatchRecordMapper.selectEduVideoWatchRecordList(eduVideoWatchRecord);
    }

    @Override
    @Transactional
    public int saveOrUpdateEduVideoWatchRecord(EduVideoWatchRecord eduVideoWatchRecord)
    {
        if (eduVideoWatchRecord.getPlayTime() == null)
        {
            eduVideoWatchRecord.setPlayTime(DateUtils.getNowDate());
        }
        if (eduVideoWatchRecord.getWatchDuration() == null)
        {
            eduVideoWatchRecord.setWatchDuration(0);
        }
        if (eduVideoWatchRecord.getIsCompleted() == null)
        {
            eduVideoWatchRecord.setIsCompleted(EduStatusConstants.NO);
        }
        EduVideoWatchRecord old = eduVideoWatchRecordMapper.selectEduVideoWatchRecordByBiz(
                eduVideoWatchRecord.getVideoId(), eduVideoWatchRecord.getLessonId(),
                eduVideoWatchRecord.getStudentId(), eduVideoWatchRecord.getUserId());
        int rows;
        if (old == null)
        {
            eduVideoWatchRecord.setCreateTime(DateUtils.getNowDate());
            rows = eduVideoWatchRecordMapper.insertEduVideoWatchRecord(eduVideoWatchRecord);
        }
        else
        {
            eduVideoWatchRecord.setWatchId(old.getWatchId());
            eduVideoWatchRecord.setUpdateTime(DateUtils.getNowDate());
            rows = eduVideoWatchRecordMapper.updateEduVideoWatchRecord(eduVideoWatchRecord);
        }
        eduVideoMapper.refreshEduVideoWatchSummary(eduVideoWatchRecord.getVideoId());
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduVideoWatchRecordByWatchIds(Long[] watchIds)
    {
        Set<Long> videoIds = new HashSet<>(eduVideoWatchRecordMapper.selectVideoIdsByWatchIds(watchIds));
        int rows = eduVideoWatchRecordMapper.deleteEduVideoWatchRecordByWatchIds(watchIds);
        if (rows > 0)
        {
            refreshVideoWatchSummary(videoIds);
        }
        return rows;
    }

    private void refreshVideoWatchSummary(Set<Long> videoIds)
    {
        if (videoIds == null)
        {
            return;
        }
        videoIds.remove(null);
        for (Long videoId : videoIds)
        {
            eduVideoMapper.refreshEduVideoWatchSummary(videoId);
        }
    }
}


