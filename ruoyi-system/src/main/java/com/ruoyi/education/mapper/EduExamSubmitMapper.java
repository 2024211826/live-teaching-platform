package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduExamSubmit;

public interface EduExamSubmitMapper
{
    public EduExamSubmit selectEduExamSubmitBySubmitId(Long submitId);
    public List<Long> selectExamIdsBySubmitIds(Long[] submitIds);
    public List<EduExamSubmit> selectEduExamSubmitList(EduExamSubmit eduExamSubmit);
    public int insertEduExamSubmit(EduExamSubmit eduExamSubmit);
    public int updateEduExamSubmit(EduExamSubmit eduExamSubmit);
    public int deleteEduExamSubmitBySubmitId(Long submitId);
    public int deleteEduExamSubmitBySubmitIds(Long[] submitIds);
}
