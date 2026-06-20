package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduLiveMute;
import org.apache.ibatis.annotations.Param;

/**
 * 直播禁言Mapper接口
 *
 * @author ruoyi
 */
public interface EduLiveMuteMapper
{
    public EduLiveMute selectEduLiveMuteByMuteId(Long muteId);

    public EduLiveMute selectActiveEduLiveMute(@Param("roomId") Long roomId, @Param("userId") Long userId, @Param("studentId") Long studentId);

    public List<EduLiveMute> selectEduLiveMuteList(EduLiveMute eduLiveMute);

    public int insertEduLiveMute(EduLiveMute eduLiveMute);

    public int updateEduLiveMute(EduLiveMute eduLiveMute);

    public int releaseEduLiveMute(@Param("muteId") Long muteId, @Param("updateBy") String updateBy);

    public int deleteEduLiveMuteByMuteId(Long muteId);

    public int deleteEduLiveMuteByMuteIds(Long[] muteIds);
}
