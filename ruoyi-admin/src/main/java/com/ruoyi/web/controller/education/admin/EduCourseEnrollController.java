package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduCourseEnroll;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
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
 * 课程报名Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/enroll")
public class EduCourseEnrollController extends BaseController
{
    @Autowired
    private IEduCourseEnrollService eduCourseEnrollService;

    @PreAuthorize("@ss.hasPermi('education:enroll:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduCourseEnroll eduCourseEnroll)
    {
        startPage();
        List<EduCourseEnroll> list = eduCourseEnrollService.selectEduCourseEnrollList(eduCourseEnroll);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:enroll:export')")
    @Log(title = "课程报名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduCourseEnroll eduCourseEnroll)
    {
        List<EduCourseEnroll> list = eduCourseEnrollService.selectEduCourseEnrollList(eduCourseEnroll);
        ExcelUtil<EduCourseEnroll> util = new ExcelUtil<EduCourseEnroll>(EduCourseEnroll.class);
        util.exportExcel(response, list, "课程报名数据");
    }

    @PreAuthorize("@ss.hasPermi('education:enroll:query')")
    @GetMapping(value = "/{enrollId}")
    public AjaxResult getInfo(@PathVariable Long enrollId)
    {
        return success(eduCourseEnrollService.selectEduCourseEnrollByEnrollId(enrollId));
    }

    @PreAuthorize("@ss.hasPermi('education:enroll:add')")
    @Log(title = "课程报名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduCourseEnroll eduCourseEnroll)
    {
        return toAjax(eduCourseEnrollService.insertEduCourseEnroll(eduCourseEnroll));
    }

    @PreAuthorize("@ss.hasPermi('education:enroll:edit')")
    @Log(title = "课程报名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduCourseEnroll eduCourseEnroll)
    {
        return toAjax(eduCourseEnrollService.updateEduCourseEnroll(eduCourseEnroll));
    }

    @PreAuthorize("@ss.hasPermi('education:enroll:edit')")
    @Log(title = "课程报名状态", businessType = BusinessType.UPDATE)
    @PutMapping("/{enrollId}/status/{status}")
    public AjaxResult status(@PathVariable Long enrollId, @PathVariable String status)
    {
        return toAjax(eduCourseEnrollService.updateEduCourseEnrollStatus(enrollId, status));
    }

    @PreAuthorize("@ss.hasPermi('education:enroll:remove')")
    @Log(title = "课程报名", businessType = BusinessType.DELETE)
    @DeleteMapping("/{enrollIds}")
    public AjaxResult remove(@PathVariable Long[] enrollIds)
    {
        return toAjax(eduCourseEnrollService.deleteEduCourseEnrollByEnrollIds(enrollIds));
    }
}

