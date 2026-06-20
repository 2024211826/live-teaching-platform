package com.ruoyi.education.service.impl.portal;

import java.util.ArrayList;
import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduChapter;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduCourseComment;
import com.ruoyi.education.domain.EduCourseEnroll;
import com.ruoyi.education.domain.EduCourseFavorite;
import com.ruoyi.education.domain.EduLesson;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.domain.vo.course.CourseContentItemVO;
import com.ruoyi.education.domain.vo.course.CourseFavoriteStatusVO;
import com.ruoyi.education.mapper.EduChapterMapper;
import com.ruoyi.education.mapper.EduLessonMapper;
import com.ruoyi.education.service.course.IEduCourseCommentService;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
import com.ruoyi.education.service.course.IEduCourseFavoriteService;
import com.ruoyi.education.service.course.IEduCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 学生端课程内容服务
 *
 * @author ruoyi
 */
@Service
public class EduPortalCourseService
{
    @Autowired
    private IEduCourseService eduCourseService;

    @Autowired
    private IEduCourseEnrollService eduCourseEnrollService;

    @Autowired
    private IEduCourseFavoriteService eduCourseFavoriteService;

    @Autowired
    private IEduCourseCommentService eduCourseCommentService;

    @Autowired
    private EduChapterMapper eduChapterMapper;

    @Autowired
    private EduLessonMapper eduLessonMapper;

    public List<EduCourse> selectPublishedCourseList(EduCourse eduCourse)
    {
        if (eduCourse == null)
        {
            eduCourse = new EduCourse();
        }
        eduCourse.setStatus(EduStatusConstants.COURSE_PUBLISHED);
        return eduCourseService.selectEduCourseList(eduCourse);
    }

    public EduCourse selectPublishedCourse(Long courseId)
    {
        return requirePublishedCourse(courseId);
    }

    public List<CourseContentItemVO> selectPublicCourseChapters(Long courseId)
    {
        EduCourse course = requirePublishedCourse(courseId);
        List<CourseContentItemVO> content = selectCourseContentUnchecked(courseId);
        clearLockedLessonUrls(content, EduStatusConstants.YES.equals(course.getIsFree()));
        return content;
    }

    public List<CourseContentItemVO> selectCourseContent(Long courseId, Long studentId)
    {
        CourseAccessResult access = checkCourseAccess(courseId, studentId);
        if (!access.isHasAccess())
        {
            throw new ServiceException(access.getReason());
        }
        return selectCourseContentUnchecked(courseId);
    }

    public EduCourseEnroll enrollCourse(Long courseId, Long studentId)
    {
        return eduCourseEnrollService.enrollCourse(studentId, courseId, null);
    }

    public CourseAccessResult checkCourseAccess(Long courseId, Long studentId)
    {
        return eduCourseEnrollService.checkCourseAccess(studentId, courseId);
    }

    public List<EduCourseFavorite> selectFavoriteCourses(Long studentId)
    {
        EduCourseFavorite query = new EduCourseFavorite();
        query.setStudentId(studentId);
        return eduCourseFavoriteService.selectEduCourseFavoriteList(query);
    }

    public CourseFavoriteStatusVO selectFavoriteStatus(Long courseId, Long studentId)
    {
        requirePublishedCourse(courseId);
        return buildFavoriteStatus(studentId, courseId);
    }

    public CourseFavoriteStatusVO favoriteCourse(Long courseId, Long studentId)
    {
        requirePublishedCourse(courseId);
        EduCourseFavorite favorite = new EduCourseFavorite();
        favorite.setStudentId(studentId);
        favorite.setCourseId(courseId);
        eduCourseFavoriteService.insertEduCourseFavorite(favorite);
        return buildFavoriteStatus(studentId, courseId);
    }

    public CourseFavoriteStatusVO cancelFavoriteCourse(Long courseId, Long studentId)
    {
        requirePublishedCourse(courseId);
        eduCourseFavoriteService.deleteEduCourseFavoriteByStudentCourse(studentId, courseId);
        return buildFavoriteStatus(studentId, courseId);
    }

