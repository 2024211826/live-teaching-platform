package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduVideoUploadRecord;

/**
 * 视频上传记录Mapper接口
 *
 * @author ruoyi
 */
public interface EduVideoUploadRecordMapper
{
    public EduVideoUploadRecord selectEduVideoUploadRecordByUploadId(Long uploadId);

    public List<EduVideoUploadRecord> selectEduVideoUploadRecordList(EduVideoUploadRecord eduVideoUploadRecord);

    public int insertEduVideoUploadRecord(EduVideoUploadRecord eduVideoUploadRecord);

    public int deleteEduVideoUploadRecordByUploadIds(Long[] uploadIds);
}
