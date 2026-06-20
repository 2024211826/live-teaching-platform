package com.ruoyi.education.service.impl.resource;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduExamSubmit;
import com.ruoyi.education.mapper.EduExamMapper;
import com.ruoyi.education.mapper.EduExamSubmitMapper;
import com.ruoyi.education.service.resource.IEduExamSubmitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EduExamSubmitServiceImpl implements IEduExamSubmitService
{
    @Autowired
    private EduExamSubmitMapper eduExamSubmitMapper;

    @Autowired
    private EduExamMapper eduExamMapper;

    @Override
    public EduExamSubmit selectEduExamSubmitBySubmitId(Long submitId)
    {
        return eduExamSubmitMapper.selectEduExamSubmitBySubmitId(submitId);
    }

    @Override
    public List<EduExamSubmit> selectEduExamSubmitList(EduExamSubmit eduExamSubmit)
    {
        return eduExamSubmitMapper.selectEduExamSubmitList(eduExamSubmit);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertEduExamSubmit(EduExamSubmit eduExamSubmit)
    {
        if (StringUtils.isBlank(eduExamSubmit.getStatus()))
        {
            eduExamSubmit.setStatus(EduStatusConstants.EXAM_SUBMITTED);
        }
        if (StringUtils.isBlank(eduExamSubmit.getIsPassed()))
        {
            eduExamSubmit.setIsPassed(EduStatusConstants.NO);
        }
        if (eduExamSubmit.getSubmitTime() == null)
        {
            eduExamSubmit.setSubmitTime(DateUtils.getNowDate());
        }
        if (eduExamSubmit.getTotalScore() == null)
        {
            BigDecimal objective = eduExamSubmit.getObjectiveScore() == null ? BigDecimal.ZERO : eduExamSubmit.getObjectiveScore();
            BigDecimal subjective = eduExamSubmit.getSubjectiveScore() == null ? BigDecimal.ZERO : eduExamSubmit.getSubjectiveScore();
            eduExamSubmit.setTotalScore(objective.add(subjective));
        }
        eduExamSubmit.setCreateTime(DateUtils.getNowDate());
        int rows = eduExamSubmitMapper.insertEduExamSubmit(eduExamSubmit);
        if (rows > 0)
        {
            refreshSubmitCount(eduExamSubmit.getExamId());
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateEduExamSubmit(EduExamSubmit eduExamSubmit)
    {
        Set<Long> examIds = new HashSet<>();
        EduExamSubmit old = eduExamSubmitMapper.selectEduExamSubmitBySubmitId(eduExamSubmit.getSubmitId());
        addId(examIds, old == null ? null : old.getExamId());
        addId(examIds, eduExamSubmit.getExamId());
        if (EduStatusConstants.EXAM_GRADED.equals(eduExamSubmit.getStatus())
                && eduExamSubmit.getGradeTime() == null)
        {
            eduExamSubmit.setGradeTime(DateUtils.getNowDate());
        }
        eduExamSubmit.setUpdateTime(DateUtils.getNowDate());
        int rows = eduExamSubmitMapper.updateEduExamSubmit(eduExamSubmit);
        if (rows > 0)
        {
            refreshSubmitCount(examIds);
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteEduExamSubmitBySubmitIds(Long[] submitIds)
    {
        Set<Long> examIds = new HashSet<>(eduExamSubmitMapper.selectExamIdsBySubmitIds(submitIds));
        int rows = eduExamSubmitMapper.deleteEduExamSubmitBySubmitIds(submitIds);
        if (rows > 0)
        {
            refreshSubmitCount(examIds);
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteEduExamSubmitBySubmitId(Long submitId)
    {
        EduExamSubmit old = eduExamSubmitMapper.selectEduExamSubmitBySubmitId(submitId);
        int rows = eduExamSubmitMapper.deleteEduExamSubmitBySubmitId(submitId);
        if (rows > 0 && old != null)
        {
            refreshSubmitCount(old.getExamId());
        }
        return rows;
    }

    private void refreshSubmitCount(Long examId)
    {
        if (examId != null)
        {
            eduExamMapper.refreshEduExamSubmitCount(examId);
        }
    }

    private void refreshSubmitCount(Set<Long> examIds)
    {
        if (examIds == null)
        {
            return;
        }
        examIds.remove(null);
        for (Long examId : examIds)
        {
            refreshSubmitCount(examId);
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


