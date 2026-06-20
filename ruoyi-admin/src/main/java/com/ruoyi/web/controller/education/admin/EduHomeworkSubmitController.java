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
import com.ruoyi.education.domain.EduHomeworkSubmit;
import com.ruoyi.education.service.resource.IEduHomeworkSubmitService;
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
@RequestMapping("/education/homeworkSubmit")
public class EduHomeworkSubmitController extends BaseController
{
    @Autowired
    private IEduHomeworkSubmitService eduHomeworkSubmitService;

    @PreAuthorize("@ss.hasPermi('education:homeworkSubmit:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduHomeworkSubmit eduHomeworkSubmit)
    {
        startPage();
        List<EduHomeworkSubmit> list = eduHomeworkSubmitService.selectEduHomeworkSubmitList(eduHomeworkSubmit);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:homeworkSubmit:export')")
    @Log(title = "作业提交", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduHomeworkSubmit eduHomeworkSubmit)
    {
        List<EduHomeworkSubmit> list = eduHomeworkSubmitService.selectEduHomeworkSubmitList(eduHomeworkSubmit);
        ExcelUtil<EduHomeworkSubmit> util = new ExcelUtil<EduHomeworkSubmit>(EduHomeworkSubmit.class);
        util.exportExcel(response, list, "作业提交数据");
    }

    @PreAuthorize("@ss.hasPermi('education:homeworkSubmit:query')")
    @GetMapping(value = "/{submitId}")
    public AjaxResult getInfo(@PathVariable Long submitId)
    {
        return success(eduHomeworkSubmitService.selectEduHomeworkSubmitBySubmitId(submitId));
    }

    @PreAuthorize("@ss.hasPermi('education:homeworkSubmit:add')")
    @Log(title = "作业提交", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduHomeworkSubmit eduHomeworkSubmit)
    {
        eduHomeworkSubmit.setCreateBy(getUsername());
        return toAjax(eduHomeworkSubmitService.insertEduHomeworkSubmit(eduHomeworkSubmit));
    }

    @PreAuthorize("@ss.hasPermi('education:homeworkSubmit:edit')")
    @Log(title = "作业提交", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduHomeworkSubmit eduHomeworkSubmit)
    {
        eduHomeworkSubmit.setUpdateBy(getUsername());
        if (EduStatusConstants.HOMEWORK_GRADED.equals(eduHomeworkSubmit.getStatus()))
        {
            eduHomeworkSubmit.setGradeBy(getUsername());
        }
        return toAjax(eduHomeworkSubmitService.updateEduHomeworkSubmit(eduHomeworkSubmit));
    }

    @PreAuthorize("@ss.hasPermi('education:homeworkSubmit:remove')")
    @Log(title = "作业提交", businessType = BusinessType.DELETE)
    @DeleteMapping("/{submitIds}")
    public AjaxResult remove(@PathVariable Long[] submitIds)
    {
        return toAjax(eduHomeworkSubmitService.deleteEduHomeworkSubmitBySubmitIds(submitIds));
    }
}

