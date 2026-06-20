package com.ruoyi.education.service.impl.course;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduChapter;
import com.ruoyi.education.mapper.EduChapterMapper;
import com.ruoyi.education.mapper.EduLessonMapper;
import com.ruoyi.education.service.course.IEduChapterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 课程章节Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduChapterServiceImpl implements IEduChapterService
{
    @Autowired
    private EduChapterMapper eduChapterMapper;

    @Autowired
    private EduLessonMapper eduLessonMapper;

    @Override
    public EduChapter selectEduChapterByChapterId(Long chapterId)
    {
        return eduChapterMapper.selectEduChapterByChapterId(chapterId);
    }

    @Override
    public List<EduChapter> selectEduChapterList(EduChapter eduChapter)
    {
        return eduChapterMapper.selectEduChapterList(eduChapter);
    }

    @Override
    public int insertEduChapter(EduChapter eduChapter)
    {
        eduChapter.setCreateTime(DateUtils.getNowDate());
        if (eduChapter.getChapterNo() == null)
        {
            Integer maxNo = eduChapterMapper.selectMaxChapterNo(eduChapter.getCourseId());
            eduChapter.setChapterNo(maxNo == null ? 1 : maxNo + 1);
        }
        if (eduChapter.getDuration() == null)
        {
            eduChapter.setDuration(0);
        }
        if (eduChapter.getLessonCount() == null)
        {
            eduChapter.setLessonCount(0);
        }
        if (eduChapter.getIsFree() == null)
        {
            eduChapter.setIsFree(EduStatusConstants.NO);
        }
        return eduChapterMapper.insertEduChapter(eduChapter);
    }

    @Override
    public int updateEduChapter(EduChapter eduChapter)
    {
        eduChapter.setUpdateTime(DateUtils.getNowDate());
        return eduChapterMapper.updateEduChapter(eduChapter);
    }

    @Override
    public int updateChapterNo(Long chapterId, Integer chapterNo)
    {
        return eduChapterMapper.updateChapterNo(chapterId, chapterNo);
    }

    @Override
    @Transactional
    public int deleteEduChapterByChapterIds(Long[] chapterIds)
    {
        Set<Long> courseIds = new HashSet<Long>();
        for (Long chapterId : chapterIds)
        {
            EduChapter chapter = eduChapterMapper.selectEduChapterByChapterId(chapterId);
            if (chapter != null && chapter.getCourseId() != null)
            {
                courseIds.add(chapter.getCourseId());
            }
        }
        eduLessonMapper.deleteEduLessonByChapterIds(chapterIds);
        int rows = eduChapterMapper.deleteEduChapterByChapterIds(chapterIds);
        for (Long courseId : courseIds)
        {
            eduLessonMapper.updateCourseLessonSummary(courseId);
        }
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduChapterByChapterId(Long chapterId)
    {
        EduChapter chapter = eduChapterMapper.selectEduChapterByChapterId(chapterId);
        eduLessonMapper.deleteEduLessonByChapterId(chapterId);
        int rows = eduChapterMapper.deleteEduChapterByChapterId(chapterId);
        if (chapter != null && chapter.getCourseId() != null)
        {
            eduLessonMapper.updateCourseLessonSummary(chapter.getCourseId());
        }
        return rows;
    }
}


