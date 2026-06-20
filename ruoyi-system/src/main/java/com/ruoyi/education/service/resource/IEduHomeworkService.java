package com.ruoyi.education.service.resource;

import java.util.List;
import com.ruoyi.education.domain.EduHomework;

public interface IEduHomeworkService
{
    public EduHomework selectEduHomeworkByHomeworkId(Long homeworkId);
    public List<EduHomework> selectEduHomeworkList(EduHomework eduHomework);
    public int insertEduHomework(EduHomework eduHomework);
    public int updateEduHomework(EduHomework eduHomework);
    public int refreshEduHomeworkSubmitCount(Long homeworkId);
    public int deleteEduHomeworkByHomeworkIds(Long[] homeworkIds);
    public int deleteEduHomeworkByHomeworkId(Long homeworkId);
}

