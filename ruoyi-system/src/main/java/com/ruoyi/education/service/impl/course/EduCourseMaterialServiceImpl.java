package com.ruoyi.education.service.impl.course;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduCourseMaterial;
import com.ruoyi.education.mapper.EduCourseMaterialMapper;
import com.ruoyi.education.service.course.IEduCourseMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EduCourseMaterialServiceImpl implements IEduCourseMaterialService
{
    @Autowired
    private EduCourseMaterialMapper eduCourseMaterialMapper;

    @Override
    public EduCourseMaterial selectEduCourseMaterialByMaterialId(Long materialId)
    {
        return eduCourseMaterialMapper.selectEduCourseMaterialByMaterialId(materialId);
    }

    @Override
    public List<EduCourseMaterial> selectEduCourseMaterialList(EduCourseMaterial eduCourseMaterial)
    {
        return eduCourseMaterialMapper.selectEduCourseMaterialList(eduCourseMaterial);
    }

    @Override
    public int insertEduCourseMaterial(EduCourseMaterial eduCourseMaterial)
    {
        if (StringUtils.isBlank(eduCourseMaterial.getStatus()))
        {
            eduCourseMaterial.setStatus(EduStatusConstants.MATERIAL_NORMAL);
        }
        if (StringUtils.isBlank(eduCourseMaterial.getIsFree()))
        {
            eduCourseMaterial.setIsFree(EduStatusConstants.NO);
        }
        if (eduCourseMaterial.getDownloadCount() == null)
        {
            eduCourseMaterial.setDownloadCount(0);
        }
        eduCourseMaterial.setCreateTime(DateUtils.getNowDate());
        return eduCourseMaterialMapper.insertEduCourseMaterial(eduCourseMaterial);
    }

    @Override
    public int updateEduCourseMaterial(EduCourseMaterial eduCourseMaterial)
    {
        eduCourseMaterial.setUpdateTime(DateUtils.getNowDate());
        return eduCourseMaterialMapper.updateEduCourseMaterial(eduCourseMaterial);
    }

    @Override
    public int increaseEduCourseMaterialDownloadCount(Long materialId)
    {
        return eduCourseMaterialMapper.increaseEduCourseMaterialDownloadCount(materialId);
    }

    @Override
    public int deleteEduCourseMaterialByMaterialIds(Long[] materialIds)
    {
        return eduCourseMaterialMapper.deleteEduCourseMaterialByMaterialIds(materialIds);
    }

    @Override
    public int deleteEduCourseMaterialByMaterialId(Long materialId)
    {
        return eduCourseMaterialMapper.deleteEduCourseMaterialByMaterialId(materialId);
    }
}


