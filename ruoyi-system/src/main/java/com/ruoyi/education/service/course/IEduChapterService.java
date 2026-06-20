package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduChapter;

/**
 * 课程章节Service接口
 *
 * @author ruoyi
 */
public interface IEduChapterService
{
    public EduChapter selectEduChapterByChapterId(Long chapterId);

    public List<EduChapter> selectEduChapterList(EduChapter eduChapter);

    public int insertEduChapter(EduChapter eduChapter);

    public int updateEduChapter(EduChapter eduChapter);

    public int updateChapterNo(Long chapterId, Integer chapterNo);

    public int deleteEduChapterByChapterIds(Long[] chapterIds);

    public int deleteEduChapterByChapterId(Long chapterId);
}

