package com.ruoyi.education.domain;

import java.math.BigDecimal;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 教师对象 edu_teacher
 *
 * @author ruoyi
 */
public class EduTeacher extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 教师ID */
    private Long teacherId;

    /** 关联用户ID */
    private Long userId;

    /** 教师工号 */
    @Excel(name = "教师工号")
    private String teacherNo;

    /** 真实姓名 */
    @Excel(name = "真实姓名")
    private String realName;

    /** 职称 */
    @Excel(name = "职称")
    private String title;

    /** 学历 */
    @Excel(name = "学历")
    private String education;

    /** 专业特长 */
    @Excel(name = "专业特长")
    private String specialty;

    /** 教师简介 */
    private String introduction;

    /** 教龄 */
    @Excel(name = "教龄")
    private Integer teachingYears;

    /** 授课课程数 */
    @Excel(name = "授课课程数")
    private Integer totalCourses;

    /** 授课学生数 */
    @Excel(name = "授课学生数")
    private Integer totalStudents;

    /** 教师评分 */
    @Excel(name = "教师评分")
    private BigDecimal rating;

    /** 状态（0正常 1禁用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=禁用")
    private String status;

    public Long getTeacherId()
    {
        return teacherId;
    }

    public void setTeacherId(Long teacherId)
    {
        this.teacherId = teacherId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getTeacherNo()
    {
        return teacherNo;
    }

    public void setTeacherNo(String teacherNo)
    {
        this.teacherNo = teacherNo;
    }

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getEducation()
    {
        return education;
    }

    public void setEducation(String education)
    {
        this.education = education;
    }

    public String getSpecialty()
    {
        return specialty;
    }

    public void setSpecialty(String specialty)
    {
        this.specialty = specialty;
    }

    public String getIntroduction()
    {
        return introduction;
    }

    public void setIntroduction(String introduction)
    {
        this.introduction = introduction;
    }

    public Integer getTeachingYears()
    {
        return teachingYears;
    }

    public void setTeachingYears(Integer teachingYears)
    {
        this.teachingYears = teachingYears;
    }

    public Integer getTotalCourses()
    {
        return totalCourses;
    }

    public void setTotalCourses(Integer totalCourses)
    {
        this.totalCourses = totalCourses;
    }

    public Integer getTotalStudents()
    {
        return totalStudents;
    }

    public void setTotalStudents(Integer totalStudents)
    {
        this.totalStudents = totalStudents;
    }

    public BigDecimal getRating()
    {
        return rating;
    }

    public void setRating(BigDecimal rating)
    {
        this.rating = rating;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("teacherId", getTeacherId())
            .append("userId", getUserId())
            .append("teacherNo", getTeacherNo())
            .append("realName", getRealName())
            .append("title", getTitle())
            .append("education", getEducation())
            .append("specialty", getSpecialty())
            .append("introduction", getIntroduction())
            .append("teachingYears", getTeachingYears())
            .append("totalCourses", getTotalCourses())
            .append("totalStudents", getTotalStudents())
            .append("rating", getRating())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
