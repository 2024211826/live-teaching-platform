package com.ruoyi.education.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 视频上传记录对象 edu_video_upload_record
 *
 * @author ruoyi
 */
public class EduVideoUploadRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 上传记录ID */
    private Long uploadId;

    /** 视频ID */
    private Long videoId;

    /** 视频名称 */
    @Excel(name = "视频名称")
    private String videoName;

    /** 原始文件名 */
    @Excel(name = "原始文件名")
    private String originalName;

    /** 存储文件名 */
    @Excel(name = "存储文件名")
    private String fileName;

    /** 文件地址 */
    private String fileUrl;

    /** 文件大小（字节） */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 文件后缀 */
    @Excel(name = "文件后缀")
    private String fileExt;

    /** 上传状态（0上传中 1成功 2失败） */
    @Excel(name = "上传状态", readConverterExp = "0=上传中,1=成功,2=失败")
    private String uploadStatus;

    /** 失败原因 */
    private String failReason;

    public Long getUploadId()
    {
        return uploadId;
    }

    public void setUploadId(Long uploadId)
    {
        this.uploadId = uploadId;
    }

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

    public String getOriginalName()
    {
        return originalName;
    }

    public void setOriginalName(String originalName)
    {
        this.originalName = originalName;
    }

    public String getFileName()
    {
        return fileName;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    public String getFileUrl()
    {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl)
    {
        this.fileUrl = fileUrl;
    }

    public Long getFileSize()
    {
        return fileSize;
    }

    public void setFileSize(Long fileSize)
    {
        this.fileSize = fileSize;
    }

    public String getFileExt()
    {
        return fileExt;
    }

    public void setFileExt(String fileExt)
    {
        this.fileExt = fileExt;
    }

    public String getUploadStatus()
    {
        return uploadStatus;
    }

    public void setUploadStatus(String uploadStatus)
    {
        this.uploadStatus = uploadStatus;
    }

    public String getFailReason()
    {
        return failReason;
    }

    public void setFailReason(String failReason)
    {
        this.failReason = failReason;
    }
}
