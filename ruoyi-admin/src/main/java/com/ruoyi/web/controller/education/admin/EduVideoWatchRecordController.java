package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import com.ruoyi.education.service.course.IEduVideoWatchRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 视频播放记录Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/videoWatch")
public class EduVideoWatchRecordController extends BaseController
{
    @Autowired
    private IEduVideoWatchRecordService eduVideoWatchRecordService;

    @PreAuthorize("@ss.hasPermi('education:videoWatch:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduVideoWatchRecord eduVideoWatchRecord)
    {
        startPage();
        List<EduVideoWatchRecord> list = eduVideoWatchRecordService.selectEduVideoWatchRecordList(eduVideoWatchRecord);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:videoWatch:export')")
    @Log(title = "视频播放记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduVideoWatchRecord eduVideoWatchRecord)
    {
        List<EduVideoWatchRecord> list = eduVideoWatchRecordService.selectEduVideoWatchRecordList(eduVideoWatchRecord);
        ExcelUtil<EduVideoWatchRecord> util = new ExcelUtil<EduVideoWatchRecord>(EduVideoWatchRecord.class);
        util.exportExcel(response, list, "视频播放记录数据");
    }

    @PreAuthorize("@ss.hasPermi('education:videoWatch:query')")
    @GetMapping(value = "/{watchId}")
    public AjaxResult getInfo(@PathVariable Long watchId)
    {
        return success(eduVideoWatchRecordService.selectEduVideoWatchRecordByWatchId(watchId));
    }

    @PreAuthorize("@ss.hasPermi('education:videoWatch:remove')")
    @Log(title = "视频播放记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{watchIds}")
    public AjaxResult remove(@PathVariable Long[] watchIds)
    {
        return toAjax(eduVideoWatchRecordService.deleteEduVideoWatchRecordByWatchIds(watchIds));
    }
}

