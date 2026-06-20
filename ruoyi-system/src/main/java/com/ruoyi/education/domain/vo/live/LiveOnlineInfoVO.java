package com.ruoyi.education.domain.vo.live;

import java.io.Serializable;

/**
 * 直播在线信息
 *
 * @author ruoyi
 */
public class LiveOnlineInfoVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long roomId;

    private Integer onlineCount;

    private Integer userCount;

    private Integer studentCount;

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public Integer getOnlineCount()
    {
        return onlineCount;
    }

    public void setOnlineCount(Integer onlineCount)
    {
        this.onlineCount = onlineCount;
    }

    public Integer getUserCount()
    {
        return userCount;
    }

    public void setUserCount(Integer userCount)
    {
        this.userCount = userCount;
    }

    public Integer getStudentCount()
    {
        return studentCount;
    }

    public void setStudentCount(Integer studentCount)
    {
        this.studentCount = studentCount;
    }
}
