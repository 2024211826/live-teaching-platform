package com.ruoyi.education.service.impl.course;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.domain.EduVideoUploadRecord;
import com.ruoyi.education.domain.vo.study.VideoWatchSummaryVO;
import com.ruoyi.education.mapper.EduVideoMapper;
import com.ruoyi.education.mapper.EduVideoUploadRecordMapper;
import com.ruoyi.education.service.course.IEduVideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 视频资源Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduVideoServiceImpl implements IEduVideoService
{
    @Autowired
    private EduVideoMapper eduVideoMapper;

    @Autowired
    private EduVideoUploadRecordMapper eduVideoUploadRecordMapper;

    @Override
    public EduVideo selectEduVideoByVideoId(Long videoId)
    {
        return eduVideoMapper.selectEduVideoByVideoId(videoId);
    }

    @Override
    public List<EduVideo> selectEduVideoList(EduVideo eduVideo)
    {
        return eduVideoMapper.selectEduVideoList(eduVideo);
    }

    @Override
    public VideoWatchSummaryVO selectEduVideoWatchSummary(Long videoId)
    {
        return eduVideoMapper.selectEduVideoWatchSummary(videoId);
    }

    @Override
    public int insertEduVideo(EduVideo eduVideo)
    {
        eduVideo.setCreateTime(DateUtils.getNowDate());
        if (StringUtils.isEmpty(eduVideo.getStatus()))
        {
            eduVideo.setStatus(EduStatusConstants.VIDEO_PENDING);
        }
        if (eduVideo.getPlayCount() == null)
        {
            eduVideo.setPlayCount(0);
        }
        if (eduVideo.getStudyCount() == null)
        {
            eduVideo.setStudyCount(0);
        }
        if (eduVideo.getTotalWatchDuration() == null)
        {
            eduVideo.setTotalWatchDuration(0);
        }
        return eduVideoMapper.insertEduVideo(eduVideo);
    }

    @Override
    public int updateEduVideo(EduVideo eduVideo)
    {
        eduVideo.setUpdateTime(DateUtils.getNowDate());
        return eduVideoMapper.updateEduVideo(eduVideo);
    }

    @Override
    public int auditEduVideo(Long videoId, String status, String auditBy, String auditRemark)
    {
        return eduVideoMapper.auditEduVideo(videoId, status, auditBy, auditRemark);
    }

    @Override
    @Transactional
    public EduVideo createEduVideoFromUpload(EduVideo eduVideo, String originalName, String fileName,
            String fileUrl, Long fileSize, String fileExt, String username)
    {
        if (StringUtils.isEmpty(eduVideo.getVideoName()))
        {
            eduVideo.setVideoName(originalName);
        }
        eduVideo.setOriginalName(originalName);
        eduVideo.setVideoUrl(fileUrl);
        eduVideo.setFileSize(fileSize);
        eduVideo.setFileExt(fileExt);
        eduVideo.setCreateBy(username);
        insertEduVideo(eduVideo);

        EduVideoUploadRecord record = new EduVideoUploadRecord();
        record.setVideoId(eduVideo.getVideoId());
        record.setOriginalName(originalName);
        record.setFileName(fileName);
        record.setFileUrl(fileUrl);
        record.setFileSize(fileSize);
        record.setFileExt(fileExt);
        record.setUploadStatus(EduStatusConstants.VIDEO_UPLOAD_SUCCESS);
        record.setCreateBy(username);
        record.setCreateTime(DateUtils.getNowDate());
        eduVideoUploadRecordMapper.insertEduVideoUploadRecord(record);
        return eduVideoMapper.selectEduVideoByVideoId(eduVideo.getVideoId());
    }

    @Override
    public int increaseEduVideoPlayCount(Long videoId)
    {
        return eduVideoMapper.increaseEduVideoPlayCount(videoId);
    }

    @Override
    public int refreshEduVideoWatchSummary(Long videoId)
    {
        return eduVideoMapper.refreshEduVideoWatchSummary(videoId);
    }

    @Override
    public int deleteEduVideoByVideoIds(Long[] videoIds)
    {
        return eduVideoMapper.deleteEduVideoByVideoIds(videoIds);
    }

    @Override
    public int deleteEduVideoByVideoId(Long videoId)
    {
        return eduVideoMapper.deleteEduVideoByVideoId(videoId);
    }
}


