package com.ruoyi.web.controller.education.live.websocket;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.utils.StringUtils;
import jakarta.websocket.Session;

/**
 * 直播WebSocket消息工具
 *
 * @author ruoyi
 */
public final class LiveSocketMessageUtils
{
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private LiveSocketMessageUtils()
    {
    }

    public static Map<String, Object> parsePayload(String message)
    {
        if (StringUtils.isBlank(message))
        {
            return Collections.emptyMap();
        }
        try
        {
            return OBJECT_MAPPER.readValue(message, new TypeReference<Map<String, Object>>() {});
        }
        catch (Exception e)
        {
            Map<String, Object> payload = new HashMap<>();
            payload.put("content", message);
            return payload;
        }
    }

    public static String firstParam(Session session, String key)
    {
        if (session == null || session.getRequestParameterMap() == null)
        {
            return null;
        }
        List<String> values = session.getRequestParameterMap().get(key);
        return values == null || values.isEmpty() ? null : values.get(0);
    }

    public static String firstText(Map<String, Object> payload, String... keys)
    {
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

    public static Long toLong(Object value)
    {
        if (value == null)
        {
            return null;
        }
        if (value instanceof Number)
        {
            return ((Number) value).longValue();
        }
        try
        {
            String text = String.valueOf(value);
            return StringUtils.isBlank(text) ? null : Long.valueOf(text);
        }
        catch (Exception e)
        {
            return null;
        }
    }
}
