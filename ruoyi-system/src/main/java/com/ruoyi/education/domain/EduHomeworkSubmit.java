package com.ruoyi.education.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 作业提交对象 edu_homework_submit
 *
 * @author ruoyi
 */
public class EduHomeworkSubmit extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long submitId;
    private Long homeworkId;

    @Excel(name = "作业")
    private String homeworkTitle;

    private Long courseId;

    @Excel(name = "课程")
    private String courseName;

    private Long studentId;

    @Excel(name = "学生")
    private String studentName;

    @Excel(name = "用户ID")
    private Long userId;

    @Excel(name = "提交内容")
    private String answerContent;

    private String attachmentUrl;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "提交时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    @Excel(name = "得分")
    private BigDecimal score;

    @Excel(name = "批改人")
    private String gradeBy;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "批改时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date gradeTime;

    private String gradeRemark;

    @Excel(name = "状态", readConverterExp = "0=已提交,1=已批改,2=退回")
    private String status;

    public Long getSubmitId() { return submitId; }
    public void setSubmitId(Long submitId) { this.submitId = submitId; }
    public Long getHomeworkId() { return homeworkId; }
    public void setHomeworkId(Long homeworkId) { this.homeworkId = homeworkId; }
    public String getHomeworkTitle() { return homeworkTitle; }
    public void setHomeworkTitle(String homeworkTitle) { this.homeworkTitle = homeworkTitle; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getAnswerContent() { return answerContent; }
    public void setAnswerContent(String answerContent) { this.answerContent = answerContent; }
    public String getAttachmentUrl() { return attachmentUrl; }
    public void setAttachmentUrl(String attachmentUrl) { this.attachmentUrl = attachmentUrl; }
    public Date getSubmitTime() { return submitTime; }
    public void setSubmitTime(Date submitTime) { this.submitTime = submitTime; }
    public BigDecimal getScore() { return score; }
    public void setScore(BigDecimal score) { this.score = score; }
    public String getGradeBy() { return gradeBy; }
    public void setGradeBy(String gradeBy) { this.gradeBy = gradeBy; }
    public Date getGradeTime() { return gradeTime; }
    public void setGradeTime(Date gradeTime) { this.gradeTime = gradeTime; }
    public String getGradeRemark() { return gradeRemark; }
    public void setGradeRemark(String gradeRemark) { this.gradeRemark = gradeRemark; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
