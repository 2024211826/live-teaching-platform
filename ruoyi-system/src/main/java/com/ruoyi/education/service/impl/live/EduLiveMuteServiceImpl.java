package com.ruoyi.education.service.impl.live;

import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLiveMute;
import com.ruoyi.education.mapper.EduLiveMuteMapper;
import com.ruoyi.education.service.live.IEduLiveMuteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播禁言Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLiveMuteServiceImpl implements IEduLiveMuteService
{
    @Autowired
    private EduLiveMuteMapper eduLiveMuteMapper;

    @Override
    public EduLiveMute selectEduLiveMuteByMuteId(Long muteId)
    {
        return eduLiveMuteMapper.selectEduLiveMuteByMuteId(muteId);
    }

    @Override
    public EduLiveMute selectActiveEduLiveMute(Long roomId, Long userId, Long studentId)
    {
        if (roomId == null || (userId == null && studentId == null))
        {
            return null;
        }
        return eduLiveMuteMapper.selectActiveEduLiveMute(roomId, userId, studentId);
    }

    @Override
    public List<EduLiveMute> selectEduLiveMuteList(EduLiveMute eduLiveMute)
    {
        return eduLiveMuteMapper.selectEduLiveMuteList(eduLiveMute);
    }

    @Override
    public int insertEduLiveMute(EduLiveMute eduLiveMute)
    {
        if (eduLiveMute.getRoomId() == null)
        {
            throw new ServiceException("直播间不能为空");
        }
        if (eduLiveMute.getUserId() == null && eduLiveMute.getStudentId() == null)
        {
            throw new ServiceException("用户ID和学生ID至少填写一个");
        }
        if (eduLiveMute.getStartTime() == null)
        {
            eduLiveMute.setStartTime(DateUtils.getNowDate());
        }
        if (StringUtils.isBlank(eduLiveMute.getStatus()))
        {
            eduLiveMute.setStatus(EduStatusConstants.LIVE_MUTE_ACTIVE);
        }
        if (eduLiveMute.getCreateTime() == null)
        {
            eduLiveMute.setCreateTime(DateUtils.getNowDate());
        }
        return eduLiveMuteMapper.insertEduLiveMute(eduLiveMute);
    }

    @Override
    public int updateEduLiveMute(EduLiveMute eduLiveMute)
    {
        eduLiveMute.setUpdateTime(DateUtils.getNowDate());
        return eduLiveMuteMapper.updateEduLiveMute(eduLiveMute);
    }

    @Override
    public int releaseEduLiveMute(Long muteId, String updateBy)
    {
        return eduLiveMuteMapper.releaseEduLiveMute(muteId, updateBy);
    }

    @Override
    public int deleteEduLiveMuteByMuteIds(Long[] muteIds)
    {
        return eduLiveMuteMapper.deleteEduLiveMuteByMuteIds(muteIds);
    }

    @Override
    public int deleteEduLiveMuteByMuteId(Long muteId)
    {
        return eduLiveMuteMapper.deleteEduLiveMuteByMuteId(muteId);
    }
}


