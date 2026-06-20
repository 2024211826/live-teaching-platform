package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduChapter;
import com.ruoyi.education.service.course.IEduChapterService;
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
 * 课程章节Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/chapter")
public class EduChapterController extends BaseController
{
    @Autowired
    private IEduChapterService eduChapterService;

    @PreAuthorize("@ss.hasPermi('education:chapter:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduChapter eduChapter)
    {
        startPage();
        List<EduChapter> list = eduChapterService.selectEduChapterList(eduChapter);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:query')")
    @GetMapping("/options")
    public AjaxResult options(EduChapter eduChapter)
    {
        return success(eduChapterService.selectEduChapterList(eduChapter));
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:export')")
    @Log(title = "课程章节", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduChapter eduChapter)
    {
        List<EduChapter> list = eduChapterService.selectEduChapterList(eduChapter);
        ExcelUtil<EduChapter> util = new ExcelUtil<EduChapter>(EduChapter.class);
        util.exportExcel(response, list, "课程章节数据");
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:query')")
    @GetMapping(value = "/{chapterId}")
    public AjaxResult getInfo(@PathVariable Long chapterId)
    {
        return success(eduChapterService.selectEduChapterByChapterId(chapterId));
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:add')")
    @Log(title = "课程章节", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduChapter eduChapter)
    {
        return toAjax(eduChapterService.insertEduChapter(eduChapter));
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:edit')")
    @Log(title = "课程章节", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduChapter eduChapter)
    {
        return toAjax(eduChapterService.updateEduChapter(eduChapter));
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:edit')")
    @Log(title = "课程章节排序", businessType = BusinessType.UPDATE)
    @PutMapping("/{chapterId}/sort/{chapterNo}")
    public AjaxResult sort(@PathVariable Long chapterId, @PathVariable Integer chapterNo)
    {
        return toAjax(eduChapterService.updateChapterNo(chapterId, chapterNo));
    }

    @PreAuthorize("@ss.hasPermi('education:chapter:remove')")
    @Log(title = "课程章节", businessType = BusinessType.DELETE)
    @DeleteMapping("/{chapterIds}")
    public AjaxResult remove(@PathVariable Long[] chapterIds)
    {
        return toAjax(eduChapterService.deleteEduChapterByChapterIds(chapterIds));
    }
}

