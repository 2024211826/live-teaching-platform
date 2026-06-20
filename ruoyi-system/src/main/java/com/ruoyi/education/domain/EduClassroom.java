package com.ruoyi.education.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 教室对象 edu_classroom
 *
 * @author ruoyi
 */
public class EduClassroom extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 教室ID */
    private Long classroomId;

    /** 教室名称 */
    @Excel(name = "教室名称")
    private String classroomName;

    /** 教室编码 */
    @Excel(name = "教室编码")
    private String classroomCode;

    /** 教室类型（normal普通 multimedia多媒体 laboratory实验室 virtual虚拟直播间） */
    @Excel(name = "教室类型")
    private String classroomType;

    /** 容纳人数 */
    @Excel(name = "容纳人数")
    private Integer capacity;

    /** 教室位置 */
    @Excel(name = "教室位置")
    private String location;

    /** 设备信息 */
    private String equipment;

    /** 教室描述 */
    private String description;

    /** 状态（0正常 1维修中 2已停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=维修中,2=已停用")
    private String status;

    /** 教室图片 */
    private String image;

    public Long getClassroomId()
    {
        return classroomId;
    }

    public void setClassroomId(Long classroomId)
    {
        this.classroomId = classroomId;
    }

    public String getClassroomName()
    {
        return classroomName;
    }

    public void setClassroomName(String classroomName)
    {
        this.classroomName = classroomName;
    }

    public String getClassroomCode()
    {
        return classroomCode;
    }

    public void setClassroomCode(String classroomCode)
    {
        this.classroomCode = classroomCode;
    }

    public String getClassroomType()
    {
        return classroomType;
    }

    public void setClassroomType(String classroomType)
    {
        this.classroomType = classroomType;
    }

    public Integer getCapacity()
    {
        return capacity;
    }

    public void setCapacity(Integer capacity)
    {
        this.capacity = capacity;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public String getEquipment()
    {
        return equipment;
    }

    public void setEquipment(String equipment)
    {
        this.equipment = equipment;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getImage()
    {
        return image;
    }

    public void setImage(String image)
    {
        this.image = image;
    }

    @Override
    public String toString()
    {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("classroomId", getClassroomId())
            .append("classroomName", getClassroomName())
            .append("classroomCode", getClassroomCode())
            .append("classroomType", getClassroomType())
            .append("capacity", getCapacity())
            .append("location", getLocation())
            .append("equipment", getEquipment())
            .append("description", getDescription())
            .append("status", getStatus())
            .append("image", getImage())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
