package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduVideoUploadRecord;
import com.ruoyi.education.service.course.IEduVideoUploadRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 视频上传记录Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/videoUpload")
public class EduVideoUploadRecordController extends BaseController
{
    @Autowired
    private IEduVideoUploadRecordService eduVideoUploadRecordService;

    @PreAuthorize("@ss.hasPermi('education:videoUpload:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduVideoUploadRecord eduVideoUploadRecord)
    {
        startPage();
        List<EduVideoUploadRecord> list = eduVideoUploadRecordService.selectEduVideoUploadRecordList(eduVideoUploadRecord);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:videoUpload:export')")
    @Log(title = "视频上传记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduVideoUploadRecord eduVideoUploadRecord)
    {
        List<EduVideoUploadRecord> list = eduVideoUploadRecordService.selectEduVideoUploadRecordList(eduVideoUploadRecord);
        ExcelUtil<EduVideoUploadRecord> util = new ExcelUtil<EduVideoUploadRecord>(EduVideoUploadRecord.class);
        util.exportExcel(response, list, "视频上传记录数据");
    }

    @PreAuthorize("@ss.hasPermi('education:videoUpload:query')")
    @GetMapping(value = "/{uploadId}")
    public AjaxResult getInfo(@PathVariable Long uploadId)
    {
        return success(eduVideoUploadRecordService.selectEduVideoUploadRecordByUploadId(uploadId));
    }

    @PreAuthorize("@ss.hasPermi('education:videoUpload:remove')")
    @Log(title = "视频上传记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{uploadIds}")
    public AjaxResult remove(@PathVariable Long[] uploadIds)
    {
        return toAjax(eduVideoUploadRecordService.deleteEduVideoUploadRecordByUploadIds(uploadIds));
    }
}

