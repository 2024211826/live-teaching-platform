package com.ruoyi.education.service.impl.resource;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduExamQuestion;
import com.ruoyi.education.mapper.EduExamMapper;
import com.ruoyi.education.mapper.EduExamQuestionMapper;
import com.ruoyi.education.service.resource.IEduExamQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EduExamQuestionServiceImpl implements IEduExamQuestionService
{
    @Autowired
    private EduExamQuestionMapper eduExamQuestionMapper;

    @Autowired
    private EduExamMapper eduExamMapper;

    @Override
    public EduExamQuestion selectEduExamQuestionByQuestionId(Long questionId)
    {
        return eduExamQuestionMapper.selectEduExamQuestionByQuestionId(questionId);
    }

    @Override
    public List<EduExamQuestion> selectEduExamQuestionList(EduExamQuestion eduExamQuestion)
    {
        return eduExamQuestionMapper.selectEduExamQuestionList(eduExamQuestion);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertEduExamQuestion(EduExamQuestion eduExamQuestion)
    {
        if (StringUtils.isBlank(eduExamQuestion.getQuestionType()))
        {
            eduExamQuestion.setQuestionType("single");
        }
        if (StringUtils.isBlank(eduExamQuestion.getStatus()))
        {
            eduExamQuestion.setStatus(EduStatusConstants.EXAM_QUESTION_NORMAL);
        }
        if (eduExamQuestion.getScore() == null)
        {
            eduExamQuestion.setScore(new BigDecimal("5.00"));
        }
        if (eduExamQuestion.getSortOrder() == null)
        {
            eduExamQuestion.setSortOrder(1);
        }
        eduExamQuestion.setCreateTime(DateUtils.getNowDate());
        int rows = eduExamQuestionMapper.insertEduExamQuestion(eduExamQuestion);
        if (rows > 0)
        {
            refreshQuestionSummary(eduExamQuestion.getExamId());
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateEduExamQuestion(EduExamQuestion eduExamQuestion)
    {
        Set<Long> examIds = new HashSet<>();
        EduExamQuestion old = eduExamQuestionMapper.selectEduExamQuestionByQuestionId(eduExamQuestion.getQuestionId());
        addId(examIds, old == null ? null : old.getExamId());
        addId(examIds, eduExamQuestion.getExamId());
        eduExamQuestion.setUpdateTime(DateUtils.getNowDate());
        int rows = eduExamQuestionMapper.updateEduExamQuestion(eduExamQuestion);
        if (rows > 0)
        {
            refreshQuestionSummary(examIds);
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteEduExamQuestionByQuestionIds(Long[] questionIds)
    {
        Set<Long> examIds = new HashSet<>(eduExamQuestionMapper.selectExamIdsByQuestionIds(questionIds));
        int rows = eduExamQuestionMapper.deleteEduExamQuestionByQuestionIds(questionIds);
        if (rows > 0)
        {
            refreshQuestionSummary(examIds);
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteEduExamQuestionByQuestionId(Long questionId)
    {
        EduExamQuestion old = eduExamQuestionMapper.selectEduExamQuestionByQuestionId(questionId);
        int rows = eduExamQuestionMapper.deleteEduExamQuestionByQuestionId(questionId);
        if (rows > 0 && old != null)
        {
            refreshQuestionSummary(old.getExamId());
        }
        return rows;
    }

    private void refreshQuestionSummary(Long examId)
    {
        if (examId != null)
        {
            eduExamMapper.refreshEduExamQuestionCount(examId);
        }
    }

    private void refreshQuestionSummary(Set<Long> examIds)
    {
        if (examIds == null)
        {
            return;
        }
        examIds.remove(null);
        for (Long examId : examIds)
        {
            refreshQuestionSummary(examId);
        }
    }

    private void addId(Set<Long> ids, Long id)
    {
        if (id != null)
        {
            ids.add(id);
        }
    }
}


