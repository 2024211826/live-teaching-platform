package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.domain.vo.live.StreamAddressVO;
import com.ruoyi.education.service.live.IEduLiveRoomService;
import com.ruoyi.education.service.live.IEduLiveStreamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 直播间Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/liveRoom")
public class EduLiveRoomController extends BaseController
{
    @Autowired
    private IEduLiveRoomService eduLiveRoomService;

    @Autowired
    private IEduLiveStreamService eduLiveStreamService;

    /**
     * 查询直播间列表
     */
    @PreAuthorize("@ss.hasPermi('education:live:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduLiveRoom eduLiveRoom)
    {
        startPage();
        List<EduLiveRoom> list = eduLiveRoomService.selectEduLiveRoomList(eduLiveRoom);
        return getDataTable(list);
    }

    /**
     * 直播间下拉选项
     */
    @PreAuthorize("@ss.hasPermi('education:live:query')")
    @GetMapping("/options")
    public AjaxResult options()
    {
        return success(eduLiveRoomService.selectEduLiveRoomList(new EduLiveRoom()));
    }

    /**
     * 导出直播间列表
     */
    @PreAuthorize("@ss.hasPermi('education:live:export')")
    @Log(title = "直播间管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduLiveRoom eduLiveRoom)
    {
        List<EduLiveRoom> list = eduLiveRoomService.selectEduLiveRoomList(eduLiveRoom);
        ExcelUtil<EduLiveRoom> util = new ExcelUtil<EduLiveRoom>(EduLiveRoom.class);
        util.exportExcel(response, list, "直播间数据");
    }

    /**
     * 获取直播间详细信息
     */
    @PreAuthorize("@ss.hasPermi('education:live:query')")
    @GetMapping(value = "/{roomId}")
    public AjaxResult getInfo(@PathVariable Long roomId)
    {
        return success(eduLiveRoomService.selectEduLiveRoomByRoomId(roomId));
    }

    /**
     * 新增直播间
     */
    @PreAuthorize("@ss.hasPermi('education:live:add')")
    @Log(title = "直播间管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setCreateBy(getUsername());
        return toAjax(eduLiveRoomService.insertEduLiveRoom(eduLiveRoom));
    }

    /**
     * 修改直播间
     */
    @PreAuthorize("@ss.hasPermi('education:live:edit')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setUpdateBy(getUsername());
        return toAjax(eduLiveRoomService.updateEduLiveRoom(eduLiveRoom));
    }

    /**
     * 开始直播
     */
    @PreAuthorize("@ss.hasPermi('education:live:start')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{roomId}/start")
    public AjaxResult start(@PathVariable Long roomId)
    {
        return toAjax(eduLiveRoomService.startEduLiveRoom(roomId));
    }

    /**
     * 结束直播
     */
    @PreAuthorize("@ss.hasPermi('education:live:end')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{roomId}/end")
    public AjaxResult end(@PathVariable Long roomId)
    {
        return toAjax(eduLiveRoomService.endEduLiveRoom(roomId));
    }

    /**
     * 暂停直播
     */
    @PreAuthorize("@ss.hasPermi('education:live:pause')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{roomId}/pause")
    public AjaxResult pause(@PathVariable Long roomId)
    {
        return toAjax(eduLiveRoomService.pauseEduLiveRoom(roomId));
    }

    /**
     * 恢复直播
     */
    @PreAuthorize("@ss.hasPermi('education:live:resume')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{roomId}/resume")
    public AjaxResult resume(@PathVariable Long roomId)
    {
        return toAjax(eduLiveRoomService.resumeEduLiveRoom(roomId));
    }

    /**
     * 取消直播
     */
    @PreAuthorize("@ss.hasPermi('education:live:cancel')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PutMapping("/{roomId}/cancel")
    public AjaxResult cancel(@PathVariable Long roomId)
    {
        return toAjax(eduLiveRoomService.cancelEduLiveRoom(roomId));
    }

    /**
     * 人工修正直播观看数据
     */
    @PreAuthorize("@ss.hasPermi('education:live:edit')")
    @Log(title = "人工修正直播观看数据", businessType = BusinessType.UPDATE)
    @PutMapping("/viewer/correction")
    public AjaxResult correctViewer(@RequestBody EduLiveRoom eduLiveRoom)
    {
        eduLiveRoom.setUpdateBy(getUsername());
        return toAjax(eduLiveRoomService.correctEduLiveRoomViewer(eduLiveRoom));
    }

    /**
     * 生成推流/播放签名地址
     */
    @PreAuthorize("@ss.hasPermi('education:live:stream')")
    @Log(title = "直播间管理", businessType = BusinessType.UPDATE)
    @PostMapping("/{roomId}/stream")
    public AjaxResult stream(@PathVariable Long roomId,
            @RequestParam(required = false, defaultValue = "120") Integer expireMinutes,
            @RequestParam(required = false, defaultValue = "true") Boolean persist)
    {
        StreamAddressVO data = eduLiveStreamService.generateStreamAddress(roomId, expireMinutes, Boolean.TRUE.equals(persist));
        return success(data);
    }

    /**
     * 删除直播间
     */
    @PreAuthorize("@ss.hasPermi('education:live:remove')")
    @Log(title = "直播间管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roomIds}")
    public AjaxResult remove(@PathVariable Long[] roomIds)
    {
        return toAjax(eduLiveRoomService.deleteEduLiveRoomByRoomIds(roomIds));
    }
}

