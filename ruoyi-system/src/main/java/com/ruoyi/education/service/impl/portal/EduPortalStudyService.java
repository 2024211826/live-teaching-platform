package com.ruoyi.education.service.impl.portal;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLesson;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.domain.vo.study.StudentStudyReportVO;
import com.ruoyi.education.mapper.EduLessonMapper;
import com.ruoyi.education.mapper.EduStudyRecordMapper;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
import com.ruoyi.education.service.course.IEduStudyRecordService;
import com.ruoyi.education.service.course.IEduVideoWatchRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学生端学习进度服务
 *
 * @author ruoyi
 */
@Service
public class EduPortalStudyService
{
    @Autowired
    private EduLessonMapper eduLessonMapper;

    @Autowired
    private EduStudyRecordMapper eduStudyRecordMapper;

    @Autowired
    private IEduCourseEnrollService eduCourseEnrollService;

    @Autowired
    private IEduStudyRecordService eduStudyRecordService;

    @Autowired
    private IEduVideoWatchRecordService eduVideoWatchRecordService;

    @Transactional
    public int saveStudyProgress(EduStudyRecord eduStudyRecord, Long userId)
    {
        if (eduStudyRecord.getStudentId() == null || eduStudyRecord.getCourseId() == null)
        {
            throw new ServiceException("学生和课程不能为空");
        }
        CourseAccessResult access = eduCourseEnrollService.checkCourseAccess(eduStudyRecord.getStudentId(),
                eduStudyRecord.getCourseId());
        if (!access.isHasAccess())
        {
            throw new ServiceException(access.getReason());
        }
        EduLesson lesson = validateLessonAccess(eduStudyRecord);
        int rows = eduStudyRecordService.saveOrUpdateEduStudyRecord(eduStudyRecord);
        recordVideoWatchProgress(eduStudyRecord, userId, lesson);
        return rows;
    }

    public StudentStudyReportVO selectStudentStudyReport(Long studentId)
    {
        StudentStudyReportVO result = new StudentStudyReportVO();
        result.setSummary(eduStudyRecordMapper.selectStudentStudySummary(studentId));
        EduStudyRecord query = new EduStudyRecord();
        query.setStudentId(studentId);
        result.setRecords(eduStudyRecordMapper.selectEduStudyRecordList(query));
        return result;
    }

    private EduLesson validateLessonAccess(EduStudyRecord eduStudyRecord)
    {
        if (eduStudyRecord.getLessonId() == null)
        {
            return null;
        }
        EduLesson lesson = eduLessonMapper.selectEduLessonByLessonId(eduStudyRecord.getLessonId());
        if (lesson == null)
        {
            throw new ServiceException("课时不存在");
        }
        if (!eduStudyRecord.getCourseId().equals(lesson.getCourseId()))
        {
            throw new ServiceException("课时不属于当前课程");
        }
        if (!EduStatusConstants.LESSON_NORMAL.equals(lesson.getStatus()))
        {
            throw new ServiceException("课时已禁用");
        }
        return lesson;
    }

    private void recordVideoWatchProgress(EduStudyRecord eduStudyRecord, Long userId, EduLesson lesson)
    {
        if (lesson == null || lesson.getVideoId() == null)
        {
            return;
        }
        EduVideoWatchRecord record = new EduVideoWatchRecord();
        record.setVideoId(lesson.getVideoId());
        record.setCourseId(eduStudyRecord.getCourseId());
        record.setLessonId(eduStudyRecord.getLessonId());
        record.setStudentId(eduStudyRecord.getStudentId());
        record.setUserId(userId);
        record.setWatchDuration(eduStudyRecord.getStudyDuration());
        record.setProgress(eduStudyRecord.getProgress());
        record.setLastPosition(eduStudyRecord.getLastPosition());
        record.setIsCompleted(eduStudyRecord.getIsCompleted());
        eduVideoWatchRecordService.saveOrUpdateEduVideoWatchRecord(record);
    }
}

