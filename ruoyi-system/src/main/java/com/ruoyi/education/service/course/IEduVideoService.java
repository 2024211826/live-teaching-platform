package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.domain.vo.study.VideoWatchSummaryVO;

/**
 * 视频资源Service接口
 *
 * @author ruoyi
 */
public interface IEduVideoService
{
    public EduVideo selectEduVideoByVideoId(Long videoId);

    public List<EduVideo> selectEduVideoList(EduVideo eduVideo);

    public VideoWatchSummaryVO selectEduVideoWatchSummary(Long videoId);

    public int insertEduVideo(EduVideo eduVideo);

    public int updateEduVideo(EduVideo eduVideo);

    public int auditEduVideo(Long videoId, String status, String auditBy, String auditRemark);

    public EduVideo createEduVideoFromUpload(EduVideo eduVideo, String originalName, String fileName,
            String fileUrl, Long fileSize, String fileExt, String username);

    public int increaseEduVideoPlayCount(Long videoId);

    public int refreshEduVideoWatchSummary(Long videoId);

    public int deleteEduVideoByVideoIds(Long[] videoIds);

    public int deleteEduVideoByVideoId(Long videoId);
}

