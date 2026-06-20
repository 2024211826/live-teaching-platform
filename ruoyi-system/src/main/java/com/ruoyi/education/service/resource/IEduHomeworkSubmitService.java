package com.ruoyi.education.service.resource;

import java.util.List;
import com.ruoyi.education.domain.EduHomeworkSubmit;

public interface IEduHomeworkSubmitService
{
    public EduHomeworkSubmit selectEduHomeworkSubmitBySubmitId(Long submitId);
    public List<EduHomeworkSubmit> selectEduHomeworkSubmitList(EduHomeworkSubmit eduHomeworkSubmit);
    public int insertEduHomeworkSubmit(EduHomeworkSubmit eduHomeworkSubmit);
    public int updateEduHomeworkSubmit(EduHomeworkSubmit eduHomeworkSubmit);
    public int deleteEduHomeworkSubmitBySubmitIds(Long[] submitIds);
    public int deleteEduHomeworkSubmitBySubmitId(Long submitId);
}

