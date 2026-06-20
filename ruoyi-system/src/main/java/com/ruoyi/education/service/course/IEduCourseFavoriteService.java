package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduCourseFavorite;

/**
 * 课程收藏Service接口
 *
 * @author ruoyi
 */
public interface IEduCourseFavoriteService
{
    public EduCourseFavorite selectEduCourseFavoriteByFavoriteId(Long favoriteId);

    public EduCourseFavorite selectEduCourseFavoriteByStudentCourse(Long studentId, Long courseId);

    public List<EduCourseFavorite> selectEduCourseFavoriteList(EduCourseFavorite eduCourseFavorite);

    public int countCourseFavorite(Long courseId);

    public int insertEduCourseFavorite(EduCourseFavorite eduCourseFavorite);

    public int updateEduCourseFavorite(EduCourseFavorite eduCourseFavorite);

    public int deleteEduCourseFavoriteByStudentCourse(Long studentId, Long courseId);

    public int deleteEduCourseFavoriteByFavoriteIds(Long[] favoriteIds);

    public int deleteEduCourseFavoriteByFavoriteId(Long favoriteId);
}

