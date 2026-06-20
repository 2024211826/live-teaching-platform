package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduExamQuestion;

public interface EduExamQuestionMapper
{
    public EduExamQuestion selectEduExamQuestionByQuestionId(Long questionId);
    public List<Long> selectExamIdsByQuestionIds(Long[] questionIds);
    public List<EduExamQuestion> selectEduExamQuestionList(EduExamQuestion eduExamQuestion);
    public int insertEduExamQuestion(EduExamQuestion eduExamQuestion);
    public int updateEduExamQuestion(EduExamQuestion eduExamQuestion);
    public int deleteEduExamQuestionByQuestionId(Long questionId);
    public int deleteEduExamQuestionByQuestionIds(Long[] questionIds);
}
