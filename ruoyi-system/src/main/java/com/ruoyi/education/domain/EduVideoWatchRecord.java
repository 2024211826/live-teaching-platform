package com.ruoyi.education.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 视频播放记录对象 edu_video_watch_record
 *
 * @author ruoyi
 */
public class EduVideoWatchRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 播放记录ID */
    private Long watchId;

    /** 视频ID */
    private Long videoId;

    /** 视频名称 */
    @Excel(name = "视频名称")
    private String videoName;

    /** 课程ID */
    private Long courseId;

    /** 课程名称 */
    @Excel(name = "课程名称")
    private String courseName;

    /** 课时ID */
    private Long lessonId;

    /** 课时名称 */
    @Excel(name = "课时名称")
    private String lessonName;

    /** 学生ID */
    private Long studentId;

    /** 学生姓名 */
    @Excel(name = "学生姓名")
    private String studentName;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 播放时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "播放时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date playTime;

    /** 观看时长（秒） */
    @Excel(name = "观看时长")
    private Integer watchDuration;

    /** 播放进度（%） */
    @Excel(name = "播放进度")
    private BigDecimal progress;

    /** 最后观看位置（秒） */
    @Excel(name = "最后观看位置")
    private Integer lastPosition;

    /** 是否完成（0否 1是） */
    @Excel(name = "是否完成", readConverterExp = "0=否,1=是")
    private String isCompleted;

    /** 设备类型 */
    @Excel(name = "设备类型")
    private String deviceType;

    /** IP地址 */
    @Excel(name = "IP地址")
    private String ipAddress;

    public Long getWatchId()
    {
        return watchId;
    }

    public void setWatchId(Long watchId)
    {
        this.watchId = watchId;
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

    public Long getCourseId()
    {
        return courseId;
    }

    public void setCourseId(Long courseId)
    {
        this.courseId = courseId;
    }

    public String getCourseName()
    {
        return courseName;
    }

    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
    }

    public Long getLessonId()
    {
        return lessonId;
    }

    public void setLessonId(Long lessonId)
    {
        this.lessonId = lessonId;
    }

    public String getLessonName()
    {
        return lessonName;
    }

    public void setLessonName(String lessonName)
    {
        this.lessonName = lessonName;
    }

    public Long getStudentId()
    {
        return studentId;
    }

    public void setStudentId(Long studentId)
    {
        this.studentId = studentId;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Date getPlayTime()
    {
        return playTime;
    }

    public void setPlayTime(Date playTime)
    {
        this.playTime = playTime;
    }

    public Integer getWatchDuration()
    {
        return watchDuration;
    }

    public void setWatchDuration(Integer watchDuration)
    {
        this.watchDuration = watchDuration;
    }

    public BigDecimal getProgress()
    {
        return progress;
    }

    public void setProgress(BigDecimal progress)
    {
        this.progress = progress;
    }

    public Integer getLastPosition()
    {
        return lastPosition;
    }

    public void setLastPosition(Integer lastPosition)
    {
        this.lastPosition = lastPosition;
    }

    public String getIsCompleted()
    {
        return isCompleted;
    }

    public void setIsCompleted(String isCompleted)
    {
        this.isCompleted = isCompleted;
    }

    public String getDeviceType()
    {
        return deviceType;
    }

    public void setDeviceType(String deviceType)
    {
        this.deviceType = deviceType;
    }

    public String getIpAddress()
    {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }
}
