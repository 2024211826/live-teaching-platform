package com.ruoyi.education.service.statistics;

import java.util.List;
import com.ruoyi.education.domain.vo.statistics.CourseStatisticsVO;
import com.ruoyi.education.domain.vo.statistics.LiveStatisticsVO;
import com.ruoyi.education.domain.vo.statistics.StatisticsOverviewVO;
import com.ruoyi.education.domain.vo.statistics.StudentStatisticsVO;
import com.ruoyi.education.domain.vo.statistics.TeacherStatisticsVO;

/**
 * 教学统计Service接口
 *
 * @author ruoyi
 */
public interface IEduStatisticsService
{
    public StatisticsOverviewVO selectOverview();

    public List<CourseStatisticsVO> selectCourseStatistics();

    public List<LiveStatisticsVO> selectLiveStatistics();

    public List<StudentStatisticsVO> selectStudentStatistics();

    public List<TeacherStatisticsVO> selectTeacherStatistics();
}

