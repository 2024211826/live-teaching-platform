package com.ruoyi.education.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 学生对象 edu_student
 *
 * @author ruoyi
 */
public class EduStudent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 学生ID */
    private Long studentId;

    /** 关联用户ID */
    private Long userId;

    /** 学号 */
    @Excel(name = "学号")
    private String studentNo;

    /** 真实姓名 */
    @Excel(name = "真实姓名")
    private String realName;

    /** 年级 */
    @Excel(name = "年级")
    private String grade;

    /** 班级 */
    @Excel(name = "班级")
    private String className;

    /** 专业 */
    @Excel(name = "专业")
    private String major;

    /** 入学日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入学日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date admissionDate;

    /** 会员等级（0普通 1VIP 2SVIP） */
    @Excel(name = "会员等级", readConverterExp = "0=普通,1=VIP,2=SVIP")
    private String memberLevel;

    /** 会员过期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "会员过期时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date memberExpireTime;

    /** 总学习时长（分钟） */
    @Excel(name = "总学习时长")
    private Integer totalStudyTime;

    /** 已修课程数 */
    @Excel(name = "已修课程数")
    private Integer courseCount;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getStudentId()
    {
        return studentId;
    }

    public void setStudentId(Long studentId)
    {
        this.studentId = studentId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public String getStudentNo()
    {
        return studentNo;
    }

    public void setStudentNo(String studentNo)
    {
        this.studentNo = studentNo;
    }

    public String getRealName()
    {
        return realName;
    }

    public void setRealName(String realName)
    {
        this.realName = realName;
    }

    public String getGrade()
    {
        return grade;
    }

    public void setGrade(String grade)
    {
        this.grade = grade;
    }

    public String getClassName()
    {
        return className;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    public String getMajor()
    {
        return major;
    }

    public void setMajor(String major)
    {
        this.major = major;
    }

    public Date getAdmissionDate()
    {
        return admissionDate;
    }

    public void setAdmissionDate(Date admissionDate)
    {
        this.admissionDate = admissionDate;
    }

    public String getMemberLevel()
    {
        return memberLevel;
    }

    public void setMemberLevel(String memberLevel)
    {
        this.memberLevel = memberLevel;
    }

    public Date getMemberExpireTime()
    {
        return memberExpireTime;
    }

    public void setMemberExpireTime(Date memberExpireTime)
    {
        this.memberExpireTime = memberExpireTime;
    }

    public Integer getTotalStudyTime()
    {
        return totalStudyTime;
    }

    public void setTotalStudyTime(Integer totalStudyTime)
    {
        this.totalStudyTime = totalStudyTime;
    }

    public Integer getCourseCount()
    {
        return courseCount;
    }

    public void setCourseCount(Integer courseCount)
    {
        this.courseCount = courseCount;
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
            .append("studentId", getStudentId())
            .append("userId", getUserId())
            .append("studentNo", getStudentNo())
            .append("realName", getRealName())
            .append("grade", getGrade())
            .append("className", getClassName())
            .append("major", getMajor())
            .append("admissionDate", getAdmissionDate())
            .append("memberLevel", getMemberLevel())
            .append("memberExpireTime", getMemberExpireTime())
            .append("totalStudyTime", getTotalStudyTime())
            .append("courseCount", getCourseCount())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
