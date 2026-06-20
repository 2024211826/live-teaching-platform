package com.ruoyi.education.service.impl.course;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.domain.EduCourseFavorite;
import com.ruoyi.education.mapper.EduCourseFavoriteMapper;
import com.ruoyi.education.service.course.IEduCourseFavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 课程收藏Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduCourseFavoriteServiceImpl implements IEduCourseFavoriteService
{
    @Autowired
    private EduCourseFavoriteMapper eduCourseFavoriteMapper;

    @Override
    public EduCourseFavorite selectEduCourseFavoriteByFavoriteId(Long favoriteId)
    {
        return eduCourseFavoriteMapper.selectEduCourseFavoriteByFavoriteId(favoriteId);
    }

    @Override
    public EduCourseFavorite selectEduCourseFavoriteByStudentCourse(Long studentId, Long courseId)
    {
        return eduCourseFavoriteMapper.selectEduCourseFavoriteByStudentCourse(studentId, courseId);
    }

    @Override
    public List<EduCourseFavorite> selectEduCourseFavoriteList(EduCourseFavorite eduCourseFavorite)
    {
        return eduCourseFavoriteMapper.selectEduCourseFavoriteList(eduCourseFavorite);
    }

    @Override
    public int countCourseFavorite(Long courseId)
    {
        return eduCourseFavoriteMapper.countCourseFavorite(courseId);
    }

    @Override
    public int insertEduCourseFavorite(EduCourseFavorite eduCourseFavorite)
    {
        EduCourseFavorite oldFavorite = eduCourseFavoriteMapper.selectEduCourseFavoriteByStudentCourse(eduCourseFavorite.getStudentId(), eduCourseFavorite.getCourseId());
        if (oldFavorite != null)
        {
            return 1;
        }
        eduCourseFavorite.setCreateTime(DateUtils.getNowDate());
        return eduCourseFavoriteMapper.insertEduCourseFavorite(eduCourseFavorite);
    }

    @Override
    public int updateEduCourseFavorite(EduCourseFavorite eduCourseFavorite)
    {
        return eduCourseFavoriteMapper.updateEduCourseFavorite(eduCourseFavorite);
    }

    @Override
    public int deleteEduCourseFavoriteByStudentCourse(Long studentId, Long courseId)
    {
        return eduCourseFavoriteMapper.deleteEduCourseFavoriteByStudentCourse(studentId, courseId);
    }

    @Override
    public int deleteEduCourseFavoriteByFavoriteIds(Long[] favoriteIds)
    {
        return eduCourseFavoriteMapper.deleteEduCourseFavoriteByFavoriteIds(favoriteIds);
    }

    @Override
    public int deleteEduCourseFavoriteByFavoriteId(Long favoriteId)
    {
        return eduCourseFavoriteMapper.deleteEduCourseFavoriteByFavoriteId(favoriteId);
    }
}


