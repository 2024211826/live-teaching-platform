package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduVideo;
import com.ruoyi.education.domain.vo.study.VideoWatchSummaryVO;
import org.apache.ibatis.annotations.Param;

/**
 * 视频资源Mapper接口
 *
 * @author ruoyi
 */
public interface EduVideoMapper
{
    public EduVideo selectEduVideoByVideoId(Long videoId);

    public List<EduVideo> selectEduVideoList(EduVideo eduVideo);

    public int insertEduVideo(EduVideo eduVideo);

    public int updateEduVideo(EduVideo eduVideo);

    public int auditEduVideo(@Param("videoId") Long videoId, @Param("status") String status,
            @Param("auditBy") String auditBy, @Param("auditRemark") String auditRemark);

    public int increaseEduVideoPlayCount(Long videoId);

    public int refreshEduVideoWatchSummary(Long videoId);

    public VideoWatchSummaryVO selectEduVideoWatchSummary(Long videoId);

    public int deleteEduVideoByVideoId(Long videoId);

    public int deleteEduVideoByVideoIds(Long[] videoIds);
}
