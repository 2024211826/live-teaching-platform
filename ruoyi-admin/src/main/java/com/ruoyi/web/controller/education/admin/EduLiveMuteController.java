package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduLiveMute;
import com.ruoyi.education.service.live.IEduLiveMuteService;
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
 * 直播禁言Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/liveMute")
public class EduLiveMuteController extends BaseController
{
    @Autowired
    private IEduLiveMuteService eduLiveMuteService;

    @PreAuthorize("@ss.hasPermi('education:liveMute:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduLiveMute eduLiveMute)
    {
        startPage();
        List<EduLiveMute> list = eduLiveMuteService.selectEduLiveMuteList(eduLiveMute);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:liveMute:export')")
    @Log(title = "直播禁言", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduLiveMute eduLiveMute)
    {
        List<EduLiveMute> list = eduLiveMuteService.selectEduLiveMuteList(eduLiveMute);
        ExcelUtil<EduLiveMute> util = new ExcelUtil<EduLiveMute>(EduLiveMute.class);
        util.exportExcel(response, list, "直播禁言数据");
    }

    @PreAuthorize("@ss.hasPermi('education:liveMute:query')")
    @GetMapping(value = "/{muteId}")
    public AjaxResult getInfo(@PathVariable Long muteId)
    {
        return success(eduLiveMuteService.selectEduLiveMuteByMuteId(muteId));
    }

    @PreAuthorize("@ss.hasPermi('education:liveMute:add')")
    @Log(title = "直播禁言", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduLiveMute eduLiveMute)
    {
        eduLiveMute.setCreateBy(getUsername());
        return toAjax(eduLiveMuteService.insertEduLiveMute(eduLiveMute));
    }

    @PreAuthorize("@ss.hasPermi('education:liveMute:edit')")
    @Log(title = "直播禁言", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduLiveMute eduLiveMute)
    {
        eduLiveMute.setUpdateBy(getUsername());
        return toAjax(eduLiveMuteService.updateEduLiveMute(eduLiveMute));
    }

    @PreAuthorize("@ss.hasPermi('education:liveMute:edit')")
    @Log(title = "解除直播禁言", businessType = BusinessType.UPDATE)
    @PutMapping("/{muteId}/release")
    public AjaxResult release(@PathVariable Long muteId)
    {
        return toAjax(eduLiveMuteService.releaseEduLiveMute(muteId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('education:liveMute:remove')")
    @Log(title = "直播禁言", businessType = BusinessType.DELETE)
    @DeleteMapping("/{muteIds}")
    public AjaxResult remove(@PathVariable Long[] muteIds)
    {
        return toAjax(eduLiveMuteService.deleteEduLiveMuteByMuteIds(muteIds));
    }
}

