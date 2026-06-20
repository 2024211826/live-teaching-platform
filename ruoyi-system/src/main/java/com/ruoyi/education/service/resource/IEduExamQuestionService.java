package com.ruoyi.education.service.resource;

import java.util.List;
import com.ruoyi.education.domain.EduExamQuestion;

public interface IEduExamQuestionService
{
    public EduExamQuestion selectEduExamQuestionByQuestionId(Long questionId);
    public List<EduExamQuestion> selectEduExamQuestionList(EduExamQuestion eduExamQuestion);
    public int insertEduExamQuestion(EduExamQuestion eduExamQuestion);
    public int updateEduExamQuestion(EduExamQuestion eduExamQuestion);
    public int deleteEduExamQuestionByQuestionIds(Long[] questionIds);
    public int deleteEduExamQuestionByQuestionId(Long questionId);
}

