package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduCourseComment;
import com.ruoyi.education.service.course.IEduCourseCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 课程评论Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/comment")
public class EduCourseCommentController extends BaseController
{
    @Autowired
    private IEduCourseCommentService eduCourseCommentService;

    @PreAuthorize("@ss.hasPermi('education:comment:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduCourseComment eduCourseComment)
    {
        startPage();
        List<EduCourseComment> list = eduCourseCommentService.selectEduCourseCommentList(eduCourseComment);
        return getDataTable(list);
    }

    @GetMapping("/tree")
    public AjaxResult tree(EduCourseComment eduCourseComment)
    {
        return success(eduCourseCommentService.selectEduCourseCommentTree(eduCourseComment));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:export')")
    @Log(title = "课程评论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduCourseComment eduCourseComment)
    {
        List<EduCourseComment> list = eduCourseCommentService.selectEduCourseCommentList(eduCourseComment);
        ExcelUtil<EduCourseComment> util = new ExcelUtil<EduCourseComment>(EduCourseComment.class);
        util.exportExcel(response, list, "课程评论数据");
    }

    @PreAuthorize("@ss.hasPermi('education:comment:query')")
    @GetMapping(value = "/{commentId}")
    public AjaxResult getInfo(@PathVariable Long commentId)
    {
        return success(eduCourseCommentService.selectEduCourseCommentByCommentId(commentId));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:add')")
    @Log(title = "课程评论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduCourseComment eduCourseComment)
    {
        return toAjax(eduCourseCommentService.insertEduCourseComment(eduCourseComment));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:edit')")
    @Log(title = "课程评论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduCourseComment eduCourseComment)
    {
        return toAjax(eduCourseCommentService.updateEduCourseComment(eduCourseComment));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:edit')")
    @Log(title = "评论点赞", businessType = BusinessType.UPDATE)
    @PutMapping("/{commentId}/like")
    public AjaxResult like(@PathVariable Long commentId)
    {
        return toAjax(eduCourseCommentService.updateLikeCount(commentId, 1));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:edit')")
    @Log(title = "取消点赞", businessType = BusinessType.UPDATE)
    @PutMapping("/{commentId}/unlike")
    public AjaxResult unlike(@PathVariable Long commentId)
    {
        return toAjax(eduCourseCommentService.updateLikeCount(commentId, -1));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:edit')")
    @Log(title = "隐藏评论", businessType = BusinessType.UPDATE)
    @PutMapping("/{commentId}/hide")
    public AjaxResult hide(@PathVariable Long commentId)
    {
        return toAjax(eduCourseCommentService.updateCommentStatus(commentId, EduStatusConstants.COMMENT_HIDDEN));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:edit')")
    @Log(title = "显示评论", businessType = BusinessType.UPDATE)
    @PutMapping("/{commentId}/show")
    public AjaxResult show(@PathVariable Long commentId)
    {
        return toAjax(eduCourseCommentService.updateCommentStatus(commentId, EduStatusConstants.COMMENT_NORMAL));
    }

    @PreAuthorize("@ss.hasPermi('education:comment:remove')")
    @Log(title = "课程评论", businessType = BusinessType.DELETE)
    @DeleteMapping("/{commentIds}")
    public AjaxResult remove(@PathVariable Long[] commentIds)
    {
        return toAjax(eduCourseCommentService.deleteEduCourseCommentByCommentIds(commentIds));
    }
}

