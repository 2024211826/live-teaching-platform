package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduHomework;

public interface EduHomeworkMapper
{
    public EduHomework selectEduHomeworkByHomeworkId(Long homeworkId);
    public List<EduHomework> selectEduHomeworkList(EduHomework eduHomework);
    public int insertEduHomework(EduHomework eduHomework);
    public int updateEduHomework(EduHomework eduHomework);
    public int refreshEduHomeworkSubmitCount(Long homeworkId);
    public int deleteEduHomeworkByHomeworkId(Long homeworkId);
    public int deleteEduHomeworkByHomeworkIds(Long[] homeworkIds);
}
