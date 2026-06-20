package com.ruoyi.education.domain.vo.study;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 视频观看汇总
 *
 * @author ruoyi
 */
public class VideoWatchSummaryVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long videoId;

    private String videoName;

    private Integer playCount;

    private Integer studyCount;

    private Integer totalWatchDuration;

    private Long recordCount;

    private Long userCount;

    private Long studentCount;

    private BigDecimal avgProgress;

    private Long completedCount;

    public Long getVideoId()
    {
        return videoId;
    }

    public void setVideoId(Long videoId)
    {
        this.videoId = videoId;
    }

    public String getVideoName()
    {
        return videoName;
    }

    public void setVideoName(String videoName)
    {
        this.videoName = videoName;
    }

    public Integer getPlayCount()
    {
        return playCount;
    }

    public void setPlayCount(Integer playCount)
    {
        this.playCount = playCount;
    }

    public Integer getStudyCount()
    {
        return studyCount;
    }

    public void setStudyCount(Integer studyCount)
    {
        this.studyCount = studyCount;
    }

    public Integer getTotalWatchDuration()
    {
        return totalWatchDuration;
    }

    public void setTotalWatchDuration(Integer totalWatchDuration)
    {
        this.totalWatchDuration = totalWatchDuration;
    }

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

    public BigDecimal getAvgProgress()
    {
        return avgProgress;
    }

    public void setAvgProgress(BigDecimal avgProgress)
    {
        this.avgProgress = avgProgress;
    }

    public Long getCompletedCount()
    {
        return completedCount;
    }

    public void setCompletedCount(Long completedCount)
    {
        this.completedCount = completedCount;
    }
}
