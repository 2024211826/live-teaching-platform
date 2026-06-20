package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.service.course.IEduStudyRecordService;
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
 * 学习记录Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/studyRecord")
public class EduStudyRecordController extends BaseController
{
    @Autowired
    private IEduStudyRecordService eduStudyRecordService;

    @PreAuthorize("@ss.hasPermi('education:studyRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduStudyRecord eduStudyRecord)
    {
        startPage();
        List<EduStudyRecord> list = eduStudyRecordService.selectEduStudyRecordList(eduStudyRecord);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:studyRecord:export')")
    @Log(title = "学习记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduStudyRecord eduStudyRecord)
    {
        List<EduStudyRecord> list = eduStudyRecordService.selectEduStudyRecordList(eduStudyRecord);
        ExcelUtil<EduStudyRecord> util = new ExcelUtil<EduStudyRecord>(EduStudyRecord.class);
        util.exportExcel(response, list, "学习记录数据");
    }

    @PreAuthorize("@ss.hasPermi('education:studyRecord:query')")
    @GetMapping(value = "/{recordId}")
    public AjaxResult getInfo(@PathVariable Long recordId)
    {
        return success(eduStudyRecordService.selectEduStudyRecordByRecordId(recordId));
    }

    @GetMapping("/student/{studentId}/summary")
    public AjaxResult studentSummary(@PathVariable Long studentId)
    {
        return success(eduStudyRecordService.selectStudentStudySummary(studentId));
    }

    @GetMapping("/course/{courseId}/summary")
    public AjaxResult courseSummary(@PathVariable Long courseId)
    {
        return success(eduStudyRecordService.selectCourseStudySummary(courseId));
    }

    @PreAuthorize("@ss.hasPermi('education:studyRecord:add')")
    @Log(title = "学习记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduStudyRecord eduStudyRecord)
    {
        return toAjax(eduStudyRecordService.insertEduStudyRecord(eduStudyRecord));
    }

    @PreAuthorize("@ss.hasPermi('education:studyRecord:edit')")
    @Log(title = "学习进度更新", businessType = BusinessType.UPDATE)
    @PostMapping("/save")
    public AjaxResult save(@RequestBody EduStudyRecord eduStudyRecord)
    {
        return toAjax(eduStudyRecordService.saveOrUpdateEduStudyRecord(eduStudyRecord));
    }

    @PreAuthorize("@ss.hasPermi('education:studyRecord:edit')")
    @Log(title = "学习记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduStudyRecord eduStudyRecord)
    {
        return toAjax(eduStudyRecordService.updateEduStudyRecord(eduStudyRecord));
    }

    @PreAuthorize("@ss.hasPermi('education:studyRecord:remove')")
    @Log(title = "学习记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recordIds}")
    public AjaxResult remove(@PathVariable Long[] recordIds)
    {
        return toAjax(eduStudyRecordService.deleteEduStudyRecordByRecordIds(recordIds));
    }
}

