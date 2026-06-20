package com.ruoyi.education.domain.vo.course;

/**
 * 课程收藏状态
 *
 * @author ruoyi
 */
public class CourseFavoriteStatusVO
{
    /** 是否已收藏 */
    private Boolean favorited;

    /** 收藏人数 */
    private Integer favoriteCount;

    public CourseFavoriteStatusVO()
    {
    }

    public CourseFavoriteStatusVO(Boolean favorited, Integer favoriteCount)
    {
        this.favorited = favorited;
        this.favoriteCount = favoriteCount;
    }

    public Boolean getFavorited()
    {
        return favorited;
    }

    public void setFavorited(Boolean favorited)
    {
        this.favorited = favorited;
    }

    public Integer getFavoriteCount()
    {
        return favoriteCount;
    }

    public void setFavoriteCount(Integer favoriteCount)
    {
        this.favoriteCount = favoriteCount;
    }
}
