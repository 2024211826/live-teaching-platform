package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduCourseComment;
import com.ruoyi.education.service.portal.IEduPortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生端课程Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/course")
public class EduPortalCourseController extends BaseController
{
    @Autowired
    private IEduPortalService eduPortalService;

    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(EduCourse eduCourse)
    {
        startPage();
        return getDataTable(eduPortalService.selectPublishedCourseList(eduCourse));
    }

    @Anonymous
    @GetMapping("/{courseId}")
    public AjaxResult getInfo(@PathVariable Long courseId)
    {
        return success(eduPortalService.selectPublishedCourse(courseId));
    }

    @Anonymous
    @GetMapping("/{courseId}/chapters")
    public AjaxResult chapters(@PathVariable Long courseId)
    {
        return success(eduPortalService.selectPublicCourseChapters(courseId));
    }

    @GetMapping("/{courseId}/content")
    public AjaxResult content(@PathVariable Long courseId)
    {
        return success(eduPortalService.selectCourseContent(courseId));
    }

    @PostMapping("/{courseId}/enroll")
    public AjaxResult enroll(@PathVariable Long courseId)
    {
        return success(eduPortalService.enrollCourse(courseId));
    }

    @GetMapping("/{courseId}/access")
    public AjaxResult access(@PathVariable Long courseId)
    {
        return success(eduPortalService.checkCourseAccess(courseId));
    }

    @GetMapping("/favorite/list")
    public TableDataInfo myFavorites()
    {
        Long studentId = eduPortalService.resolveCurrentStudentId();
        startPage();
        return getDataTable(eduPortalService.selectFavoriteCourses(studentId));
    }

    @GetMapping("/{courseId}/favorite")
    public AjaxResult favoriteStatus(@PathVariable Long courseId)
    {
        return success(eduPortalService.selectFavoriteStatus(courseId));
    }

    @PostMapping("/{courseId}/favorite")
    public AjaxResult favorite(@PathVariable Long courseId)
    {
        return success(eduPortalService.favoriteCourse(courseId));
    }

    @DeleteMapping("/{courseId}/favorite")
    public AjaxResult cancelFavorite(@PathVariable Long courseId)
    {
        return success(eduPortalService.cancelFavoriteCourse(courseId));
    }

    @Anonymous
    @GetMapping("/{courseId}/comments")
    public AjaxResult comments(@PathVariable Long courseId)
    {
        return success(eduPortalService.selectCourseComments(courseId));
    }

    @PostMapping("/{courseId}/comments")
    public AjaxResult comment(@PathVariable Long courseId, @RequestBody EduCourseComment eduCourseComment)
    {
        return success(eduPortalService.publishCourseComment(courseId, eduCourseComment));
    }
}

