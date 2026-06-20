package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduLiveReplay;
import com.ruoyi.education.service.live.IEduLiveReplayService;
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
 * 直播回放Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/replay")
public class EduLiveReplayController extends BaseController
{
    @Autowired
    private IEduLiveReplayService eduLiveReplayService;

    @PreAuthorize("@ss.hasPermi('education:replay:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduLiveReplay eduLiveReplay)
    {
        startPage();
        List<EduLiveReplay> list = eduLiveReplayService.selectEduLiveReplayList(eduLiveReplay);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:replay:export')")
    @Log(title = "直播回放", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduLiveReplay eduLiveReplay)
    {
        List<EduLiveReplay> list = eduLiveReplayService.selectEduLiveReplayList(eduLiveReplay);
        ExcelUtil<EduLiveReplay> util = new ExcelUtil<EduLiveReplay>(EduLiveReplay.class);
        util.exportExcel(response, list, "直播回放数据");
    }

    @PreAuthorize("@ss.hasPermi('education:replay:query')")
    @GetMapping(value = "/{replayId}")
    public AjaxResult getInfo(@PathVariable Long replayId)
    {
        return success(eduLiveReplayService.selectEduLiveReplayByReplayId(replayId));
    }

    @PreAuthorize("@ss.hasPermi('education:replay:add')")
    @Log(title = "直播回放", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduLiveReplay eduLiveReplay)
    {
        eduLiveReplay.setCreateBy(getUsername());
        return toAjax(eduLiveReplayService.insertEduLiveReplay(eduLiveReplay));
    }

    @PreAuthorize("@ss.hasPermi('education:replay:edit')")
    @Log(title = "直播回放", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduLiveReplay eduLiveReplay)
    {
        eduLiveReplay.setUpdateBy(getUsername());
        return toAjax(eduLiveReplayService.updateEduLiveReplay(eduLiveReplay));
    }

    @PreAuthorize("@ss.hasPermi('education:replay:edit')")
    @Log(title = "发布回放", businessType = BusinessType.UPDATE)
    @PutMapping("/{replayId}/publish")
    public AjaxResult publish(@PathVariable Long replayId)
    {
        return toAjax(eduLiveReplayService.publishEduLiveReplay(replayId));
    }

    @PreAuthorize("@ss.hasPermi('education:replay:edit')")
    @Log(title = "下架回放", businessType = BusinessType.UPDATE)
    @PutMapping("/{replayId}/offline")
    public AjaxResult offline(@PathVariable Long replayId)
    {
        return toAjax(eduLiveReplayService.offlineEduLiveReplay(replayId));
    }

    @PreAuthorize("@ss.hasPermi('education:replay:remove')")
    @Log(title = "直播回放", businessType = BusinessType.DELETE)
    @DeleteMapping("/{replayIds}")
    public AjaxResult remove(@PathVariable Long[] replayIds)
    {
        return toAjax(eduLiveReplayService.deleteEduLiveReplayByReplayIds(replayIds));
    }
}

