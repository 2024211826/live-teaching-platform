package com.ruoyi.education.service.impl.live;

import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

/**
 * 直播回调payload字段解析
 *
 * @author ruoyi
 */
@Component
public class LiveCallbackPayloadParser
{
    public Long parseRoomId(Map<String, Object> payload)
    {
        return firstLong(payload, "roomId", "room_id");
    }

    public String parseRoomCode(Map<String, Object> payload)
    {
        return firstText(payload, "roomCode", "room_code", "stream", "streamName", "stream_name");
    }

    public String parseRecordUrl(Map<String, Object> payload)
    {
        return firstText(payload, "recordUrl", "record_url", "replayUrl", "fileUrl", "url");
    }

    public String parseReplayTitle(Map<String, Object> payload)
    {
        return firstText(payload, "title", "replayTitle");
    }

    public Integer parseDuration(Map<String, Object> payload)
    {
        return firstInteger(payload, "duration", "durationSeconds");
    }

    public Long parseFileSize(Map<String, Object> payload)
    {
        return firstLong(payload, "fileSize", "file_size", "size");
    }

    public String parseSignature(Map<String, Object> payload)
    {
        return firstText(payload, "sign", "signature");
    }

    public String parseTimestamp(Map<String, Object> payload)
    {
        return firstText(payload, "timestamp", "ts");
    }

    public String parseNonce(Map<String, Object> payload)
    {
        return StringUtils.defaultString(firstText(payload, "nonce"));
    }

    public String firstText(Map<String, Object> payload, String... keys)
    {
        if (payload == null)
        {
            return null;
        }
        for (String key : keys)
        {
            Object value = payload.get(key);
            if (value != null && StringUtils.isNotBlank(String.valueOf(value)))
            {
                return String.valueOf(value);
            }
        }
        return null;
    }

    public Long firstLong(Map<String, Object> payload, String... keys)
    {
        String value = firstText(payload, keys);
        if (StringUtils.isBlank(value))
        {
            return null;
        }
        try
        {
            return Long.valueOf(value);
        }
        catch (NumberFormatException e)
        {
            return null;
        }
    }

    public Integer firstInteger(Map<String, Object> payload, String... keys)
    {
        Long value = firstLong(payload, keys);
        return value == null ? null : value.intValue();
    }
}
