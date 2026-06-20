package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduExamQuestion;
import com.ruoyi.education.service.resource.IEduExamQuestionService;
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
@RequestMapping("/education/examQuestion")
public class EduExamQuestionController extends BaseController
{
    @Autowired
    private IEduExamQuestionService eduExamQuestionService;

    @PreAuthorize("@ss.hasPermi('education:examQuestion:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduExamQuestion eduExamQuestion)
    {
        startPage();
        List<EduExamQuestion> list = eduExamQuestionService.selectEduExamQuestionList(eduExamQuestion);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:examQuestion:export')")
    @Log(title = "考试试题", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduExamQuestion eduExamQuestion)
    {
        List<EduExamQuestion> list = eduExamQuestionService.selectEduExamQuestionList(eduExamQuestion);
        ExcelUtil<EduExamQuestion> util = new ExcelUtil<EduExamQuestion>(EduExamQuestion.class);
        util.exportExcel(response, list, "考试试题数据");
    }

    @PreAuthorize("@ss.hasPermi('education:examQuestion:query')")
    @GetMapping(value = "/{questionId}")
    public AjaxResult getInfo(@PathVariable Long questionId)
    {
        return success(eduExamQuestionService.selectEduExamQuestionByQuestionId(questionId));
    }

    @PreAuthorize("@ss.hasPermi('education:examQuestion:add')")
    @Log(title = "考试试题", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduExamQuestion eduExamQuestion)
    {
        eduExamQuestion.setCreateBy(getUsername());
        return toAjax(eduExamQuestionService.insertEduExamQuestion(eduExamQuestion));
    }

    @PreAuthorize("@ss.hasPermi('education:examQuestion:edit')")
    @Log(title = "考试试题", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduExamQuestion eduExamQuestion)
    {
        eduExamQuestion.setUpdateBy(getUsername());
        return toAjax(eduExamQuestionService.updateEduExamQuestion(eduExamQuestion));
    }

    @PreAuthorize("@ss.hasPermi('education:examQuestion:remove')")
    @Log(title = "考试试题", businessType = BusinessType.DELETE)
    @DeleteMapping("/{questionIds}")
    public AjaxResult remove(@PathVariable Long[] questionIds)
    {
        return toAjax(eduExamQuestionService.deleteEduExamQuestionByQuestionIds(questionIds));
    }
}

