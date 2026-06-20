package com.ruoyi.education.service.live;

import java.util.Map;
import com.ruoyi.education.domain.vo.live.LiveCallbackResultVO;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;

/**
 * 直播流增强Service接口
 *
 * @author ruoyi
 */
public interface IEduLiveStreamService
{
    public StreamAddressVO generateStreamAddress(Long roomId, Integer expireMinutes, boolean persist);

    public LiveCallbackResultVO handlePublishCallback(Map<String, Object> payload);

    public LiveCallbackResultVO handleUnpublishCallback(Map<String, Object> payload);

    public LiveCallbackResultVO handleRecordCallback(Map<String, Object> payload);
}

