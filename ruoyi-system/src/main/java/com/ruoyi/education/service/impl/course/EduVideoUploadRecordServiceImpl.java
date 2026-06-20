package com.ruoyi.education.service.impl.course;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.domain.EduVideoUploadRecord;
import com.ruoyi.education.mapper.EduVideoUploadRecordMapper;
import com.ruoyi.education.service.course.IEduVideoUploadRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 视频上传记录Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduVideoUploadRecordServiceImpl implements IEduVideoUploadRecordService
{
    @Autowired
    private EduVideoUploadRecordMapper eduVideoUploadRecordMapper;

    @Override
    public EduVideoUploadRecord selectEduVideoUploadRecordByUploadId(Long uploadId)
    {
        return eduVideoUploadRecordMapper.selectEduVideoUploadRecordByUploadId(uploadId);
    }

    @Override
    public List<EduVideoUploadRecord> selectEduVideoUploadRecordList(EduVideoUploadRecord eduVideoUploadRecord)
    {
        return eduVideoUploadRecordMapper.selectEduVideoUploadRecordList(eduVideoUploadRecord);
    }

    @Override
    public int insertEduVideoUploadRecord(EduVideoUploadRecord eduVideoUploadRecord)
    {
        eduVideoUploadRecord.setCreateTime(DateUtils.getNowDate());
        return eduVideoUploadRecordMapper.insertEduVideoUploadRecord(eduVideoUploadRecord);
    }

    @Override
    public int deleteEduVideoUploadRecordByUploadIds(Long[] uploadIds)
    {
        return eduVideoUploadRecordMapper.deleteEduVideoUploadRecordByUploadIds(uploadIds);
    }
}


