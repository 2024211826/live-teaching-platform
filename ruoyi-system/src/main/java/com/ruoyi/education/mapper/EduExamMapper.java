package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduExam;

public interface EduExamMapper
{
    public EduExam selectEduExamByExamId(Long examId);
    public List<EduExam> selectEduExamList(EduExam eduExam);
    public int insertEduExam(EduExam eduExam);
    public int updateEduExam(EduExam eduExam);
    public int refreshEduExamQuestionCount(Long examId);
    public int refreshEduExamSubmitCount(Long examId);
    public int deleteEduExamByExamId(Long examId);
    public int deleteEduExamByExamIds(Long[] examIds);
}
