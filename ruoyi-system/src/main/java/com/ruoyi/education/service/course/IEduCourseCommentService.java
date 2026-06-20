package com.ruoyi.education.service.course;

import java.util.List;
import com.ruoyi.education.domain.EduCourseComment;

/**
 * 课程评论Service接口
 *
 * @author ruoyi
 */
public interface IEduCourseCommentService
{
    public EduCourseComment selectEduCourseCommentByCommentId(Long commentId);

    public List<EduCourseComment> selectEduCourseCommentList(EduCourseComment eduCourseComment);

    public List<EduCourseComment> selectEduCourseCommentTree(EduCourseComment eduCourseComment);

    public int insertEduCourseComment(EduCourseComment eduCourseComment);

    public int updateEduCourseComment(EduCourseComment eduCourseComment);

    public int updateLikeCount(Long commentId, Integer delta);

    public int updateCommentStatus(Long commentId, String status);

    public int deleteEduCourseCommentByCommentIds(Long[] commentIds);

    public int deleteEduCourseCommentByCommentId(Long commentId);
}

