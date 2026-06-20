package com.ruoyi.education.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 课程课时对象 edu_lesson
 *
 * @author ruoyi
 */
public class EduLesson extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 课时ID */
    private Long lessonId;

    /** 章节ID */
    private Long chapterId;

    /** 章节名称 */
    @Excel(name = "章节名称")
    private String chapterName;

    /** 课程ID */
    private Long courseId;

    /** 课程名称 */
    @Excel(name = "课程名称")
    private String courseName;

    /** 课时名称 */
    @Excel(name = "课时名称")
    private String lessonName;

    /** 课时序号 */
    @Excel(name = "课时序号")
    private Integer lessonNo;

    /** 课时类型（video视频 audio音频 live直播） */
    @Excel(name = "课时类型")
    private String lessonType;

    /** 视频ID */
    private Long videoId;

    /** 视频名称 */
    @Excel(name = "视频名称")
    private String videoName;

    /** 视频地址 */
    private String videoUrl;

    /** 视频时长（秒） */
    @Excel(name = "视频时长")
    private Integer videoDuration;

    /** 封面图片 */
    private String coverImage;

    /** 课时描述 */
    private String description;

    /** 是否免费试看（0否 1是） */
    @Excel(name = "是否免费试看", readConverterExp = "0=否,1=是")
    private String isFree;

    /** 状态（0正常 1禁用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=禁用")
    private String status;

    /** 观看次数 */
    @Excel(name = "观看次数")
    private Integer viewCount;

    public Long getLessonId()
    {
        return lessonId;
    }

    public void setLessonId(Long lessonId)
    {
        this.lessonId = lessonId;
    }

    public Long getChapterId()
    {
        return chapterId;
    }

    public void setChapterId(Long chapterId)
    {
        this.chapterId = chapterId;
    }

    public String getChapterName()
    {
        return chapterName;
    }

    public void setChapterName(String chapterName)
    {
        this.chapterName = chapterName;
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

    public String getLessonName()
    {
        return lessonName;
    }

    public void setLessonName(String lessonName)
    {
        this.lessonName = lessonName;
    }

    public Integer getLessonNo()
    {
        return lessonNo;
    }

    public void setLessonNo(Integer lessonNo)
    {
        this.lessonNo = lessonNo;
    }

    public String getLessonType()
    {
        return lessonType;
    }

    public void setLessonType(String lessonType)
    {
        this.lessonType = lessonType;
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

    public String getVideoUrl()
    {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl)
    {
        this.videoUrl = videoUrl;
    }

    public Integer getVideoDuration()
    {
        return videoDuration;
    }

    public void setVideoDuration(Integer videoDuration)
    {
        this.videoDuration = videoDuration;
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

    public String getIsFree()
    {
        return isFree;
    }

    public void setIsFree(String isFree)
    {
        this.isFree = isFree;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Integer getViewCount()
    {
        return viewCount;
    }

    public void setViewCount(Integer viewCount)
    {
        this.viewCount = viewCount;
    }
}
