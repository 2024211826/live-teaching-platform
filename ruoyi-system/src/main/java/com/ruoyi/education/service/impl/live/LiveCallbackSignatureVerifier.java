package com.ruoyi.education.service.impl.live;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.config.EduLiveProperties;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播回调签名校验
 *
 * @author ruoyi
 */
@Component
public class LiveCallbackSignatureVerifier
{
    private static final String[] ROOM_IDENTITY_KEYS = {
            "roomId", "room_id", "roomCode", "room_code", "stream", "streamName", "stream_name"
    };

    @Autowired
    private EduLiveProperties eduLiveProperties;

    @Autowired
    private LiveCallbackPayloadParser liveCallbackPayloadParser;

    public void verify(Map<String, Object> payload, String callbackType)
    {
        EduLiveProperties.Callback callback = getCallbackConfig();
        if (!callback.isSignatureEnabled())
        {
            return;
        }

        String signSecret = callback.getSignSecret();
        if (StringUtils.isBlank(signSecret))
        {
            throw new ServiceException("直播回调签名密钥未配置");
        }

        String sign = liveCallbackPayloadParser.parseSignature(payload);
        String timestamp = liveCallbackPayloadParser.parseTimestamp(payload);
        String nonce = liveCallbackPayloadParser.parseNonce(payload);
        if (StringUtils.isAnyBlank(sign, timestamp))
        {
            throw new ServiceException("直播回调缺少签名参数");
        }

        long timestampValue = parseTimestamp(timestamp);
        long now = System.currentTimeMillis() / 1000;
        long toleranceSeconds = callback.getTimestampToleranceSeconds();
        if (toleranceSeconds > 0 && Math.abs(now - timestampValue) > toleranceSeconds)
        {
            throw new ServiceException("直播回调签名已过期");
        }

        if (!matchesCallbackSignature(payload, callbackType, timestamp, nonce, signSecret, sign))
        {
            throw new ServiceException("直播回调签名校验失败");
        }
    }

    private boolean matchesCallbackSignature(Map<String, Object> payload, String callbackType, String timestamp,
            String nonce, String signSecret, String sign)
    {
        boolean hasRoomIdentity = false;
        for (String key : ROOM_IDENTITY_KEYS)
        {
            String roomIdentity = liveCallbackPayloadParser.firstText(payload, key);
            if (StringUtils.isBlank(roomIdentity))
            {
                continue;
            }
            hasRoomIdentity = true;
            String expected = md5(callbackType + ":" + roomIdentity + ":" + timestamp + ":" + nonce + ":" + signSecret);
            if (constantTimeEquals(expected, sign))
            {
                return true;
            }
        }
        if (!hasRoomIdentity)
        {
            throw new ServiceException("直播回调缺少房间标识");
        }
        return false;
    }

    private long parseTimestamp(String timestamp)
    {
        try
        {
            return Long.parseLong(timestamp);
        }
        catch (NumberFormatException e)
        {
            throw new ServiceException("直播回调签名时间非法");
        }
    }

    private boolean constantTimeEquals(String expected, String actual)
    {
        if (expected == null || actual == null)
        {
            return false;
        }
        return MessageDigest.isEqual(expected.toLowerCase().getBytes(StandardCharsets.UTF_8),
                actual.toLowerCase().getBytes(StandardCharsets.UTF_8));
    }

    private String md5(String value)
    {
        try
        {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            byte[] bytes = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            for (byte b : bytes)
            {
                builder.append(String.format("%02x", b & 0xff));
            }
            return builder.toString();
        }
        catch (NoSuchAlgorithmException e)
        {
            throw new ServiceException("校验直播回调签名失败");
        }
    }

    private EduLiveProperties.Callback getCallbackConfig()
    {
        EduLiveProperties.Callback callback = eduLiveProperties.getCallback();
        return callback == null ? new EduLiveProperties.Callback() : callback;
    }
}
