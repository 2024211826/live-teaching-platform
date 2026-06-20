package com.ruoyi.education.service.impl.course;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.domain.vo.study.CourseStudySummaryVO;
import com.ruoyi.education.domain.vo.study.StudentStudySummaryVO;
import com.ruoyi.education.mapper.EduStudyRecordMapper;
import com.ruoyi.education.service.course.IEduStudyRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学习记录Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduStudyRecordServiceImpl implements IEduStudyRecordService
{
    @Autowired
    private EduStudyRecordMapper eduStudyRecordMapper;

    @Override
    public EduStudyRecord selectEduStudyRecordByRecordId(Long recordId)
    {
        return eduStudyRecordMapper.selectEduStudyRecordByRecordId(recordId);
    }

    @Override
    public List<EduStudyRecord> selectEduStudyRecordList(EduStudyRecord eduStudyRecord)
    {
        return eduStudyRecordMapper.selectEduStudyRecordList(eduStudyRecord);
    }

    @Override
    public StudentStudySummaryVO selectStudentStudySummary(Long studentId)
    {
        return eduStudyRecordMapper.selectStudentStudySummary(studentId);
    }

    @Override
    public CourseStudySummaryVO selectCourseStudySummary(Long courseId)
    {
        return eduStudyRecordMapper.selectCourseStudySummary(courseId);
    }

    @Override
    public int saveOrUpdateEduStudyRecord(EduStudyRecord eduStudyRecord)
    {
        EduStudyRecord oldRecord = null;
        if (eduStudyRecord.getRecordId() != null)
        {
            oldRecord = eduStudyRecordMapper.selectEduStudyRecordByRecordId(eduStudyRecord.getRecordId());
        }
        else if (eduStudyRecord.getLessonId() != null)
        {
            oldRecord = eduStudyRecordMapper.selectEduStudyRecordByStudentLesson(eduStudyRecord.getStudentId(), eduStudyRecord.getLessonId());
        }
        else
        {
            oldRecord = eduStudyRecordMapper.selectEduStudyRecordByStudentCourseWithoutLesson(eduStudyRecord.getStudentId(), eduStudyRecord.getCourseId());
        }
        if (oldRecord != null)
        {
            eduStudyRecord.setRecordId(oldRecord.getRecordId());
            if (eduStudyRecord.getStudyCount() == null)
            {
                eduStudyRecord.setStudyCount((oldRecord.getStudyCount() == null ? 0 : oldRecord.getStudyCount()) + 1);
            }
            return updateEduStudyRecord(eduStudyRecord);
        }
        return insertEduStudyRecord(eduStudyRecord);
    }

    @Override
    @Transactional
    public int insertEduStudyRecord(EduStudyRecord eduStudyRecord)
    {
        eduStudyRecord.setCreateTime(DateUtils.getNowDate());
        fillDefaults(eduStudyRecord);
        int rows = eduStudyRecordMapper.insertEduStudyRecord(eduStudyRecord);
        if (rows > 0)
        {
            refreshStudentStudySummary(eduStudyRecord.getStudentId());
        }
        return rows;
    }

    @Override
    @Transactional
    public int updateEduStudyRecord(EduStudyRecord eduStudyRecord)
    {
        Set<Long> studentIds = new HashSet<>();
        EduStudyRecord oldRecord = eduStudyRecordMapper.selectEduStudyRecordByRecordId(eduStudyRecord.getRecordId());
        addId(studentIds, oldRecord == null ? null : oldRecord.getStudentId());
        addId(studentIds, eduStudyRecord.getStudentId());
        eduStudyRecord.setUpdateTime(DateUtils.getNowDate());
        fillDefaults(eduStudyRecord);
        int rows = eduStudyRecordMapper.updateEduStudyRecord(eduStudyRecord);
        if (rows > 0)
        {
            refreshStudentStudySummary(studentIds);
        }
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduStudyRecordByRecordIds(Long[] recordIds)
    {
        Set<Long> studentIds = new HashSet<>(eduStudyRecordMapper.selectStudentIdsByRecordIds(recordIds));
        int rows = eduStudyRecordMapper.deleteEduStudyRecordByRecordIds(recordIds);
        if (rows > 0)
        {
            refreshStudentStudySummary(studentIds);
        }
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduStudyRecordByRecordId(Long recordId)
    {
        EduStudyRecord oldRecord = eduStudyRecordMapper.selectEduStudyRecordByRecordId(recordId);
        int rows = eduStudyRecordMapper.deleteEduStudyRecordByRecordId(recordId);
        if (rows > 0 && oldRecord != null)
        {
            refreshStudentStudySummary(oldRecord.getStudentId());
        }
        return rows;
    }

    private void refreshStudentStudySummary(Long studentId)
    {
        if (studentId != null)
        {
            eduStudyRecordMapper.updateStudentStudySummary(studentId);
        }
    }

    private void refreshStudentStudySummary(Set<Long> studentIds)
    {
        if (studentIds == null)
        {
            return;
        }
        studentIds.remove(null);
        for (Long studentId : studentIds)
        {
            refreshStudentStudySummary(studentId);
        }
    }

    private void addId(Set<Long> ids, Long id)
    {
        if (id != null)
        {
            ids.add(id);
        }
    }

    private void fillDefaults(EduStudyRecord eduStudyRecord)
    {
        if (eduStudyRecord.getStudyDuration() == null)
        {
            eduStudyRecord.setStudyDuration(0);
        }
        if (eduStudyRecord.getProgress() == null)
        {
            eduStudyRecord.setProgress(BigDecimal.ZERO);
        }
        if (eduStudyRecord.getLastPosition() == null)
        {
            eduStudyRecord.setLastPosition(0);
        }
        if (eduStudyRecord.getStudyCount() == null)
        {
            eduStudyRecord.setStudyCount(1);
        }
        if (eduStudyRecord.getLastStudyTime() == null)
        {
            eduStudyRecord.setLastStudyTime(DateUtils.getNowDate());
        }
        if (eduStudyRecord.getIsCompleted() == null)
        {
            eduStudyRecord.setIsCompleted(eduStudyRecord.getProgress().compareTo(new BigDecimal("100")) >= 0
                    ? EduStatusConstants.YES : EduStatusConstants.NO);
        }
    }
}


