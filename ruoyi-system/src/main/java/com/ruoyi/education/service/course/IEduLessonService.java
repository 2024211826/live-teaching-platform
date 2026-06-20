package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduLesson;

/**
 * 课程课时Service接口
 *
 * @author ruoyi
 */
public interface IEduLessonService
{
    public EduLesson selectEduLessonByLessonId(Long lessonId);

    public List<EduLesson> selectEduLessonList(EduLesson eduLesson);

    public int insertEduLesson(EduLesson eduLesson);

    public int updateEduLesson(EduLesson eduLesson);

    public int updateLessonNo(Long lessonId, Integer lessonNo);

    public int deleteEduLessonByLessonIds(Long[] lessonIds);

    public int deleteEduLessonByLessonId(Long lessonId);
}

