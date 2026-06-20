package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduLesson;
import com.ruoyi.education.service.course.IEduLessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课程课时Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/lesson")
public class EduLessonController extends BaseController
{
    @Autowired
    private IEduLessonService eduLessonService;

    @PreAuthorize("@ss.hasPermi('education:lesson:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduLesson eduLesson)
    {
        startPage();
        List<EduLesson> list = eduLessonService.selectEduLessonList(eduLesson);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:query')")
    @GetMapping("/options")
    public AjaxResult options(EduLesson eduLesson)
    {
        return success(eduLessonService.selectEduLessonList(eduLesson));
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:export')")
    @Log(title = "课程课时", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduLesson eduLesson)
    {
        List<EduLesson> list = eduLessonService.selectEduLessonList(eduLesson);
        ExcelUtil<EduLesson> util = new ExcelUtil<EduLesson>(EduLesson.class);
        util.exportExcel(response, list, "课程课时数据");
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:query')")
    @GetMapping(value = "/{lessonId}")
    public AjaxResult getInfo(@PathVariable Long lessonId)
    {
        return success(eduLessonService.selectEduLessonByLessonId(lessonId));
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:add')")
    @Log(title = "课程课时", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduLesson eduLesson)
    {
        return toAjax(eduLessonService.insertEduLesson(eduLesson));
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:edit')")
    @Log(title = "课程课时", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduLesson eduLesson)
    {
        return toAjax(eduLessonService.updateEduLesson(eduLesson));
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:edit')")
    @Log(title = "课时排序", businessType = BusinessType.UPDATE)
    @PutMapping("/{lessonId}/sort/{lessonNo}")
    public AjaxResult sort(@PathVariable Long lessonId, @PathVariable Integer lessonNo)
    {
        return toAjax(eduLessonService.updateLessonNo(lessonId, lessonNo));
    }

    @PreAuthorize("@ss.hasPermi('education:lesson:remove')")
    @Log(title = "课程课时", businessType = BusinessType.DELETE)
    @DeleteMapping("/{lessonIds}")
    public AjaxResult remove(@PathVariable Long[] lessonIds)
    {
        return toAjax(eduLessonService.deleteEduLessonByLessonIds(lessonIds));
    }
}

