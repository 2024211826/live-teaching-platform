package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduVideoWatchRecord;
import org.apache.ibatis.annotations.Param;

/**
 * 视频播放记录Mapper接口
 *
 * @author ruoyi
 */
public interface EduVideoWatchRecordMapper
{
    public EduVideoWatchRecord selectEduVideoWatchRecordByWatchId(Long watchId);

    public EduVideoWatchRecord selectEduVideoWatchRecordByBiz(@Param("videoId") Long videoId,
            @Param("lessonId") Long lessonId, @Param("studentId") Long studentId, @Param("userId") Long userId);

    public List<EduVideoWatchRecord> selectEduVideoWatchRecordList(EduVideoWatchRecord eduVideoWatchRecord);

    public List<Long> selectVideoIdsByWatchIds(Long[] watchIds);

    public int insertEduVideoWatchRecord(EduVideoWatchRecord eduVideoWatchRecord);

    public int updateEduVideoWatchRecord(EduVideoWatchRecord eduVideoWatchRecord);

    public int deleteEduVideoWatchRecordByWatchIds(Long[] watchIds);
}
