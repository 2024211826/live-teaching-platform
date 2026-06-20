package com.ruoyi.education.domain.vo.portal;

import java.util.List;
import com.ruoyi.education.domain.EduExam;
import com.ruoyi.education.domain.EduExamQuestion;
import com.ruoyi.education.domain.EduExamSubmit;

/**
 * 学生端考试详情
 *
 * @author ruoyi
 */
public class PortalExamDetailVO
{
    /** 考试信息 */
    private EduExam exam;

    /** 试题列表 */
    private List<EduExamQuestion> questions;

    /** 当前学生提交记录 */
    private EduExamSubmit submit;

    public EduExam getExam()
    {
        return exam;
    }

    public void setExam(EduExam exam)
    {
        this.exam = exam;
    }

    public List<EduExamQuestion> getQuestions()
    {
        return questions;
    }

    public void setQuestions(List<EduExamQuestion> questions)
    {
        this.questions = questions;
    }

    public EduExamSubmit getSubmit()
    {
        return submit;
    }

    public void setSubmit(EduExamSubmit submit)
    {
        this.submit = submit;
    }
}
