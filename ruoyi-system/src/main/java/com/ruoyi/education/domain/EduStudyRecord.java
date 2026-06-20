package com.ruoyi.education.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 学习记录对象 edu_study_record
 *
 * @author ruoyi
 */
public class EduStudyRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long recordId;

    /** 学生ID */
    private Long studentId;

    /** 学生姓名 */
    @Excel(name = "学生姓名")
    private String studentName;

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

    /** 学习时长（秒） */
    @Excel(name = "学习时长")
    private Integer studyDuration;

    /** 学习进度（%） */
    @Excel(name = "学习进度")
    private BigDecimal progress;

    /** 最后观看位置（秒） */
    @Excel(name = "最后观看位置")
    private Integer lastPosition;

    /** 是否完成（0否 1是） */
    @Excel(name = "是否完成", readConverterExp = "0=否,1=是")
    private String isCompleted;

    /** 学习次数 */
    @Excel(name = "学习次数")
    private Integer studyCount;

    /** 最后学习时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后学习时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastStudyTime;

    public Long getRecordId()
    {
        return recordId;
    }

    public void setRecordId(Long recordId)
    {
        this.recordId = recordId;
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

    public Integer getStudyDuration()
    {
        return studyDuration;
    }

    public void setStudyDuration(Integer studyDuration)
    {
        this.studyDuration = studyDuration;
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

    public Integer getStudyCount()
    {
        return studyCount;
    }

    public void setStudyCount(Integer studyCount)
    {
        this.studyCount = studyCount;
    }

    public Date getLastStudyTime()
    {
        return lastStudyTime;
    }

    public void setLastStudyTime(Date lastStudyTime)
    {
        this.lastStudyTime = lastStudyTime;
    }
}
