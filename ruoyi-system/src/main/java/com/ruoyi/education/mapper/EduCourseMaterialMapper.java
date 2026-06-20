package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduCourseMaterial;

public interface EduCourseMaterialMapper
{
    public EduCourseMaterial selectEduCourseMaterialByMaterialId(Long materialId);
    public List<EduCourseMaterial> selectEduCourseMaterialList(EduCourseMaterial eduCourseMaterial);
    public int insertEduCourseMaterial(EduCourseMaterial eduCourseMaterial);
    public int updateEduCourseMaterial(EduCourseMaterial eduCourseMaterial);
    public int increaseEduCourseMaterialDownloadCount(Long materialId);
    public int deleteEduCourseMaterialByMaterialId(Long materialId);
    public int deleteEduCourseMaterialByMaterialIds(Long[] materialIds);
}
