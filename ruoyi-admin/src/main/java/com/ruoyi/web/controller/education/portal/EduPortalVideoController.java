package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import com.ruoyi.education.service.portal.IEduPortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生端视频点播Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/video")
public class EduPortalVideoController extends BaseController
{
    @Autowired
    private IEduPortalService eduPortalService;

    @GetMapping("/{videoId}/play")
    public AjaxResult play(@PathVariable Long videoId)
    {
        return success(eduPortalService.selectVideoPlayInfo(videoId));
    }

    @PostMapping("/{videoId}/progress")
    public AjaxResult progress(@PathVariable Long videoId, @RequestBody EduVideoWatchRecord eduVideoWatchRecord)
    {
        return toAjax(eduPortalService.saveVideoProgress(videoId, eduVideoWatchRecord, IpUtils.getIpAddr()));
    }
}

