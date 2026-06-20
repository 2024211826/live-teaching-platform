package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduChapter;

/**
 * 课程章节Mapper接口
 *
 * @author ruoyi
 */
public interface EduChapterMapper
{
    public EduChapter selectEduChapterByChapterId(Long chapterId);

    public List<EduChapter> selectEduChapterList(EduChapter eduChapter);

    public Integer selectMaxChapterNo(Long courseId);

    public int insertEduChapter(EduChapter eduChapter);

    public int updateEduChapter(EduChapter eduChapter);

    public int updateChapterNo(@Param("chapterId") Long chapterId, @Param("chapterNo") Integer chapterNo);

    public int updateLessonCountByChapterId(Long chapterId);

    public int deleteEduChapterByChapterId(Long chapterId);

    public int deleteEduChapterByChapterIds(Long[] chapterIds);
}