    public List<EduCourseComment> selectCourseComments(Long courseId)
    {
        requirePublishedCourse(courseId);
        EduCourseComment query = new EduCourseComment();
        query.setCourseId(courseId);
        query.setStatus(EduStatusConstants.COMMENT_NORMAL);
        return eduCourseCommentService.selectEduCourseCommentTree(query);
    }

    public EduCourseComment publishCourseComment(Long courseId, EduCourseComment eduCourseComment, Long studentId)
    {
        CourseAccessResult access = checkCourseAccess(courseId, studentId);
        if (!access.isHasAccess())
        {
            throw new ServiceException(access.getReason());
        }
        validateComment(courseId, eduCourseComment);
        eduCourseComment.setContent(eduCourseComment.getContent().trim());
        eduCourseComment.setCourseId(courseId);
        eduCourseComment.setStudentId(studentId);
        eduCourseComment.setStatus(EduStatusConstants.COMMENT_NORMAL);
        eduCourseCommentService.insertEduCourseComment(eduCourseComment);
        return eduCourseComment;
    }

    private List<CourseContentItemVO> selectCourseContentUnchecked(Long courseId)
    {
        EduChapter chapterQuery = new EduChapter();
        chapterQuery.setCourseId(courseId);
        List<EduChapter> chapters = eduChapterMapper.selectEduChapterList(chapterQuery);
        List<CourseContentItemVO> result = new ArrayList<CourseContentItemVO>();
        for (EduChapter chapter : chapters)
        {
            EduLesson lessonQuery = new EduLesson();
            lessonQuery.setCourseId(courseId);
            lessonQuery.setChapterId(chapter.getChapterId());
            lessonQuery.setStatus(EduStatusConstants.LESSON_NORMAL);
            CourseContentItemVO item = new CourseContentItemVO();
            item.setChapter(chapter);
            item.setLessons(eduLessonMapper.selectEduLessonList(lessonQuery));
            result.add(item);
        }
        return result;
    }

    private EduCourse requirePublishedCourse(Long courseId)
    {
        EduCourse course = eduCourseService.selectEduCourseByCourseId(courseId);
        if (course == null || !EduStatusConstants.COURSE_PUBLISHED.equals(course.getStatus()))
        {
            throw new ServiceException("课程不存在或未发布");
        }
        return course;
    }

    private CourseFavoriteStatusVO buildFavoriteStatus(Long studentId, Long courseId)
    {
        boolean favorited = eduCourseFavoriteService.selectEduCourseFavoriteByStudentCourse(studentId, courseId) != null;
        Integer favoriteCount = eduCourseFavoriteService.countCourseFavorite(courseId);
        return new CourseFavoriteStatusVO(favorited, favoriteCount == null ? 0 : favoriteCount);
    }

    private void validateComment(Long courseId, EduCourseComment eduCourseComment)
    {
        if (eduCourseComment == null || StringUtils.isBlank(eduCourseComment.getContent()))
        {
            throw new ServiceException("评论内容不能为空");
        }
        if (eduCourseComment.getContent().length() > 1000)
        {
            throw new ServiceException("评论内容不能超过1000字");
        }
        Integer rating = eduCourseComment.getRating();
        if (rating != null && (rating < 1 || rating > 5))
        {
            throw new ServiceException("评分必须在1到5之间");
        }
        Long parentId = eduCourseComment.getParentId();
        if (parentId != null && parentId.longValue() != 0L)
        {
            EduCourseComment parent = eduCourseCommentService.selectEduCourseCommentByCommentId(parentId);
            if (parent == null || !courseId.equals(parent.getCourseId())
                    || !EduStatusConstants.COMMENT_NORMAL.equals(parent.getStatus()))
            {
                throw new ServiceException("回复的评论不存在或不可用");
            }
        }
    }

    private void clearLockedLessonUrls(List<CourseContentItemVO> content, boolean hasCourseAccess)
    {
        if (hasCourseAccess)
        {
            return;
        }
        for (CourseContentItemVO item : content)
        {
            List<EduLesson> lessonList = item.getLessons();
            if (lessonList != null)
            {
                for (EduLesson lesson : lessonList)
                {
                    if (!EduStatusConstants.YES.equals(lesson.getIsFree()))
                    {
                        lesson.setVideoUrl(null);
                    }
                }
            }
        }
    }
}

