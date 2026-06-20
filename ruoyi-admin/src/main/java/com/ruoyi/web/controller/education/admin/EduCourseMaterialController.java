package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduCourseMaterial;
import com.ruoyi.education.service.course.IEduCourseMaterialService;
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

@RestController
@RequestMapping("/education/material")
public class EduCourseMaterialController extends BaseController
{
    @Autowired
    private IEduCourseMaterialService eduCourseMaterialService;

    @PreAuthorize("@ss.hasPermi('education:material:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduCourseMaterial eduCourseMaterial)
    {
        startPage();
        List<EduCourseMaterial> list = eduCourseMaterialService.selectEduCourseMaterialList(eduCourseMaterial);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:material:export')")
    @Log(title = "课程资料", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduCourseMaterial eduCourseMaterial)
    {
        List<EduCourseMaterial> list = eduCourseMaterialService.selectEduCourseMaterialList(eduCourseMaterial);
        ExcelUtil<EduCourseMaterial> util = new ExcelUtil<EduCourseMaterial>(EduCourseMaterial.class);
        util.exportExcel(response, list, "课程资料数据");
    }

    @PreAuthorize("@ss.hasPermi('education:material:query')")
    @GetMapping(value = "/{materialId}")
    public AjaxResult getInfo(@PathVariable Long materialId)
    {
        return success(eduCourseMaterialService.selectEduCourseMaterialByMaterialId(materialId));
    }

    @PreAuthorize("@ss.hasPermi('education:material:query')")
    @PutMapping(value = "/{materialId}/download")
    public AjaxResult download(@PathVariable Long materialId)
    {
        eduCourseMaterialService.increaseEduCourseMaterialDownloadCount(materialId);
        return success(eduCourseMaterialService.selectEduCourseMaterialByMaterialId(materialId));
    }

    @PreAuthorize("@ss.hasPermi('education:material:add')")
    @Log(title = "课程资料", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduCourseMaterial eduCourseMaterial)
    {
        eduCourseMaterial.setCreateBy(getUsername());
        return toAjax(eduCourseMaterialService.insertEduCourseMaterial(eduCourseMaterial));
    }

    @PreAuthorize("@ss.hasPermi('education:material:edit')")
    @Log(title = "课程资料", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduCourseMaterial eduCourseMaterial)
    {
        eduCourseMaterial.setUpdateBy(getUsername());
        return toAjax(eduCourseMaterialService.updateEduCourseMaterial(eduCourseMaterial));
    }

    @PreAuthorize("@ss.hasPermi('education:material:remove')")
    @Log(title = "课程资料", businessType = BusinessType.DELETE)
    @DeleteMapping("/{materialIds}")
    public AjaxResult remove(@PathVariable Long[] materialIds)
    {
        return toAjax(eduCourseMaterialService.deleteEduCourseMaterialByMaterialIds(materialIds));
    }
}

