package com.ruoyi.education.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 课程资料对象 edu_course_material
 *
 * @author ruoyi
 */
public class EduCourseMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long materialId;

    @Excel(name = "课程ID")
    private Long courseId;

    @Excel(name = "课程")
    private String courseName;

    private Long lessonId;

    @Excel(name = "课时")
    private String lessonName;

    @Excel(name = "资料名称")
    private String materialName;

    @Excel(name = "资料类型", readConverterExp = "doc=文档,video=视频,audio=音频,image=图片,zip=压缩包,link=链接,other=其他")
    private String materialType;

    @Excel(name = "资料地址")
    private String fileUrl;

    @Excel(name = "文件大小")
    private Long fileSize;

    @Excel(name = "下载次数")
    private Integer downloadCount;

    @Excel(name = "免费", readConverterExp = "0=否,1=是")
    private String isFree;

    @Excel(name = "状态", readConverterExp = "0=正常,1=下架")
    private String status;

    public Long getMaterialId()
    {
        return materialId;
    }

    public void setMaterialId(Long materialId)
    {
        this.materialId = materialId;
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

    public String getMaterialName()
    {
        return materialName;
    }

    public void setMaterialName(String materialName)
    {
        this.materialName = materialName;
    }

    public String getMaterialType()
    {
        return materialType;
    }

    public void setMaterialType(String materialType)
    {
        this.materialType = materialType;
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

    public Integer getDownloadCount()
    {
        return downloadCount;
    }

    public void setDownloadCount(Integer downloadCount)
    {
        this.downloadCount = downloadCount;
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
}
