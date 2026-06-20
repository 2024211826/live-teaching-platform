package com.ruoyi.education.domain.vo.live;

import java.io.Serializable;

/**
 * 直播间观看汇总
 *
 * @author ruoyi
 */
public class LiveRoomWatchSummaryVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long recordCount;

    private Long userCount;

    private Long studentCount;

    private Long totalWatchDuration;

    public Long getRecordCount()
    {
        return recordCount;
    }

    public void setRecordCount(Long recordCount)
    {
        this.recordCount = recordCount;
    }

    public Long getUserCount()
    {
        return userCount;
    }

    public void setUserCount(Long userCount)
    {
        this.userCount = userCount;
    }

    public Long getStudentCount()
    {
        return studentCount;
    }

    public void setStudentCount(Long studentCount)
    {
        this.studentCount = studentCount;
    }

    public Long getTotalWatchDuration()
    {
        return totalWatchDuration;
    }

    public void setTotalWatchDuration(Long totalWatchDuration)
    {
        this.totalWatchDuration = totalWatchDuration;
    }
}
