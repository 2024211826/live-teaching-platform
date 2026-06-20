package com.ruoyi.education.domain.vo.live;

import java.io.Serializable;
import java.util.Date;

/**
 * 直播推流/播放签名地址
 *
 * @author ruoyi
 */
public class StreamAddressVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long roomId;

    private String roomCode;

    private String pushUrl;

    private String playUrl;

    private Long expireAt;

    private Date expireTime;

    private Integer expireMinutes;

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public String getRoomCode()
    {
        return roomCode;
    }

    public void setRoomCode(String roomCode)
    {
        this.roomCode = roomCode;
    }

    public String getPushUrl()
    {
        return pushUrl;
    }

    public void setPushUrl(String pushUrl)
    {
        this.pushUrl = pushUrl;
    }

    public String getPlayUrl()
    {
        return playUrl;
    }

    public void setPlayUrl(String playUrl)
    {
        this.playUrl = playUrl;
    }

    public Long getExpireAt()
    {
        return expireAt;
    }

    public void setExpireAt(Long expireAt)
    {
        this.expireAt = expireAt;
    }

    public Date getExpireTime()
    {
        return expireTime;
    }

    public void setExpireTime(Date expireTime)
    {
        this.expireTime = expireTime;
    }

    public Integer getExpireMinutes()
    {
        return expireMinutes;
    }

    public void setExpireMinutes(Integer expireMinutes)
    {
        this.expireMinutes = expireMinutes;
    }
}
