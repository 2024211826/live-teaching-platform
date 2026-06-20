package com.ruoyi.education.service.impl.portal;

import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLesson;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.mapper.EduLessonMapper;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
import com.ruoyi.education.service.course.IEduVideoService;
import com.ruoyi.education.service.course.IEduVideoWatchRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学生端视频点播服务
 *
 * @author ruoyi
 */
@Service
public class EduPortalVideoService
{
    @Autowired
    private IEduVideoService eduVideoService;

    @Autowired
    private IEduVideoWatchRecordService eduVideoWatchRecordService;

    @Autowired
    private IEduCourseEnrollService eduCourseEnrollService;

    @Autowired
    private EduLessonMapper eduLessonMapper;

    @Transactional
    public EduVideo selectVideoPlayInfo(Long videoId, Long studentId)
    {
        EduVideo video = requireApprovedVideo(videoId);
        resolveAccessibleLesson(videoId, null, null, studentId);
        eduVideoService.increaseEduVideoPlayCount(videoId);
        return video;
    }

    @Transactional
    public int saveVideoProgress(Long videoId, EduVideoWatchRecord eduVideoWatchRecord, Long studentId, Long userId,
            String ipAddress)
    {
        requireApprovedVideo(videoId);
        if (eduVideoWatchRecord == null)
        {
            eduVideoWatchRecord = new EduVideoWatchRecord();
        }

        EduLesson lesson = resolveAccessibleLesson(videoId, eduVideoWatchRecord.getCourseId(),
                eduVideoWatchRecord.getLessonId(), studentId);
        eduVideoWatchRecord.setVideoId(videoId);
        eduVideoWatchRecord.setCourseId(lesson.getCourseId());
        eduVideoWatchRecord.setLessonId(lesson.getLessonId());
        eduVideoWatchRecord.setStudentId(studentId);
        eduVideoWatchRecord.setUserId(userId);
        eduVideoWatchRecord.setIpAddress(ipAddress);
        if (StringUtils.isBlank(eduVideoWatchRecord.getDeviceType()))
        {
            eduVideoWatchRecord.setDeviceType("pc");
        }
        return eduVideoWatchRecordService.saveOrUpdateEduVideoWatchRecord(eduVideoWatchRecord);
    }

    private EduVideo requireApprovedVideo(Long videoId)
    {
        EduVideo video = eduVideoService.selectEduVideoByVideoId(videoId);
        if (video == null || !EduStatusConstants.VIDEO_APPROVED.equals(video.getStatus()))
        {
            throw new ServiceException("视频不存在或未审核通过");
        }
        return video;
    }

    private EduLesson resolveAccessibleLesson(Long videoId, Long courseId, Long lessonId, Long studentId)
    {
        if (lessonId != null)
        {
            EduLesson lesson = eduLessonMapper.selectEduLessonByLessonId(lessonId);
            validateLessonVideoRelation(videoId, courseId, lesson);
            validateCourseAccess(studentId, lesson.getCourseId());
            return lesson;
        }

        EduLesson query = new EduLesson();
        query.setVideoId(videoId);
        query.setCourseId(courseId);
        query.setStatus(EduStatusConstants.LESSON_NORMAL);
        List<EduLesson> lessons = eduLessonMapper.selectEduLessonList(query);
        if (lessons == null || lessons.isEmpty())
        {
            throw new ServiceException("视频未关联可用课时");
        }

        String deniedReason = null;
        for (EduLesson lesson : lessons)
        {
            if (!videoId.equals(lesson.getVideoId()))
            {
                continue;
            }
            CourseAccessResult access = eduCourseEnrollService.checkCourseAccess(studentId, lesson.getCourseId());
            if (access.isHasAccess())
            {
                return lesson;
            }
            deniedReason = access.getReason();
        }
        throw new ServiceException(StringUtils.defaultIfBlank(deniedReason, "无权访问该视频"));
    }

    private void validateLessonVideoRelation(Long videoId, Long courseId, EduLesson lesson)
    {
        if (lesson == null || !EduStatusConstants.LESSON_NORMAL.equals(lesson.getStatus()))
        {
            throw new ServiceException("视频关联课时不存在或不可用");
        }
        if (!videoId.equals(lesson.getVideoId()))
        {
            throw new ServiceException("视频与课时不匹配");
        }
        if (courseId != null && !courseId.equals(lesson.getCourseId()))
        {
            throw new ServiceException("视频与课程不匹配");
        }
    }

    private void validateCourseAccess(Long studentId, Long courseId)
    {
        CourseAccessResult access = eduCourseEnrollService.checkCourseAccess(studentId, courseId);
        if (!access.isHasAccess())
        {
            throw new ServiceException(access.getReason());
        }
    }
}

