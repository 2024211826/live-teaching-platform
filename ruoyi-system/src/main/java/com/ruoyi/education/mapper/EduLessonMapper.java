package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduLesson;

/**
 * 课程课时Mapper接口
 *
 * @author ruoyi
 */
public interface EduLessonMapper
{
    public EduLesson selectEduLessonByLessonId(Long lessonId);

    public List<EduLesson> selectEduLessonList(EduLesson eduLesson);

    public Integer selectMaxLessonNo(Long chapterId);

    public int insertEduLesson(EduLesson eduLesson);

    public int updateEduLesson(EduLesson eduLesson);

    public int updateLessonNo(@Param("lessonId") Long lessonId, @Param("lessonNo") Integer lessonNo);

    public int deleteEduLessonByLessonId(Long lessonId);

    public int deleteEduLessonByLessonIds(Long[] lessonIds);

    public int deleteEduLessonByChapterId(Long chapterId);

    public int deleteEduLessonByChapterIds(Long[] chapterIds);

    public int updateCourseLessonSummary(Long courseId);
}
