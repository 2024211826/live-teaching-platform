package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduCourseFavorite;

/**
 * 课程收藏Mapper接口
 *
 * @author ruoyi
 */
public interface EduCourseFavoriteMapper
{
    public EduCourseFavorite selectEduCourseFavoriteByFavoriteId(Long favoriteId);

    public EduCourseFavorite selectEduCourseFavoriteByStudentCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    public List<EduCourseFavorite> selectEduCourseFavoriteList(EduCourseFavorite eduCourseFavorite);

    public int countCourseFavorite(Long courseId);

    public int insertEduCourseFavorite(EduCourseFavorite eduCourseFavorite);

    public int updateEduCourseFavorite(EduCourseFavorite eduCourseFavorite);

    public int deleteEduCourseFavoriteByFavoriteId(Long favoriteId);

    public int deleteEduCourseFavoriteByFavoriteIds(Long[] favoriteIds);

    public int deleteEduCourseFavoriteByStudentCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
}
