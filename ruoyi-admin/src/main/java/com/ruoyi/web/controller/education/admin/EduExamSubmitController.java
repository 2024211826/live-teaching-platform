package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduExamSubmit;
import com.ruoyi.education.service.resource.IEduExamSubmitService;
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
@RequestMapping("/education/examSubmit")
public class EduExamSubmitController extends BaseController
{
    @Autowired
    private IEduExamSubmitService eduExamSubmitService;

    @PreAuthorize("@ss.hasPermi('education:examSubmit:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduExamSubmit eduExamSubmit)
    {
        startPage();
        List<EduExamSubmit> list = eduExamSubmitService.selectEduExamSubmitList(eduExamSubmit);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:examSubmit:export')")
    @Log(title = "考试答题记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduExamSubmit eduExamSubmit)
    {
        List<EduExamSubmit> list = eduExamSubmitService.selectEduExamSubmitList(eduExamSubmit);
        ExcelUtil<EduExamSubmit> util = new ExcelUtil<EduExamSubmit>(EduExamSubmit.class);
        util.exportExcel(response, list, "考试答题记录数据");
    }

    @PreAuthorize("@ss.hasPermi('education:examSubmit:query')")
    @GetMapping(value = "/{submitId}")
    public AjaxResult getInfo(@PathVariable Long submitId)
    {
        return success(eduExamSubmitService.selectEduExamSubmitBySubmitId(submitId));
    }

    @PreAuthorize("@ss.hasPermi('education:examSubmit:add')")
    @Log(title = "考试答题记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduExamSubmit eduExamSubmit)
    {
        eduExamSubmit.setCreateBy(getUsername());
        return toAjax(eduExamSubmitService.insertEduExamSubmit(eduExamSubmit));
    }

    @PreAuthorize("@ss.hasPermi('education:examSubmit:edit')")
    @Log(title = "考试答题记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduExamSubmit eduExamSubmit)
    {
        eduExamSubmit.setUpdateBy(getUsername());
        if (EduStatusConstants.EXAM_GRADED.equals(eduExamSubmit.getStatus()))
        {
            eduExamSubmit.setGradeBy(getUsername());
        }
        return toAjax(eduExamSubmitService.updateEduExamSubmit(eduExamSubmit));
    }

    @PreAuthorize("@ss.hasPermi('education:examSubmit:remove')")
    @Log(title = "考试答题记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{submitIds}")
    public AjaxResult remove(@PathVariable Long[] submitIds)
    {
        return toAjax(eduExamSubmitService.deleteEduExamSubmitBySubmitIds(submitIds));
    }
}

