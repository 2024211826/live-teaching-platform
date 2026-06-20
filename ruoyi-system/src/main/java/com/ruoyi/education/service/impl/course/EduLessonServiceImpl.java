package com.ruoyi.education.service.impl.course;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLesson;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.mapper.EduChapterMapper;
import com.ruoyi.education.mapper.EduLessonMapper;
import com.ruoyi.education.mapper.EduVideoMapper;
import com.ruoyi.education.service.course.IEduLessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 课程课时Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLessonServiceImpl implements IEduLessonService
{
    @Autowired
    private EduLessonMapper eduLessonMapper;

    @Autowired
    private EduChapterMapper eduChapterMapper;

    @Autowired
    private EduVideoMapper eduVideoMapper;

    @Override
    public EduLesson selectEduLessonByLessonId(Long lessonId)
    {
        return eduLessonMapper.selectEduLessonByLessonId(lessonId);
    }

    @Override
    public List<EduLesson> selectEduLessonList(EduLesson eduLesson)
    {
        return eduLessonMapper.selectEduLessonList(eduLesson);
    }

    @Override
    @Transactional
    public int insertEduLesson(EduLesson eduLesson)
    {
        eduLesson.setCreateTime(DateUtils.getNowDate());
        fillVideoInfo(eduLesson);
        if (eduLesson.getLessonNo() == null)
        {
            Integer maxNo = eduLessonMapper.selectMaxLessonNo(eduLesson.getChapterId());
            eduLesson.setLessonNo(maxNo == null ? 1 : maxNo + 1);
        }
        if (eduLesson.getLessonType() == null)
        {
            eduLesson.setLessonType("video");
        }
        if (eduLesson.getVideoDuration() == null)
        {
            eduLesson.setVideoDuration(0);
        }
        if (eduLesson.getIsFree() == null)
        {
            eduLesson.setIsFree(EduStatusConstants.NO);
        }
        if (eduLesson.getStatus() == null)
        {
            eduLesson.setStatus(EduStatusConstants.LESSON_NORMAL);
        }
        if (eduLesson.getViewCount() == null)
        {
            eduLesson.setViewCount(0);
        }
        int rows = eduLessonMapper.insertEduLesson(eduLesson);
        refreshSummary(eduLesson.getChapterId(), eduLesson.getCourseId());
        return rows;
    }

    @Override
    @Transactional
    public int updateEduLesson(EduLesson eduLesson)
    {
        EduLesson old = eduLessonMapper.selectEduLessonByLessonId(eduLesson.getLessonId());
        eduLesson.setUpdateTime(DateUtils.getNowDate());
        fillVideoInfo(eduLesson);
        int rows = eduLessonMapper.updateEduLesson(eduLesson);
        if (old != null)
        {
            refreshSummary(old.getChapterId(), old.getCourseId());
        }
        refreshSummary(eduLesson.getChapterId(), eduLesson.getCourseId());
        return rows;
    }

    @Override
    public int updateLessonNo(Long lessonId, Integer lessonNo)
    {
        return eduLessonMapper.updateLessonNo(lessonId, lessonNo);
    }

    @Override
    @Transactional
    public int deleteEduLessonByLessonIds(Long[] lessonIds)
    {
        Set<Long> chapterIds = new HashSet<Long>();
        Set<Long> courseIds = new HashSet<Long>();
        for (Long lessonId : lessonIds)
        {
            EduLesson lesson = eduLessonMapper.selectEduLessonByLessonId(lessonId);
            if (lesson != null)
            {
                if (lesson.getChapterId() != null)
                {
                    chapterIds.add(lesson.getChapterId());
                }
                if (lesson.getCourseId() != null)
                {
                    courseIds.add(lesson.getCourseId());
                }
            }
        }
        int rows = eduLessonMapper.deleteEduLessonByLessonIds(lessonIds);
        for (Long chapterId : chapterIds)
        {
            eduChapterMapper.updateLessonCountByChapterId(chapterId);
        }
        for (Long courseId : courseIds)
        {
            eduLessonMapper.updateCourseLessonSummary(courseId);
        }
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduLessonByLessonId(Long lessonId)
    {
        EduLesson lesson = eduLessonMapper.selectEduLessonByLessonId(lessonId);
        int rows = eduLessonMapper.deleteEduLessonByLessonId(lessonId);
        if (lesson != null)
        {
            refreshSummary(lesson.getChapterId(), lesson.getCourseId());
        }
        return rows;
    }

    private void refreshSummary(Long chapterId, Long courseId)
    {
        if (chapterId != null)
        {
            eduChapterMapper.updateLessonCountByChapterId(chapterId);
        }
        if (courseId != null)
        {
            eduLessonMapper.updateCourseLessonSummary(courseId);
        }
    }

    private void fillVideoInfo(EduLesson eduLesson)
    {
        if (eduLesson.getVideoId() == null)
        {
            return;
        }
        EduVideo video = eduVideoMapper.selectEduVideoByVideoId(eduLesson.getVideoId());
        if (video == null)
        {
            throw new ServiceException("关联视频不存在");
        }
        if (!EduStatusConstants.VIDEO_APPROVED.equals(video.getStatus()))
        {
            throw new ServiceException("只能关联审核通过的视频");
        }
        if (StringUtils.isEmpty(eduLesson.getVideoUrl()))
        {
            eduLesson.setVideoUrl(video.getVideoUrl());
        }
        if (eduLesson.getVideoDuration() == null || eduLesson.getVideoDuration() == 0)
        {
            eduLesson.setVideoDuration(video.getDuration());
        }
        if (StringUtils.isEmpty(eduLesson.getCoverImage()))
        {
            eduLesson.setCoverImage(video.getCoverImage());
        }
    }
}


