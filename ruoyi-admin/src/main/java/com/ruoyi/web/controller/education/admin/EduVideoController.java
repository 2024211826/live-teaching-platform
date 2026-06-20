package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.domain.EduVideoUploadRecord;
import com.ruoyi.education.service.course.IEduVideoService;
import com.ruoyi.education.service.course.IEduVideoUploadRecordService;
import com.ruoyi.framework.config.ServerConfig;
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
import org.springframework.web.multipart.MultipartFile;

/**
 * 视频资源Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/video")
public class EduVideoController extends BaseController
{
    @Autowired
    private IEduVideoService eduVideoService;

    @Autowired
    private IEduVideoUploadRecordService eduVideoUploadRecordService;

    @Autowired
    private ServerConfig serverConfig;

    @PreAuthorize("@ss.hasPermi('education:video:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduVideo eduVideo)
    {
        startPage();
        List<EduVideo> list = eduVideoService.selectEduVideoList(eduVideo);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:video:query')")
    @GetMapping("/options")
    public AjaxResult options(EduVideo eduVideo)
    {
        return success(eduVideoService.selectEduVideoList(eduVideo));
    }

    @PreAuthorize("@ss.hasPermi('education:video:export')")
    @Log(title = "视频资源", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduVideo eduVideo)
    {
        List<EduVideo> list = eduVideoService.selectEduVideoList(eduVideo);
        ExcelUtil<EduVideo> util = new ExcelUtil<EduVideo>(EduVideo.class);
        util.exportExcel(response, list, "视频资源数据");
    }

    @PreAuthorize("@ss.hasPermi('education:video:query')")
    @GetMapping(value = "/{videoId}")
    public AjaxResult getInfo(@PathVariable Long videoId)
    {
        return success(eduVideoService.selectEduVideoByVideoId(videoId));
    }

    @PreAuthorize("@ss.hasPermi('education:video:query')")
    @GetMapping(value = "/{videoId}/stats")
    public AjaxResult stats(@PathVariable Long videoId)
    {
        return success(eduVideoService.selectEduVideoWatchSummary(videoId));
    }

    @PreAuthorize("@ss.hasPermi('education:video:add')")
    @Log(title = "视频资源", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduVideo eduVideo)
    {
        eduVideo.setCreateBy(getUsername());
        return toAjax(eduVideoService.insertEduVideo(eduVideo));
    }

    @PreAuthorize("@ss.hasPermi('education:video:upload')")
    @Log(title = "视频上传", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult upload(@RequestParam("file") MultipartFile file, EduVideo eduVideo) throws Exception
    {
        try
        {
            String fileName = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), file, MimeTypeUtils.VIDEO_EXTENSION);
            String url = serverConfig.getUrl() + fileName;
            EduVideo video = eduVideoService.createEduVideoFromUpload(eduVideo, file.getOriginalFilename(), fileName,
                    url, file.getSize(), FileUploadUtils.getExtension(file), getUsername());
            return success(video);
        }
        catch (Exception e)
        {
            EduVideoUploadRecord record = new EduVideoUploadRecord();
            record.setOriginalName(file.getOriginalFilename());
            record.setFileSize(file.getSize());
            record.setFileExt(FileUploadUtils.getExtension(file));
            record.setUploadStatus(EduStatusConstants.VIDEO_UPLOAD_FAILED);
            record.setFailReason(e.getMessage());
            record.setCreateBy(getUsername());
            eduVideoUploadRecordService.insertEduVideoUploadRecord(record);
            return error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('education:video:edit')")
    @Log(title = "视频资源", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduVideo eduVideo)
    {
        eduVideo.setUpdateBy(getUsername());
        return toAjax(eduVideoService.updateEduVideo(eduVideo));
    }

    @PreAuthorize("@ss.hasPermi('education:video:audit')")
    @Log(title = "视频审核", businessType = BusinessType.UPDATE)
    @PutMapping("/{videoId}/audit")
    public AjaxResult audit(@PathVariable Long videoId, @RequestBody EduVideo eduVideo)
    {
        return toAjax(eduVideoService.auditEduVideo(videoId, eduVideo.getStatus(), getUsername(), eduVideo.getAuditRemark()));
    }

    @PreAuthorize("@ss.hasPermi('education:video:remove')")
    @Log(title = "视频资源", businessType = BusinessType.DELETE)
    @DeleteMapping("/{videoIds}")
    public AjaxResult remove(@PathVariable Long[] videoIds)
    {
        return toAjax(eduVideoService.deleteEduVideoByVideoIds(videoIds));
    }
}

