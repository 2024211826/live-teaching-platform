package com.ruoyi.education.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduCourseComment;

/**
 * 课程评论Mapper接口
 *
 * @author ruoyi
 */
public interface EduCourseCommentMapper
{
    public EduCourseComment selectEduCourseCommentByCommentId(Long commentId);

    public List<EduCourseComment> selectEduCourseCommentList(EduCourseComment eduCourseComment);

    public List<Long> selectChildCommentIds(Long parentId);

    public int insertEduCourseComment(EduCourseComment eduCourseComment);

    public int updateEduCourseComment(EduCourseComment eduCourseComment);

    public int updateReplyCountByCommentId(Long commentId);

    public int updateLikeCount(@Param("commentId") Long commentId, @Param("delta") Integer delta);

    public int updateCommentStatus(@Param("commentId") Long commentId, @Param("status") String status);

    public int deleteEduCourseCommentByCommentId(Long commentId);

    public int deleteEduCourseCommentByCommentIds(Long[] commentIds);
}
