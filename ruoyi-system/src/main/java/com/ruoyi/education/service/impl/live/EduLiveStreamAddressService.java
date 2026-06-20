package com.ruoyi.education.service.impl.live;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.config.EduLiveProperties;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播推流/播放地址签名服务
 *
 * @author ruoyi
 */
@Service
public class EduLiveStreamAddressService
{
    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    @Autowired
    private EduLiveProperties eduLiveProperties;

    public StreamAddressVO generateStreamAddress(Long roomId, Integer expireMinutes, boolean persist)
    {
        EduLiveRoom room = eduLiveRoomMapper.selectEduLiveRoomByRoomId(roomId);
        if (room == null)
        {
            throw new ServiceException("直播间不存在");
        }

        int minutes = normalizeExpireMinutes(expireMinutes);
        long expireAt = System.currentTimeMillis() / 1000 + minutes * 60L;
        String roomCode = StringUtils.defaultIfBlank(room.getRoomCode(), "room-" + room.getRoomId());
        String basePushUrl = normalizeBaseUrl(room.getPushUrl(),
                renderTemplate(getStreamConfig().getPushUrlTemplate(), room, roomCode), "push");
        String basePlayUrl = normalizeBaseUrl(room.getPlayUrl(),
                renderTemplate(getStreamConfig().getPlayUrlTemplate(), room, roomCode), "play");
        String pushUrl = appendSignedQuery(basePushUrl, room, "push", expireAt);
        String playUrl = appendSignedQuery(basePlayUrl, room, "play", expireAt);

        if (persist)
        {
            EduLiveRoom update = new EduLiveRoom();
            update.setRoomId(room.getRoomId());
            update.setPushUrl(pushUrl);
            update.setPlayUrl(playUrl);
            update.setUpdateTime(DateUtils.getNowDate());
            eduLiveRoomMapper.updateEduLiveRoom(update);
        }

        StreamAddressVO result = new StreamAddressVO();
        result.setRoomId(room.getRoomId());
        result.setRoomCode(roomCode);
        result.setPushUrl(pushUrl);
        result.setPlayUrl(playUrl);
        result.setExpireAt(expireAt);
        result.setExpireTime(new Date(expireAt * 1000L));
        result.setExpireMinutes(minutes);
        return result;
    }

    private int normalizeExpireMinutes(Integer expireMinutes)
    {
        int defaultExpireMinutes = getStreamConfig().getDefaultExpireMinutes();
        int maxExpireMinutes = getStreamConfig().getMaxExpireMinutes();
        if (defaultExpireMinutes <= 0)
        {
            defaultExpireMinutes = 120;
        }
        if (maxExpireMinutes <= 0)
        {
            maxExpireMinutes = 24 * 60;
        }
        if (expireMinutes == null || expireMinutes <= 0)
        {
            return defaultExpireMinutes;
        }
        return Math.min(expireMinutes, maxExpireMinutes);
    }

    private String normalizeBaseUrl(String value, String defaultValue, String streamType)
    {
        String fallbackUrl = stripQuery(defaultValue);
        String url = stripQuery(StringUtils.defaultIfBlank(value, fallbackUrl));
        if (isLegacyLocalDemoUrl(url, streamType))
        {
            return fallbackUrl;
        }
        return url;
    }

    private String stripQuery(String url)
    {
        int queryIndex = url.indexOf('?');
        return queryIndex >= 0 ? url.substring(0, queryIndex) : url;
    }

    private boolean isLegacyLocalDemoUrl(String url, String streamType)
    {
        String lowerUrl = url.toLowerCase();
        if ("push".equals(streamType))
        {
            return lowerUrl.startsWith("rtmp://127.0.0.1/live/")
                    || lowerUrl.startsWith("rtmp://localhost/live/");
        }
        if ("play".equals(streamType))
        {
            return lowerUrl.startsWith("http://127.0.0.1/live/")
                    || lowerUrl.startsWith("http://localhost/live/");
        }
        return false;
    }

    private String appendSignedQuery(String baseUrl, EduLiveRoom room, String streamType, long expireAt)
    {
        String roomCode = StringUtils.defaultIfBlank(room.getRoomCode(), "room-" + room.getRoomId());
        String signSecret = getStreamConfig().getSignSecret();
        if (StringUtils.isBlank(signSecret))
        {
            throw new ServiceException("直播签名密钥未配置");
        }
        String sign = md5(room.getRoomId() + ":" + roomCode + ":" + streamType + ":" + expireAt + ":" + signSecret);
        String separator = baseUrl.contains("?") ? "&" : "?";
        return baseUrl + separator + "expire=" + expireAt + "&sign=" + encode(sign);
    }

    private String renderTemplate(String template, EduLiveRoom room, String roomCode)
    {
        if (StringUtils.isBlank(template))
        {
            throw new ServiceException("直播地址模板未配置");
        }
        return template.replace("{roomId}", String.valueOf(room.getRoomId())).replace("{roomCode}", roomCode);
    }

    private EduLiveProperties.Stream getStreamConfig()
    {
        EduLiveProperties.Stream stream = eduLiveProperties.getStream();
        return stream == null ? new EduLiveProperties.Stream() : stream;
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
            throw new ServiceException("生成直播签名失败");
        }
    }

    private String encode(String value)
    {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
