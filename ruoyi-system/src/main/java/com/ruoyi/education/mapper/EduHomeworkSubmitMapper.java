package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduHomeworkSubmit;

public interface EduHomeworkSubmitMapper
{
    public EduHomeworkSubmit selectEduHomeworkSubmitBySubmitId(Long submitId);
    public List<Long> selectHomeworkIdsBySubmitIds(Long[] submitIds);
    public List<EduHomeworkSubmit> selectEduHomeworkSubmitList(EduHomeworkSubmit eduHomeworkSubmit);
    public int insertEduHomeworkSubmit(EduHomeworkSubmit eduHomeworkSubmit);
    public int updateEduHomeworkSubmit(EduHomeworkSubmit eduHomeworkSubmit);
    public int deleteEduHomeworkSubmitBySubmitId(Long submitId);
    public int deleteEduHomeworkSubmitBySubmitIds(Long[] submitIds);
}
