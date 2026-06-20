package com.ruoyi.web.controller.education.statistics;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.education.service.statistics.IEduStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教学统计Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/statistics")
public class EduStatisticsController extends BaseController
{
    @Autowired
    private IEduStatisticsService eduStatisticsService;

    @PreAuthorize("@ss.hasPermi('education:statistics:list')")
    @GetMapping("/overview")
    public AjaxResult overview()
    {
        return success(eduStatisticsService.selectOverview());
    }

    @PreAuthorize("@ss.hasPermi('education:statistics:list')")
    @GetMapping("/course")
    public AjaxResult course()
    {
        return success(eduStatisticsService.selectCourseStatistics());
    }

    @PreAuthorize("@ss.hasPermi('education:statistics:list')")
    @GetMapping("/live")
    public AjaxResult live()
    {
        return success(eduStatisticsService.selectLiveStatistics());
    }

    @PreAuthorize("@ss.hasPermi('education:statistics:list')")
    @GetMapping("/student")
    public AjaxResult student()
    {
        return success(eduStatisticsService.selectStudentStatistics());
    }

    @PreAuthorize("@ss.hasPermi('education:statistics:list')")
    @GetMapping("/teacher")
    public AjaxResult teacher()
    {
        return success(eduStatisticsService.selectTeacherStatistics());
    }
}

