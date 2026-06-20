package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.education.domain.EduCourseMaterial;
import com.ruoyi.education.domain.EduExam;
import com.ruoyi.education.domain.EduExamSubmit;
import com.ruoyi.education.domain.EduHomework;
import com.ruoyi.education.domain.EduHomeworkSubmit;
import com.ruoyi.education.service.portal.IEduPortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生端教学资源Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/course")
public class EduPortalTeachingResourceController extends BaseController
{
    @Autowired
    private IEduPortalService eduPortalService;

    @GetMapping("/{courseId}/materials")
    public TableDataInfo materials(@PathVariable Long courseId, EduCourseMaterial query)
    {
        Long studentId = eduPortalService.resolveCurrentStudentId();
        startPage();
        return getDataTable(eduPortalService.selectCourseMaterials(courseId, query, studentId));
    }

    @PutMapping("/{courseId}/materials/{materialId}/download")
    public AjaxResult downloadMaterial(@PathVariable Long courseId, @PathVariable Long materialId)
    {
        return success(eduPortalService.downloadCourseMaterial(courseId, materialId));
    }

    @GetMapping("/{courseId}/homeworks")
    public TableDataInfo homeworks(@PathVariable Long courseId, EduHomework query)
    {
        Long studentId = eduPortalService.resolveCurrentStudentId();
        startPage();
        return getDataTable(eduPortalService.selectCourseHomeworks(courseId, query, studentId));
    }

    @PostMapping("/{courseId}/homeworks/{homeworkId}/submit")
    public AjaxResult submitHomework(@PathVariable Long courseId, @PathVariable Long homeworkId,
            @RequestBody EduHomeworkSubmit payload)
    {
        return success(eduPortalService.submitHomework(courseId, homeworkId, payload));
    }

    @GetMapping("/{courseId}/exams")
    public TableDataInfo exams(@PathVariable Long courseId, EduExam query)
    {
        Long studentId = eduPortalService.resolveCurrentStudentId();
        startPage();
        return getDataTable(eduPortalService.selectCourseExams(courseId, query, studentId));
    }

    @GetMapping("/{courseId}/exams/{examId}")
    public AjaxResult examDetail(@PathVariable Long courseId, @PathVariable Long examId)
    {
        return success(eduPortalService.selectExamDetail(courseId, examId));
    }

    @PostMapping("/{courseId}/exams/{examId}/submit")
    public AjaxResult submitExam(@PathVariable Long courseId, @PathVariable Long examId,
            @RequestBody EduExamSubmit payload)
    {
        return success(eduPortalService.submitExam(courseId, examId, payload));
    }
}

