package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduLiveReplay;

/**
 * 直播回放Mapper接口
 *
 * @author ruoyi
 */
public interface EduLiveReplayMapper
{
    public EduLiveReplay selectEduLiveReplayByReplayId(Long replayId);

    public List<EduLiveReplay> selectEduLiveReplayList(EduLiveReplay eduLiveReplay);

    public int insertEduLiveReplay(EduLiveReplay eduLiveReplay);

    public int updateEduLiveReplay(EduLiveReplay eduLiveReplay);

    public int publishEduLiveReplay(Long replayId);

    public int offlineEduLiveReplay(Long replayId);

    public int increaseEduLiveReplayViewCount(Long replayId);

    public int deleteEduLiveReplayByReplayId(Long replayId);

    public int deleteEduLiveReplayByReplayIds(Long[] replayIds);
}
