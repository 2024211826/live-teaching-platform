package com.ruoyi.education.service.impl.resource;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduHomeworkSubmit;
import com.ruoyi.education.mapper.EduHomeworkMapper;
import com.ruoyi.education.mapper.EduHomeworkSubmitMapper;
import com.ruoyi.education.service.resource.IEduHomeworkSubmitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EduHomeworkSubmitServiceImpl implements IEduHomeworkSubmitService
{
    @Autowired
    private EduHomeworkSubmitMapper eduHomeworkSubmitMapper;

    @Autowired
    private EduHomeworkMapper eduHomeworkMapper;

    @Override
    public EduHomeworkSubmit selectEduHomeworkSubmitBySubmitId(Long submitId)
    {
        return eduHomeworkSubmitMapper.selectEduHomeworkSubmitBySubmitId(submitId);
    }

    @Override
    public List<EduHomeworkSubmit> selectEduHomeworkSubmitList(EduHomeworkSubmit eduHomeworkSubmit)
    {
        return eduHomeworkSubmitMapper.selectEduHomeworkSubmitList(eduHomeworkSubmit);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertEduHomeworkSubmit(EduHomeworkSubmit eduHomeworkSubmit)
    {
        if (StringUtils.isBlank(eduHomeworkSubmit.getStatus()))
        {
            eduHomeworkSubmit.setStatus(EduStatusConstants.HOMEWORK_SUBMITTED);
        }
        if (eduHomeworkSubmit.getSubmitTime() == null)
        {
            eduHomeworkSubmit.setSubmitTime(DateUtils.getNowDate());
        }
        eduHomeworkSubmit.setCreateTime(DateUtils.getNowDate());
        int rows = eduHomeworkSubmitMapper.insertEduHomeworkSubmit(eduHomeworkSubmit);
        if (rows > 0)
        {
            refreshSubmitCount(eduHomeworkSubmit.getHomeworkId());
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateEduHomeworkSubmit(EduHomeworkSubmit eduHomeworkSubmit)
    {
        Set<Long> homeworkIds = new HashSet<>();
        EduHomeworkSubmit old = eduHomeworkSubmitMapper.selectEduHomeworkSubmitBySubmitId(eduHomeworkSubmit.getSubmitId());
        addId(homeworkIds, old == null ? null : old.getHomeworkId());
        addId(homeworkIds, eduHomeworkSubmit.getHomeworkId());
        if (EduStatusConstants.HOMEWORK_GRADED.equals(eduHomeworkSubmit.getStatus())
                && eduHomeworkSubmit.getGradeTime() == null)
        {
            eduHomeworkSubmit.setGradeTime(DateUtils.getNowDate());
        }
        eduHomeworkSubmit.setUpdateTime(DateUtils.getNowDate());
        int rows = eduHomeworkSubmitMapper.updateEduHomeworkSubmit(eduHomeworkSubmit);
        if (rows > 0)
        {
            refreshSubmitCount(homeworkIds);
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteEduHomeworkSubmitBySubmitIds(Long[] submitIds)
    {
        Set<Long> homeworkIds = new HashSet<>(eduHomeworkSubmitMapper.selectHomeworkIdsBySubmitIds(submitIds));
        int rows = eduHomeworkSubmitMapper.deleteEduHomeworkSubmitBySubmitIds(submitIds);
        if (rows > 0)
        {
            refreshSubmitCount(homeworkIds);
        }
        return rows;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteEduHomeworkSubmitBySubmitId(Long submitId)
    {
        EduHomeworkSubmit old = eduHomeworkSubmitMapper.selectEduHomeworkSubmitBySubmitId(submitId);
        int rows = eduHomeworkSubmitMapper.deleteEduHomeworkSubmitBySubmitId(submitId);
        if (rows > 0 && old != null)
        {
            refreshSubmitCount(old.getHomeworkId());
        }
        return rows;
    }

    private void refreshSubmitCount(Long homeworkId)
    {
        if (homeworkId != null)
        {
            eduHomeworkMapper.refreshEduHomeworkSubmitCount(homeworkId);
        }
    }

    private void refreshSubmitCount(Set<Long> homeworkIds)
    {
        if (homeworkIds == null)
        {
            return;
        }
        homeworkIds.remove(null);
        for (Long homeworkId : homeworkIds)
        {
            refreshSubmitCount(homeworkId);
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


