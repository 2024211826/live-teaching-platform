package com.ruoyi.education.service.impl.live;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLiveReplay;
import com.ruoyi.education.mapper.EduLiveReplayMapper;
import com.ruoyi.education.service.live.IEduLiveReplayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播回放Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLiveReplayServiceImpl implements IEduLiveReplayService
{
    @Autowired
    private EduLiveReplayMapper eduLiveReplayMapper;

    @Override
    public EduLiveReplay selectEduLiveReplayByReplayId(Long replayId)
    {
        return eduLiveReplayMapper.selectEduLiveReplayByReplayId(replayId);
    }

    @Override
    public List<EduLiveReplay> selectEduLiveReplayList(EduLiveReplay eduLiveReplay)
    {
        return eduLiveReplayMapper.selectEduLiveReplayList(eduLiveReplay);
    }

    @Override
    public int insertEduLiveReplay(EduLiveReplay eduLiveReplay)
    {
        eduLiveReplay.setCreateTime(DateUtils.getNowDate());
        if (eduLiveReplay.getStatus() == null)
        {
            eduLiveReplay.setStatus(EduStatusConstants.LIVE_REPLAY_PENDING);
        }
        if (EduStatusConstants.LIVE_REPLAY_PUBLISHED.equals(eduLiveReplay.getStatus())
                && eduLiveReplay.getPublishTime() == null)
        {
            eduLiveReplay.setPublishTime(DateUtils.getNowDate());
        }
        if (eduLiveReplay.getViewCount() == null)
        {
            eduLiveReplay.setViewCount(0);
        }
        return eduLiveReplayMapper.insertEduLiveReplay(eduLiveReplay);
    }

    @Override
    public int updateEduLiveReplay(EduLiveReplay eduLiveReplay)
    {
        eduLiveReplay.setUpdateTime(DateUtils.getNowDate());
        if (EduStatusConstants.LIVE_REPLAY_PUBLISHED.equals(eduLiveReplay.getStatus())
                && eduLiveReplay.getPublishTime() == null)
        {
            eduLiveReplay.setPublishTime(DateUtils.getNowDate());
        }
        return eduLiveReplayMapper.updateEduLiveReplay(eduLiveReplay);
    }

    @Override
    public int publishEduLiveReplay(Long replayId)
    {
        return eduLiveReplayMapper.publishEduLiveReplay(replayId);
    }

    @Override
    public int offlineEduLiveReplay(Long replayId)
    {
        return eduLiveReplayMapper.offlineEduLiveReplay(replayId);
    }

    @Override
    public int increaseEduLiveReplayViewCount(Long replayId)
    {
        return eduLiveReplayMapper.increaseEduLiveReplayViewCount(replayId);
    }

    @Override
    public int deleteEduLiveReplayByReplayIds(Long[] replayIds)
    {
        return eduLiveReplayMapper.deleteEduLiveReplayByReplayIds(replayIds);
    }

    @Override
    public int deleteEduLiveReplayByReplayId(Long replayId)
    {
        return eduLiveReplayMapper.deleteEduLiveReplayByReplayId(replayId);
    }
}


