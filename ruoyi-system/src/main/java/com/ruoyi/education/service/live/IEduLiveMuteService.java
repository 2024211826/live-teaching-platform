package com.ruoyi.education.service.live;

import java.util.List;
import com.ruoyi.education.domain.EduLiveMute;

/**
 * 直播禁言Service接口
 *
 * @author ruoyi
 */
public interface IEduLiveMuteService
{
    public EduLiveMute selectEduLiveMuteByMuteId(Long muteId);

    public EduLiveMute selectActiveEduLiveMute(Long roomId, Long userId, Long studentId);

    public List<EduLiveMute> selectEduLiveMuteList(EduLiveMute eduLiveMute);

    public int insertEduLiveMute(EduLiveMute eduLiveMute);

    public int updateEduLiveMute(EduLiveMute eduLiveMute);

    public int releaseEduLiveMute(Long muteId, String updateBy);

    public int deleteEduLiveMuteByMuteIds(Long[] muteIds);

    public int deleteEduLiveMuteByMuteId(Long muteId);
}

