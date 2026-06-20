package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduCourseFavorite;
import com.ruoyi.education.service.course.IEduCourseFavoriteService;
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
 * 课程收藏Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/favorite")
public class EduCourseFavoriteController extends BaseController
{
    @Autowired
    private IEduCourseFavoriteService eduCourseFavoriteService;

    @PreAuthorize("@ss.hasPermi('education:favorite:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduCourseFavorite eduCourseFavorite)
    {
        startPage();
        List<EduCourseFavorite> list = eduCourseFavoriteService.selectEduCourseFavoriteList(eduCourseFavorite);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:favorite:export')")
    @Log(title = "课程收藏", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduCourseFavorite eduCourseFavorite)
    {
        List<EduCourseFavorite> list = eduCourseFavoriteService.selectEduCourseFavoriteList(eduCourseFavorite);
        ExcelUtil<EduCourseFavorite> util = new ExcelUtil<EduCourseFavorite>(EduCourseFavorite.class);
        util.exportExcel(response, list, "课程收藏数据");
    }

    @PreAuthorize("@ss.hasPermi('education:favorite:query')")
    @GetMapping(value = "/{favoriteId}")
    public AjaxResult getInfo(@PathVariable Long favoriteId)
    {
        return success(eduCourseFavoriteService.selectEduCourseFavoriteByFavoriteId(favoriteId));
    }

    @GetMapping("/check/{studentId}/{courseId}")
    public AjaxResult check(@PathVariable Long studentId, @PathVariable Long courseId)
    {
        return success(eduCourseFavoriteService.selectEduCourseFavoriteByStudentCourse(studentId, courseId) != null);
    }

    @GetMapping("/course/{courseId}/count")
    public AjaxResult count(@PathVariable Long courseId)
    {
        return success(eduCourseFavoriteService.countCourseFavorite(courseId));
    }

    @PreAuthorize("@ss.hasPermi('education:favorite:add')")
    @Log(title = "课程收藏", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduCourseFavorite eduCourseFavorite)
    {
        return toAjax(eduCourseFavoriteService.insertEduCourseFavorite(eduCourseFavorite));
    }

    @PreAuthorize("@ss.hasPermi('education:favorite:edit')")
    @Log(title = "课程收藏", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduCourseFavorite eduCourseFavorite)
    {
        return toAjax(eduCourseFavoriteService.updateEduCourseFavorite(eduCourseFavorite));
    }

    @PreAuthorize("@ss.hasPermi('education:favorite:remove')")
    @Log(title = "取消收藏", businessType = BusinessType.DELETE)
    @DeleteMapping("/student/{studentId}/course/{courseId}")
    public AjaxResult cancel(@PathVariable Long studentId, @PathVariable Long courseId)
    {
        return toAjax(eduCourseFavoriteService.deleteEduCourseFavoriteByStudentCourse(studentId, courseId));
    }

    @PreAuthorize("@ss.hasPermi('education:favorite:remove')")
    @Log(title = "课程收藏", businessType = BusinessType.DELETE)
    @DeleteMapping("/{favoriteIds}")
    public AjaxResult remove(@PathVariable Long[] favoriteIds)
    {
        return toAjax(eduCourseFavoriteService.deleteEduCourseFavoriteByFavoriteIds(favoriteIds));
    }
}

