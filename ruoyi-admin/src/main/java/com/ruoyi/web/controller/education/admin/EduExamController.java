package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduExam;
import com.ruoyi.education.service.resource.IEduExamService;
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
@RequestMapping("/education/exam")
public class EduExamController extends BaseController
{
    @Autowired
    private IEduExamService eduExamService;

    @PreAuthorize("@ss.hasPermi('education:exam:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduExam eduExam)
    {
        startPage();
        List<EduExam> list = eduExamService.selectEduExamList(eduExam);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:exam:query')")
    @GetMapping("/options")
    public AjaxResult options(EduExam eduExam)
    {
        return success(eduExamService.selectEduExamList(eduExam));
    }

    @PreAuthorize("@ss.hasPermi('education:exam:export')")
    @Log(title = "考试", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduExam eduExam)
    {
        List<EduExam> list = eduExamService.selectEduExamList(eduExam);
        ExcelUtil<EduExam> util = new ExcelUtil<EduExam>(EduExam.class);
        util.exportExcel(response, list, "考试数据");
    }

    @PreAuthorize("@ss.hasPermi('education:exam:query')")
    @GetMapping(value = "/{examId}")
    public AjaxResult getInfo(@PathVariable Long examId)
    {
        return success(eduExamService.selectEduExamByExamId(examId));
    }

    @PreAuthorize("@ss.hasPermi('education:exam:add')")
    @Log(title = "考试", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduExam eduExam)
    {
        eduExam.setCreateBy(getUsername());
        return toAjax(eduExamService.insertEduExam(eduExam));
    }

    @PreAuthorize("@ss.hasPermi('education:exam:edit')")
    @Log(title = "考试", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduExam eduExam)
    {
        eduExam.setUpdateBy(getUsername());
        return toAjax(eduExamService.updateEduExam(eduExam));
    }

    @PreAuthorize("@ss.hasPermi('education:exam:remove')")
    @Log(title = "考试", businessType = BusinessType.DELETE)
    @DeleteMapping("/{examIds}")
    public AjaxResult remove(@PathVariable Long[] examIds)
    {
        return toAjax(eduExamService.deleteEduExamByExamIds(examIds));
    }
}

