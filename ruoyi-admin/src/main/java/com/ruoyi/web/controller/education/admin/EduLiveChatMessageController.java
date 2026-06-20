package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduLiveChatMessage;
import com.ruoyi.education.service.live.IEduLiveChatMessageService;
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
 * 直播聊天消息Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/liveChat")
public class EduLiveChatMessageController extends BaseController
{
    @Autowired
    private IEduLiveChatMessageService eduLiveChatMessageService;

    @PreAuthorize("@ss.hasPermi('education:liveChat:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduLiveChatMessage eduLiveChatMessage)
    {
        startPage();
        List<EduLiveChatMessage> list = eduLiveChatMessageService.selectEduLiveChatMessageList(eduLiveChatMessage);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:liveChat:export')")
    @Log(title = "直播聊天消息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduLiveChatMessage eduLiveChatMessage)
    {
        List<EduLiveChatMessage> list = eduLiveChatMessageService.selectEduLiveChatMessageList(eduLiveChatMessage);
        ExcelUtil<EduLiveChatMessage> util = new ExcelUtil<EduLiveChatMessage>(EduLiveChatMessage.class);
        util.exportExcel(response, list, "直播聊天消息数据");
    }

    @PreAuthorize("@ss.hasPermi('education:liveChat:query')")
    @GetMapping(value = "/{messageId}")
    public AjaxResult getInfo(@PathVariable Long messageId)
    {
        return success(eduLiveChatMessageService.selectEduLiveChatMessageByMessageId(messageId));
    }

    @PreAuthorize("@ss.hasPermi('education:liveChat:edit')")
    @Log(title = "直播消息隐藏", businessType = BusinessType.UPDATE)
    @PutMapping("/{messageId}/hide")
    public AjaxResult hide(@PathVariable Long messageId)
    {
        return toAjax(eduLiveChatMessageService.hideEduLiveChatMessage(messageId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('education:liveChat:edit')")
    @Log(title = "直播消息显示", businessType = BusinessType.UPDATE)
    @PutMapping("/{messageId}/show")
    public AjaxResult show(@PathVariable Long messageId)
    {
        return toAjax(eduLiveChatMessageService.showEduLiveChatMessage(messageId, getUsername()));
    }

    @PreAuthorize("@ss.hasPermi('education:liveChat:edit')")
    @Log(title = "直播聊天消息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduLiveChatMessage eduLiveChatMessage)
    {
        eduLiveChatMessage.setUpdateBy(getUsername());
        return toAjax(eduLiveChatMessageService.updateEduLiveChatMessage(eduLiveChatMessage));
    }

    @PreAuthorize("@ss.hasPermi('education:liveChat:remove')")
    @Log(title = "直播聊天消息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{messageIds}")
    public AjaxResult remove(@PathVariable Long[] messageIds)
    {
        return toAjax(eduLiveChatMessageService.deleteEduLiveChatMessageByMessageIds(messageIds));
    }
}

