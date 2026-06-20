package com.ruoyi.education.service.impl.resource;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduExam;
import com.ruoyi.education.mapper.EduExamMapper;
import com.ruoyi.education.service.resource.IEduExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EduExamServiceImpl implements IEduExamService
{
    @Autowired
    private EduExamMapper eduExamMapper;

    @Override
    public EduExam selectEduExamByExamId(Long examId)
    {
        return eduExamMapper.selectEduExamByExamId(examId);
    }

    @Override
    public List<EduExam> selectEduExamList(EduExam eduExam)
    {
        return eduExamMapper.selectEduExamList(eduExam);
    }

    @Override
    public int insertEduExam(EduExam eduExam)
    {
        if (StringUtils.isBlank(eduExam.getStatus()))
        {
            eduExam.setStatus(EduStatusConstants.EXAM_DRAFT);
        }
        if (StringUtils.isBlank(eduExam.getExamType()))
        {
            eduExam.setExamType("practice");
        }
        if (eduExam.getTotalScore() == null)
        {
            eduExam.setTotalScore(new BigDecimal("100.00"));
        }
        if (eduExam.getPassScore() == null)
        {
            eduExam.setPassScore(new BigDecimal("60.00"));
        }
        if (eduExam.getQuestionCount() == null)
        {
            eduExam.setQuestionCount(0);
        }
        if (eduExam.getSubmitCount() == null)
        {
            eduExam.setSubmitCount(0);
        }
        eduExam.setCreateTime(DateUtils.getNowDate());
        return eduExamMapper.insertEduExam(eduExam);
    }

    @Override
    public int updateEduExam(EduExam eduExam)
    {
        eduExam.setUpdateTime(DateUtils.getNowDate());
        return eduExamMapper.updateEduExam(eduExam);
    }

    @Override
    public int refreshEduExamQuestionCount(Long examId)
    {
        return eduExamMapper.refreshEduExamQuestionCount(examId);
    }

    @Override
    public int refreshEduExamSubmitCount(Long examId)
    {
        return eduExamMapper.refreshEduExamSubmitCount(examId);
    }

    @Override
    public int deleteEduExamByExamIds(Long[] examIds)
    {
        return eduExamMapper.deleteEduExamByExamIds(examIds);
    }

    @Override
    public int deleteEduExamByExamId(Long examId)
    {
        return eduExamMapper.deleteEduExamByExamId(examId);
    }
}


