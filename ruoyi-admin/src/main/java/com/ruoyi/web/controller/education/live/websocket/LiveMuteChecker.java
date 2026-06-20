package com.ruoyi.web.controller.education.live.websocket;

import com.ruoyi.education.domain.EduLiveMute;
import com.ruoyi.education.service.live.IEduLiveMuteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播聊天禁言检查
 *
 * @author ruoyi
 */
@Component
public class LiveMuteChecker
{
    @Autowired
    private IEduLiveMuteService liveMuteService;

    public EduLiveMute selectActiveMute(Long roomId, Long userId, Long studentId)
    {
        return liveMuteService.selectActiveEduLiveMute(roomId, userId, studentId);
    }
}

