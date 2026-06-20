package com.ruoyi.education.service.impl.live;

import java.util.Map;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.config.EduLiveProperties;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLiveReplay;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.domain.vo.live.LiveCallbackResultVO;
import com.ruoyi.education.mapper.EduLiveRoomMapper;
import com.ruoyi.education.service.live.IEduLiveReplayService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 直播平台回调处理服务
 *
 * @author ruoyi
 */
@Service
public class EduLiveCallbackService
{
    @Autowired
    private EduLiveRoomMapper eduLiveRoomMapper;

    @Autowired
    private IEduLiveReplayService eduLiveReplayService;

    @Autowired
    private EduLiveProperties eduLiveProperties;

    @Autowired
    private LiveRoomStateService liveRoomStateService;

    @Autowired
    private LiveCallbackPayloadParser liveCallbackPayloadParser;

    @Autowired
    private LiveCallbackSignatureVerifier liveCallbackSignatureVerifier;

    @Transactional
    public LiveCallbackResultVO handlePublishCallback(Map<String, Object> payload)
    {
        liveCallbackSignatureVerifier.verify(payload, "publish");
        EduLiveRoom room = resolveRoom(payload);
        if (!LiveRoomStateService.STATUS_LIVING.equals(normalizeStatus(room.getStatus())))
        {
            liveRoomStateService.start(room.getRoomId());
        }
        return buildStatusResult(room.getRoomId(), LiveRoomStateService.STATUS_LIVING);
    }

    @Transactional
    public LiveCallbackResultVO handleUnpublishCallback(Map<String, Object> payload)
    {
        liveCallbackSignatureVerifier.verify(payload, "unpublish");
        EduLiveRoom room = resolveRoom(payload);
        String status = normalizeStatus(room.getStatus());
        if (LiveRoomStateService.STATUS_CANCELLED.equals(status))
        {
            return buildStatusResult(room.getRoomId(), LiveRoomStateService.STATUS_CANCELLED);
        }
        if (!LiveRoomStateService.STATUS_ENDED.equals(status))
        {
            liveRoomStateService.end(room.getRoomId());
        }
        return buildStatusResult(room.getRoomId(), LiveRoomStateService.STATUS_ENDED);
    }

    @Transactional
    public LiveCallbackResultVO handleRecordCallback(Map<String, Object> payload)
    {
        liveCallbackSignatureVerifier.verify(payload, "record");
        EduLiveRoom room = resolveRoom(payload);
        String recordUrl = liveCallbackPayloadParser.parseRecordUrl(payload);
        if (StringUtils.isBlank(recordUrl))
        {
            String roomCode = StringUtils.defaultIfBlank(room.getRoomCode(), "room-" + room.getRoomId());
            recordUrl = renderTemplate(getStreamConfig().getRecordUrlTemplate(), room, roomCode);
        }

        EduLiveRoom update = new EduLiveRoom();
        update.setRoomId(room.getRoomId());
        update.setRecordUrl(recordUrl);
        update.setUpdateTime(DateUtils.getNowDate());
        eduLiveRoomMapper.updateEduLiveRoom(update);

        EduLiveReplay replay = new EduLiveReplay();
        replay.setRoomId(room.getRoomId());
        replay.setCourseId(room.getCourseId());
        replay.setTeacherId(room.getTeacherId());
        replay.setTitle(StringUtils.defaultIfBlank(liveCallbackPayloadParser.parseReplayTitle(payload),
                room.getRoomName() + "回放"));
        replay.setReplayUrl(recordUrl);
        replay.setCoverImage(room.getCoverImage());
        replay.setDuration(liveCallbackPayloadParser.parseDuration(payload));
        replay.setFileSize(liveCallbackPayloadParser.parseFileSize(payload));
        replay.setStatus(EduStatusConstants.LIVE_REPLAY_PUBLISHED);
        replay.setPublishTime(DateUtils.getNowDate());
        replay.setCreateBy("callback");
        eduLiveReplayService.insertEduLiveReplay(replay);

        LiveCallbackResultVO result = new LiveCallbackResultVO();
        result.setRoomId(room.getRoomId());
        result.setReplayId(replay.getReplayId());
        result.setReplayUrl(recordUrl);
        return result;
    }

    private EduLiveRoom resolveRoom(Map<String, Object> payload)
    {
        Long roomId = liveCallbackPayloadParser.parseRoomId(payload);
        if (roomId != null)
        {
            EduLiveRoom room = eduLiveRoomMapper.selectEduLiveRoomByRoomId(roomId);
            if (room != null)
            {
                return room;
            }
        }
        String roomCode = liveCallbackPayloadParser.parseRoomCode(payload);
        if (StringUtils.isNotBlank(roomCode))
        {
            EduLiveRoom room = eduLiveRoomMapper.selectEduLiveRoomByRoomCode(roomCode);
            if (room != null)
            {
                return room;
            }
        }
        throw new ServiceException("直播间不存在或回调参数缺少 roomId/roomCode");
    }

    private LiveCallbackResultVO buildStatusResult(Long roomId, String status)
    {
        LiveCallbackResultVO result = new LiveCallbackResultVO();
        result.setRoomId(roomId);
        result.setStatus(status);
        return result;
    }

    private String normalizeStatus(String status)
    {
        return StringUtils.defaultIfBlank(status, LiveRoomStateService.STATUS_PENDING);
    }

    private String renderTemplate(String template, EduLiveRoom room, String roomCode)
    {
        if (StringUtils.isBlank(template))
        {
            throw new ServiceException("直播回放地址模板未配置");
        }
        return template.replace("{roomId}", String.valueOf(room.getRoomId())).replace("{roomCode}", roomCode);
    }

    private EduLiveProperties.Stream getStreamConfig()
    {
        EduLiveProperties.Stream stream = eduLiveProperties.getStream();
        return stream == null ? new EduLiveProperties.Stream() : stream;
    }
}

