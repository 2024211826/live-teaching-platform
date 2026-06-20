package com.ruoyi.education.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 考试答题记录对象 edu_exam_submit
 *
 * @author ruoyi
 */
public class EduExamSubmit extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long submitId;
    private Long examId;

    @Excel(name = "考试")
    private String examName;

    private Long courseId;

    @Excel(name = "课程")
    private String courseName;

    private Long studentId;

    @Excel(name = "学生")
    private String studentName;

    @Excel(name = "用户ID")
    private Long userId;

    @Excel(name = "答题内容")
    private String answerContent;

    @Excel(name = "客观题分")
    private BigDecimal objectiveScore;

    @Excel(name = "主观题分")
    private BigDecimal subjectiveScore;

    @Excel(name = "总分")
    private BigDecimal totalScore;

    @Excel(name = "是否通过", readConverterExp = "0=否,1=是")
    private String isPassed;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "提交时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    @Excel(name = "答题时长")
    private Integer duration;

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
    public Long getExamId() { return examId; }
    public void setExamId(Long examId) { this.examId = examId; }
    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }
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
    public BigDecimal getObjectiveScore() { return objectiveScore; }
    public void setObjectiveScore(BigDecimal objectiveScore) { this.objectiveScore = objectiveScore; }
    public BigDecimal getSubjectiveScore() { return subjectiveScore; }
    public void setSubjectiveScore(BigDecimal subjectiveScore) { this.subjectiveScore = subjectiveScore; }
    public BigDecimal getTotalScore() { return totalScore; }
    public void setTotalScore(BigDecimal totalScore) { this.totalScore = totalScore; }
    public String getIsPassed() { return isPassed; }
    public void setIsPassed(String isPassed) { this.isPassed = isPassed; }
    public Date getSubmitTime() { return submitTime; }
    public void setSubmitTime(Date submitTime) { this.submitTime = submitTime; }
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    public String getGradeBy() { return gradeBy; }
    public void setGradeBy(String gradeBy) { this.gradeBy = gradeBy; }
    public Date getGradeTime() { return gradeTime; }
    public void setGradeTime(Date gradeTime) { this.gradeTime = gradeTime; }
    public String getGradeRemark() { return gradeRemark; }
    public void setGradeRemark(String gradeRemark) { this.gradeRemark = gradeRemark; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
