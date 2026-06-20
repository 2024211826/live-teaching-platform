package com.ruoyi.education.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 直播间对象 edu_live_room
 *
 * @author ruoyi
 */
public class EduLiveRoom extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 直播间ID */
    private Long roomId;

    /** 直播间名称 */
    @Excel(name = "直播间名称")
    private String roomName;

    /** 直播间编码 */
    @Excel(name = "直播间编码")
    private String roomCode;

    /** 关联课程ID */
    private Long courseId;

    /** 课程名称 */
    @Excel(name = "课程名称")
    private String courseName;

    /** 教师ID */
    private Long teacherId;

    /** 教师姓名 */
    @Excel(name = "教师姓名")
    private String teacherName;

    /** 封面图片 */
    private String coverImage;

    /** 直播间描述 */
    private String description;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 直播时长（分钟） */
    @Excel(name = "直播时长")
    private Integer duration;

    /** 最大观看人数 */
    @Excel(name = "最大观看人数")
    private Integer maxViewers;

    /** 当前观看人数 */
    @Excel(name = "当前观看人数")
    private Integer currentViewers;

    /** 总观看人数 */
    @Excel(name = "总观看人数")
    private Integer totalViewers;

    /** 点赞数 */
    @Excel(name = "点赞数")
    private Integer likeCount;

    /** 状态（pending未开始 living直播中 paused已暂停 ended已结束 cancelled已取消） */
    @Excel(name = "状态")
    private String status;

    /** 直播类型（public公开 private私有 password密码） */
    @Excel(name = "直播类型")
    private String liveType;

    /** 直播密码 */
    private String password;

    /** 推流地址 */
    private String pushUrl;

    /** 播放地址 */
    private String playUrl;

    /** 录制地址 */
    private String recordUrl;

    /** 是否录制（0否 1是） */
    @Excel(name = "是否录制", readConverterExp = "0=否,1=是")
    private String isRecord;

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public String getRoomName()
    {
        return roomName;
    }

    public void setRoomName(String roomName)
    {
        this.roomName = roomName;
    }

    public String getRoomCode()
    {
        return roomCode;
    }

    public void setRoomCode(String roomCode)
    {
        this.roomCode = roomCode;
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

    public Long getTeacherId()
    {
        return teacherId;
    }

    public void setTeacherId(Long teacherId)
    {
        this.teacherId = teacherId;
    }

    public String getTeacherName()
    {
        return teacherName;
    }

    public void setTeacherName(String teacherName)
    {
        this.teacherName = teacherName;
    }

    public String getCoverImage()
    {
        return coverImage;
    }

    public void setCoverImage(String coverImage)
    {
        this.coverImage = coverImage;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setDuration(Integer duration)
    {
        this.duration = duration;
    }

    public Integer getMaxViewers()
    {
        return maxViewers;
    }

    public void setMaxViewers(Integer maxViewers)
    {
        this.maxViewers = maxViewers;
    }

    public Integer getCurrentViewers()
    {
        return currentViewers;
    }

    public void setCurrentViewers(Integer currentViewers)
    {
        this.currentViewers = currentViewers;
    }

    public Integer getTotalViewers()
    {
        return totalViewers;
    }

    public void setTotalViewers(Integer totalViewers)
    {
        this.totalViewers = totalViewers;
    }

    public Integer getLikeCount()
    {
        return likeCount;
    }

    public void setLikeCount(Integer likeCount)
    {
        this.likeCount = likeCount;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getLiveType()
    {
        return liveType;
    }

    public void setLiveType(String liveType)
    {
        this.liveType = liveType;
    }

    public String getPassword()
    {
        return password;
    }

    public void setPassword(String password)
    {
        this.password = password;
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

    public String getRecordUrl()
    {
        return recordUrl;
    }

    public void setRecordUrl(String recordUrl)
    {
        this.recordUrl = recordUrl;
    }

    public String getIsRecord()
    {
        return isRecord;
    }

    public void setIsRecord(String isRecord)
    {
        this.isRecord = isRecord;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("roomId", getRoomId())
            .append("roomName", getRoomName())
            .append("roomCode", getRoomCode())
            .append("courseId", getCourseId())
            .append("courseName", getCourseName())
            .append("teacherId", getTeacherId())
            .append("teacherName", getTeacherName())
            .append("coverImage", getCoverImage())
            .append("description", getDescription())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("duration", getDuration())
            .append("maxViewers", getMaxViewers())
            .append("currentViewers", getCurrentViewers())
            .append("totalViewers", getTotalViewers())
            .append("likeCount", getLikeCount())
            .append("status", getStatus())
            .append("liveType", getLiveType())
            .append("password", getPassword())
            .append("pushUrl", getPushUrl())
            .append("playUrl", getPlayUrl())
            .append("recordUrl", getRecordUrl())
            .append("isRecord", getIsRecord())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
