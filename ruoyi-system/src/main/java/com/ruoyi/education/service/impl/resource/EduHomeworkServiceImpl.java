package com.ruoyi.education.service.impl.resource;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduHomework;
import com.ruoyi.education.mapper.EduHomeworkMapper;
import com.ruoyi.education.service.resource.IEduHomeworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EduHomeworkServiceImpl implements IEduHomeworkService
{
    @Autowired
    private EduHomeworkMapper eduHomeworkMapper;

    @Override
    public EduHomework selectEduHomeworkByHomeworkId(Long homeworkId)
    {
        return eduHomeworkMapper.selectEduHomeworkByHomeworkId(homeworkId);
    }

    @Override
    public List<EduHomework> selectEduHomeworkList(EduHomework eduHomework)
    {
        return eduHomeworkMapper.selectEduHomeworkList(eduHomework);
    }

    @Override
    public int insertEduHomework(EduHomework eduHomework)
    {
        if (StringUtils.isBlank(eduHomework.getStatus()))
        {
            eduHomework.setStatus(EduStatusConstants.HOMEWORK_DRAFT);
        }
        if (eduHomework.getTotalScore() == null)
        {
            eduHomework.setTotalScore(new BigDecimal("100.00"));
        }
        if (eduHomework.getSubmitCount() == null)
        {
            eduHomework.setSubmitCount(0);
        }
        eduHomework.setCreateTime(DateUtils.getNowDate());
        return eduHomeworkMapper.insertEduHomework(eduHomework);
    }

    @Override
    public int updateEduHomework(EduHomework eduHomework)
    {
        eduHomework.setUpdateTime(DateUtils.getNowDate());
        return eduHomeworkMapper.updateEduHomework(eduHomework);
    }

    @Override
    public int refreshEduHomeworkSubmitCount(Long homeworkId)
    {
        return eduHomeworkMapper.refreshEduHomeworkSubmitCount(homeworkId);
    }

    @Override
    public int deleteEduHomeworkByHomeworkIds(Long[] homeworkIds)
    {
        return eduHomeworkMapper.deleteEduHomeworkByHomeworkIds(homeworkIds);
    }

    @Override
    public int deleteEduHomeworkByHomeworkId(Long homeworkId)
    {
        return eduHomeworkMapper.deleteEduHomeworkByHomeworkId(homeworkId);
    }
}


