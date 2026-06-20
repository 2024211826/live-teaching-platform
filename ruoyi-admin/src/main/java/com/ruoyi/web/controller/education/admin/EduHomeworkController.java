package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduHomework;
import com.ruoyi.education.service.resource.IEduHomeworkService;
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
@RequestMapping("/education/homework")
public class EduHomeworkController extends BaseController
{
    @Autowired
    private IEduHomeworkService eduHomeworkService;

    @PreAuthorize("@ss.hasPermi('education:homework:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduHomework eduHomework)
    {
        startPage();
        List<EduHomework> list = eduHomeworkService.selectEduHomeworkList(eduHomework);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:homework:query')")
    @GetMapping("/options")
    public AjaxResult options(EduHomework eduHomework)
    {
        return success(eduHomeworkService.selectEduHomeworkList(eduHomework));
    }

    @PreAuthorize("@ss.hasPermi('education:homework:export')")
    @Log(title = "作业", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduHomework eduHomework)
    {
        List<EduHomework> list = eduHomeworkService.selectEduHomeworkList(eduHomework);
        ExcelUtil<EduHomework> util = new ExcelUtil<EduHomework>(EduHomework.class);
        util.exportExcel(response, list, "作业数据");
    }

    @PreAuthorize("@ss.hasPermi('education:homework:query')")
    @GetMapping(value = "/{homeworkId}")
    public AjaxResult getInfo(@PathVariable Long homeworkId)
    {
        return success(eduHomeworkService.selectEduHomeworkByHomeworkId(homeworkId));
    }

    @PreAuthorize("@ss.hasPermi('education:homework:add')")
    @Log(title = "作业", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduHomework eduHomework)
    {
        eduHomework.setCreateBy(getUsername());
        return toAjax(eduHomeworkService.insertEduHomework(eduHomework));
    }

    @PreAuthorize("@ss.hasPermi('education:homework:edit')")
    @Log(title = "作业", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduHomework eduHomework)
    {
        eduHomework.setUpdateBy(getUsername());
        return toAjax(eduHomeworkService.updateEduHomework(eduHomework));
    }

    @PreAuthorize("@ss.hasPermi('education:homework:remove')")
    @Log(title = "作业", businessType = BusinessType.DELETE)
    @DeleteMapping("/{homeworkIds}")
    public AjaxResult remove(@PathVariable Long[] homeworkIds)
    {
        return toAjax(eduHomeworkService.deleteEduHomeworkByHomeworkIds(homeworkIds));
    }
}

