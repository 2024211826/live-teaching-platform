package com.ruoyi.education.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 视频资源对象 edu_video
 *
 * @author ruoyi
 */
public class EduVideo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 视频ID */
    private Long videoId;

    /** 视频名称 */
    @Excel(name = "视频名称")
    private String videoName;

    /** 视频编码 */
    @Excel(name = "视频编码")
    private String videoCode;

    /** 原始文件名 */
    @Excel(name = "原始文件名")
    private String originalName;

    /** 视频地址 */
    private String videoUrl;

    /** 封面图片 */
    private String coverImage;

    /** 文件大小（字节） */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 视频时长（秒） */
    @Excel(name = "视频时长")
    private Integer duration;

    /** 文件后缀 */
    @Excel(name = "文件后缀")
    private String fileExt;

    /** 分辨率 */
    @Excel(name = "分辨率")
    private String resolution;

    /** 状态（0待审核 1审核通过 2审核拒绝 3已下架） */
    @Excel(name = "状态", readConverterExp = "0=待审核,1=审核通过,2=审核拒绝,3=已下架")
    private String status;

    /** 审核人 */
    @Excel(name = "审核人")
    private String auditBy;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 审核备注 */
    private String auditRemark;

    /** 播放次数 */
    @Excel(name = "播放次数")
    private Integer playCount;

    /** 学习人数 */
    @Excel(name = "学习人数")
    private Integer studyCount;

    /** 总观看时长（秒） */
    @Excel(name = "总观看时长")
    private Integer totalWatchDuration;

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

    public String getVideoCode()
    {
        return videoCode;
    }

    public void setVideoCode(String videoCode)
    {
        this.videoCode = videoCode;
    }

    public String getOriginalName()
    {
        return originalName;
    }

    public void setOriginalName(String originalName)
    {
        this.originalName = originalName;
    }

    public String getVideoUrl()
    {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl)
    {
        this.videoUrl = videoUrl;
    }

    public String getCoverImage()
    {
        return coverImage;
    }

    public void setCoverImage(String coverImage)
    {
        this.coverImage = coverImage;
    }

    public Long getFileSize()
    {
        return fileSize;
    }

    public void setFileSize(Long fileSize)
    {
        this.fileSize = fileSize;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setDuration(Integer duration)
    {
        this.duration = duration;
    }

    public String getFileExt()
    {
        return fileExt;
    }

    public void setFileExt(String fileExt)
    {
        this.fileExt = fileExt;
    }

    public String getResolution()
    {
        return resolution;
    }

    public void setResolution(String resolution)
    {
        this.resolution = resolution;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getAuditBy()
    {
        return auditBy;
    }

    public void setAuditBy(String auditBy)
    {
        this.auditBy = auditBy;
    }

    public Date getAuditTime()
    {
        return auditTime;
    }

    public void setAuditTime(Date auditTime)
    {
        this.auditTime = auditTime;
    }

    public String getAuditRemark()
    {
        return auditRemark;
    }

    public void setAuditRemark(String auditRemark)
    {
        this.auditRemark = auditRemark;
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

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("videoId", getVideoId())
            .append("videoName", getVideoName())
            .append("videoCode", getVideoCode())
            .append("originalName", getOriginalName())
            .append("videoUrl", getVideoUrl())
            .append("coverImage", getCoverImage())
            .append("fileSize", getFileSize())
            .append("duration", getDuration())
            .append("fileExt", getFileExt())
            .append("resolution", getResolution())
            .append("status", getStatus())
            .append("auditBy", getAuditBy())
            .append("auditTime", getAuditTime())
            .append("auditRemark", getAuditRemark())
            .append("playCount", getPlayCount())
            .append("studyCount", getStudyCount())
            .append("totalWatchDuration", getTotalWatchDuration())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
