package com.ruoyi.education.service.impl.course;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduCourseComment;
import com.ruoyi.education.mapper.EduCourseCommentMapper;
import com.ruoyi.education.service.course.IEduCourseCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 课程评论Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduCourseCommentServiceImpl implements IEduCourseCommentService
{
    @Autowired
    private EduCourseCommentMapper eduCourseCommentMapper;

    @Override
    public EduCourseComment selectEduCourseCommentByCommentId(Long commentId)
    {
        return eduCourseCommentMapper.selectEduCourseCommentByCommentId(commentId);
    }

    @Override
    public List<EduCourseComment> selectEduCourseCommentList(EduCourseComment eduCourseComment)
    {
        return eduCourseCommentMapper.selectEduCourseCommentList(eduCourseComment);
    }

    @Override
    public List<EduCourseComment> selectEduCourseCommentTree(EduCourseComment eduCourseComment)
    {
        List<EduCourseComment> list = eduCourseCommentMapper.selectEduCourseCommentList(eduCourseComment);
        Map<Long, EduCourseComment> commentMap = new LinkedHashMap<Long, EduCourseComment>();
        List<EduCourseComment> roots = new ArrayList<EduCourseComment>();
        for (EduCourseComment comment : list)
        {
            commentMap.put(comment.getCommentId(), comment);
        }
        for (EduCourseComment comment : list)
        {
            Long parentId = comment.getParentId();
            if (parentId != null && parentId.longValue() != 0L && commentMap.containsKey(parentId))
            {
                commentMap.get(parentId).getChildren().add(comment);
            }
            else
            {
                roots.add(comment);
            }
        }
        return roots;
    }

    @Override
    @Transactional
    public int insertEduCourseComment(EduCourseComment eduCourseComment)
    {
        eduCourseComment.setCreateTime(DateUtils.getNowDate());
        if (eduCourseComment.getParentId() == null)
        {
            eduCourseComment.setParentId(0L);
        }
        if (eduCourseComment.getRating() == null)
        {
            eduCourseComment.setRating(5);
        }
        if (eduCourseComment.getLikeCount() == null)
        {
            eduCourseComment.setLikeCount(0);
        }
        if (eduCourseComment.getReplyCount() == null)
        {
            eduCourseComment.setReplyCount(0);
        }
        if (eduCourseComment.getStatus() == null)
        {
            eduCourseComment.setStatus(EduStatusConstants.COMMENT_NORMAL);
        }
        int rows = eduCourseCommentMapper.insertEduCourseComment(eduCourseComment);
        if (eduCourseComment.getParentId() != null && eduCourseComment.getParentId().longValue() != 0L)
        {
            eduCourseCommentMapper.updateReplyCountByCommentId(eduCourseComment.getParentId());
        }
        return rows;
    }

    @Override
    public int updateEduCourseComment(EduCourseComment eduCourseComment)
    {
        eduCourseComment.setUpdateTime(DateUtils.getNowDate());
        return eduCourseCommentMapper.updateEduCourseComment(eduCourseComment);
    }

    @Override
    public int updateLikeCount(Long commentId, Integer delta)
    {
        return eduCourseCommentMapper.updateLikeCount(commentId, delta == null ? 1 : delta);
    }

    @Override
    public int updateCommentStatus(Long commentId, String status)
    {
        return eduCourseCommentMapper.updateCommentStatus(commentId, status);
    }

    @Override
    @Transactional
    public int deleteEduCourseCommentByCommentIds(Long[] commentIds)
    {
        int rows = 0;
        for (Long commentId : commentIds)
        {
            rows += deleteEduCourseCommentByCommentId(commentId);
        }
        return rows;
    }

    @Override
    @Transactional
    public int deleteEduCourseCommentByCommentId(Long commentId)
    {
        EduCourseComment comment = eduCourseCommentMapper.selectEduCourseCommentByCommentId(commentId);
        List<Long> ids = new ArrayList<Long>();
        collectChildIds(commentId, ids);
        ids.add(commentId);
        int rows = eduCourseCommentMapper.deleteEduCourseCommentByCommentIds(ids.toArray(new Long[0]));
        if (comment != null && comment.getParentId() != null && comment.getParentId().longValue() != 0L)
        {
            eduCourseCommentMapper.updateReplyCountByCommentId(comment.getParentId());
        }
        return rows;
    }

    private void collectChildIds(Long parentId, List<Long> ids)
    {
        List<Long> childIds = eduCourseCommentMapper.selectChildCommentIds(parentId);
        for (Long childId : childIds)
        {
            collectChildIds(childId, ids);
            ids.add(childId);
        }
    }
}


