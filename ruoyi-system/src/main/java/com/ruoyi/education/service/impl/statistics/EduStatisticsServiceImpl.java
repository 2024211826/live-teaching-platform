package com.ruoyi.education.service.impl.statistics;

import java.util.List;
import com.ruoyi.education.domain.vo.statistics.CourseStatisticsVO;
import com.ruoyi.education.domain.vo.statistics.LiveStatisticsVO;
import com.ruoyi.education.domain.vo.statistics.StatisticsOverviewVO;
import com.ruoyi.education.domain.vo.statistics.StudentStatisticsVO;
import com.ruoyi.education.domain.vo.statistics.TeacherStatisticsVO;
import com.ruoyi.education.mapper.EduStatisticsMapper;
import com.ruoyi.education.service.statistics.IEduStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 教学统计Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduStatisticsServiceImpl implements IEduStatisticsService
{
    @Autowired
    private EduStatisticsMapper eduStatisticsMapper;

    @Override
    public StatisticsOverviewVO selectOverview()
    {
        return eduStatisticsMapper.selectOverview();
    }

    @Override
    public List<CourseStatisticsVO> selectCourseStatistics()
    {
        return eduStatisticsMapper.selectCourseStatistics();
    }

    @Override
    public List<LiveStatisticsVO> selectLiveStatistics()
    {
        return eduStatisticsMapper.selectLiveStatistics();
    }

    @Override
    public List<StudentStatisticsVO> selectStudentStatistics()
    {
        return eduStatisticsMapper.selectStudentStatistics();
    }

    @Override
    public List<TeacherStatisticsVO> selectTeacherStatistics()
    {
        return eduStatisticsMapper.selectTeacherStatistics();
    }
}


