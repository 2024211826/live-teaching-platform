package com.ruoyi.education.service.impl.live;

import java.util.Map;
import com.ruoyi.education.domain.vo.live.LiveCallbackResultVO;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;
import com.ruoyi.education.service.live.IEduLiveStreamService;
import com.ruoyi.education.service.impl.live.EduLiveCallbackService;
import com.ruoyi.education.service.impl.live.EduLiveStreamAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播流增强Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLiveStreamServiceImpl implements IEduLiveStreamService
{
    @Autowired
    private EduLiveStreamAddressService eduLiveStreamAddressService;

    @Autowired
    private EduLiveCallbackService eduLiveCallbackService;

    @Override
    public StreamAddressVO generateStreamAddress(Long roomId, Integer expireMinutes, boolean persist)
    {
        return eduLiveStreamAddressService.generateStreamAddress(roomId, expireMinutes, persist);
    }

    @Override
    public LiveCallbackResultVO handlePublishCallback(Map<String, Object> payload)
    {
        return eduLiveCallbackService.handlePublishCallback(payload);
    }

    @Override
    public LiveCallbackResultVO handleUnpublishCallback(Map<String, Object> payload)
    {
        return eduLiveCallbackService.handleUnpublishCallback(payload);
    }

    @Override
    public LiveCallbackResultVO handleRecordCallback(Map<String, Object> payload)
    {
        return eduLiveCallbackService.handleRecordCallback(payload);
    }
}


