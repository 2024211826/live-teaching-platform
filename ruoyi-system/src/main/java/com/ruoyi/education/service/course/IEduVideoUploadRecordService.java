package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduVideoUploadRecord;

/**
 * 视频上传记录Service接口
 *
 * @author ruoyi
 */
public interface IEduVideoUploadRecordService
{
    public EduVideoUploadRecord selectEduVideoUploadRecordByUploadId(Long uploadId);

    public List<EduVideoUploadRecord> selectEduVideoUploadRecordList(EduVideoUploadRecord eduVideoUploadRecord);

    public int insertEduVideoUploadRecord(EduVideoUploadRecord eduVideoUploadRecord);

    public int deleteEduVideoUploadRecordByUploadIds(Long[] uploadIds);
}

