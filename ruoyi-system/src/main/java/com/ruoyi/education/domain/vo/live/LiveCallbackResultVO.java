package com.ruoyi.education.domain.vo.live;

import java.io.Serializable;

/**
 * 直播回调处理结果
 *
 * @author ruoyi
 */
public class LiveCallbackResultVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long roomId;

    private String status;

    private Long replayId;

    private String replayUrl;

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Long getReplayId()
    {
        return replayId;
    }

    public void setReplayId(Long replayId)
    {
        this.replayId = replayId;
    }

    public String getReplayUrl()
    {
        return replayUrl;
    }

    public void setReplayUrl(String replayUrl)
    {
        this.replayUrl = replayUrl;
    }
}
