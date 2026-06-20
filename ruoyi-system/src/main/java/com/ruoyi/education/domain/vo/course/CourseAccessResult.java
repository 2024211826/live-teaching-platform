package com.ruoyi.education.domain.vo.course;

import java.io.Serializable;
import com.ruoyi.education.domain.EduCourseEnroll;

/**
 * 课程访问判断结果
 *
 * @author ruoyi
 */
public class CourseAccessResult implements Serializable
{
    private static final long serialVersionUID = 1L;

    private boolean hasAccess;

    private String reason;

    private EduCourseEnroll enroll;

    public static CourseAccessResult allowed(String reason)
    {
        return allowed(reason, null);
    }

    public static CourseAccessResult allowed(String reason, EduCourseEnroll enroll)
    {
        CourseAccessResult result = new CourseAccessResult();
        result.setHasAccess(true);
        result.setReason(reason);
        result.setEnroll(enroll);
        return result;
    }

    public static CourseAccessResult denied(String reason)
    {
        CourseAccessResult result = new CourseAccessResult();
        result.setHasAccess(false);
        result.setReason(reason);
        return result;
    }

    public boolean isHasAccess()
    {
        return hasAccess;
    }

    public void setHasAccess(boolean hasAccess)
    {
        this.hasAccess = hasAccess;
    }

    public String getReason()
    {
        return reason;
    }

    public void setReason(String reason)
    {
        this.reason = reason;
    }

    public EduCourseEnroll getEnroll()
    {
        return enroll;
    }

    public void setEnroll(EduCourseEnroll enroll)
    {
        this.enroll = enroll;
    }
}
