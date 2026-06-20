package com.ruoyi.education.service.resource;

import java.util.List;
import com.ruoyi.education.domain.EduExamSubmit;

public interface IEduExamSubmitService
{
    public EduExamSubmit selectEduExamSubmitBySubmitId(Long submitId);
    public List<EduExamSubmit> selectEduExamSubmitList(EduExamSubmit eduExamSubmit);
    public int insertEduExamSubmit(EduExamSubmit eduExamSubmit);
    public int updateEduExamSubmit(EduExamSubmit eduExamSubmit);
    public int deleteEduExamSubmitBySubmitIds(Long[] submitIds);
    public int deleteEduExamSubmitBySubmitId(Long submitId);
}

