package com.ruoyi.education.domain.vo.statistics;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 课程统计
 *
 * @author ruoyi
 */
public class CourseStatisticsVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private Long courseId;

    private String courseName;

    private String teacherName;

    private String status;

    private String isFree;

    private Integer viewCount;

    private Long enrollCount;

    private Long studyStudentCount;

    private Long completedRecordCount;

    private BigDecimal avgProgress;

    private Long favoriteCount;

    private Long commentCount;

    private BigDecimal avgRating;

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

    public String getTeacherName()
    {
        return teacherName;
    }

    public void setTeacherName(String teacherName)
    {
        this.teacherName = teacherName;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getIsFree()
    {
        return isFree;
    }

    public void setIsFree(String isFree)
    {
        this.isFree = isFree;
    }

    public Integer getViewCount()
    {
        return viewCount;
    }

    public void setViewCount(Integer viewCount)
    {
        this.viewCount = viewCount;
    }

    public Long getEnrollCount()
    {
        return enrollCount;
    }

    public void setEnrollCount(Long enrollCount)
    {
        this.enrollCount = enrollCount;
    }

    public Long getStudyStudentCount()
    {
        return studyStudentCount;
    }

    public void setStudyStudentCount(Long studyStudentCount)
    {
        this.studyStudentCount = studyStudentCount;
    }

    public Long getCompletedRecordCount()
    {
        return completedRecordCount;
    }

    public void setCompletedRecordCount(Long completedRecordCount)
    {
        this.completedRecordCount = completedRecordCount;
    }

    public BigDecimal getAvgProgress()
    {
        return avgProgress;
    }

    public void setAvgProgress(BigDecimal avgProgress)
    {
        this.avgProgress = avgProgress;
    }

    public Long getFavoriteCount()
    {
        return favoriteCount;
    }

    public void setFavoriteCount(Long favoriteCount)
    {
        this.favoriteCount = favoriteCount;
    }

    public Long getCommentCount()
    {
        return commentCount;
    }

    public void setCommentCount(Long commentCount)
    {
        this.commentCount = commentCount;
    }

    public BigDecimal getAvgRating()
    {
        return avgRating;
    }

    public void setAvgRating(BigDecimal avgRating)
    {
        this.avgRating = avgRating;
    }
}
