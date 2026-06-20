package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduLiveRecord;
import com.ruoyi.education.service.live.IEduLiveRecordService;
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
 * 直播记录Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/liveRecord")
public class EduLiveRecordController extends BaseController
{
    @Autowired
    private IEduLiveRecordService eduLiveRecordService;

    @PreAuthorize("@ss.hasPermi('education:liveRecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduLiveRecord eduLiveRecord)
    {
        startPage();
        List<EduLiveRecord> list = eduLiveRecordService.selectEduLiveRecordList(eduLiveRecord);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:liveRecord:export')")
    @Log(title = "直播记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduLiveRecord eduLiveRecord)
    {
        List<EduLiveRecord> list = eduLiveRecordService.selectEduLiveRecordList(eduLiveRecord);
        ExcelUtil<EduLiveRecord> util = new ExcelUtil<EduLiveRecord>(EduLiveRecord.class);
        util.exportExcel(response, list, "直播记录数据");
    }

    @PreAuthorize("@ss.hasPermi('education:liveRecord:query')")
    @GetMapping(value = "/{recordId}")
    public AjaxResult getInfo(@PathVariable Long recordId)
    {
        return success(eduLiveRecordService.selectEduLiveRecordByRecordId(recordId));
    }

    @GetMapping("/room/{roomId}/summary")
    public AjaxResult roomSummary(@PathVariable Long roomId)
    {
        return success(eduLiveRecordService.selectLiveRoomWatchSummary(roomId));
    }

    @PreAuthorize("@ss.hasPermi('education:liveRecord:add')")
    @Log(title = "直播记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduLiveRecord eduLiveRecord)
    {
        return toAjax(eduLiveRecordService.insertEduLiveRecord(eduLiveRecord));
    }

    @PreAuthorize("@ss.hasPermi('education:liveRecord:edit')")
    @Log(title = "直播记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduLiveRecord eduLiveRecord)
    {
        return toAjax(eduLiveRecordService.updateEduLiveRecord(eduLiveRecord));
    }

    @PreAuthorize("@ss.hasPermi('education:liveRecord:edit')")
    @Log(title = "离开直播", businessType = BusinessType.UPDATE)
    @PutMapping("/{recordId}/leave")
    public AjaxResult leave(@PathVariable Long recordId)
    {
        return toAjax(eduLiveRecordService.leaveEduLiveRecord(recordId));
    }

    @PreAuthorize("@ss.hasPermi('education:liveRecord:remove')")
    @Log(title = "直播记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recordIds}")
    public AjaxResult remove(@PathVariable Long[] recordIds)
    {
        return toAjax(eduLiveRecordService.deleteEduLiveRecordByRecordIds(recordIds));
    }
}

