package com.ruoyi.education.domain.vo.course;

import java.io.Serializable;
import java.util.List;
import com.ruoyi.education.domain.EduChapter;
import com.ruoyi.education.domain.EduLesson;

/**
 * 课程章节及课时内容
 *
 * @author ruoyi
 */
public class CourseContentItemVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    private EduChapter chapter;

    private List<EduLesson> lessons;

    public EduChapter getChapter()
    {
        return chapter;
    }

    public void setChapter(EduChapter chapter)
    {
        this.chapter = chapter;
    }

    public List<EduLesson> getLessons()
    {
        return lessons;
    }

    public void setLessons(List<EduLesson> lessons)
    {
        this.lessons = lessons;
    }
}
