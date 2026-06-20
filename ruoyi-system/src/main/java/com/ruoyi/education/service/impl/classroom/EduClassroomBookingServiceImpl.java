package com.ruoyi.education.service.impl.classroom;

import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduClassroomBooking;
import com.ruoyi.education.mapper.EduClassroomBookingMapper;
import com.ruoyi.education.service.classroom.IEduClassroomBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 教室预订Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduClassroomBookingServiceImpl implements IEduClassroomBookingService
{
    @Autowired
    private EduClassroomBookingMapper eduClassroomBookingMapper;

    @Override
    public EduClassroomBooking selectEduClassroomBookingByBookingId(Long bookingId)
    {
        return eduClassroomBookingMapper.selectEduClassroomBookingByBookingId(bookingId);
    }

    @Override
    public List<EduClassroomBooking> selectEduClassroomBookingList(EduClassroomBooking eduClassroomBooking)
    {
        return eduClassroomBookingMapper.selectEduClassroomBookingList(eduClassroomBooking);
    }

    @Override
    public boolean checkTimeConflict(EduClassroomBooking eduClassroomBooking)
    {
        validateTimeRange(eduClassroomBooking);
        return eduClassroomBookingMapper.countTimeConflict(eduClassroomBooking.getClassroomId(), eduClassroomBooking.getBookingDate(),
                eduClassroomBooking.getStartTime(), eduClassroomBooking.getEndTime(), eduClassroomBooking.getBookingId()) > 0;
    }

    @Override
    @Transactional
    public int insertEduClassroomBooking(EduClassroomBooking eduClassroomBooking)
    {
        eduClassroomBooking.setCreateTime(DateUtils.getNowDate());
        if (eduClassroomBooking.getStatus() == null)
        {
            eduClassroomBooking.setStatus(EduStatusConstants.CLASSROOM_BOOKING_NORMAL);
        }
        if (checkTimeConflict(eduClassroomBooking))
        {
            throw new ServiceException("该教室在所选时间段已有预订");
        }
        return eduClassroomBookingMapper.insertEduClassroomBooking(eduClassroomBooking);
    }

    @Override
    @Transactional
    public int updateEduClassroomBooking(EduClassroomBooking eduClassroomBooking)
    {
        eduClassroomBooking.setUpdateTime(DateUtils.getNowDate());
        if (!EduStatusConstants.CLASSROOM_BOOKING_CANCELLED.equals(eduClassroomBooking.getStatus())
                && checkTimeConflict(eduClassroomBooking))
        {
            throw new ServiceException("该教室在所选时间段已有预订");
        }
        return eduClassroomBookingMapper.updateEduClassroomBooking(eduClassroomBooking);
    }

    @Override
    public int cancelEduClassroomBooking(Long bookingId)
    {
        return eduClassroomBookingMapper.cancelEduClassroomBooking(bookingId);
    }

    @Override
    public int deleteEduClassroomBookingByBookingIds(Long[] bookingIds)
    {
        return eduClassroomBookingMapper.deleteEduClassroomBookingByBookingIds(bookingIds);
    }

    @Override
    public int deleteEduClassroomBookingByBookingId(Long bookingId)
    {
        return eduClassroomBookingMapper.deleteEduClassroomBookingByBookingId(bookingId);
    }

    private void validateTimeRange(EduClassroomBooking eduClassroomBooking)
    {
        if (eduClassroomBooking.getClassroomId() == null || eduClassroomBooking.getBookingDate() == null
                || eduClassroomBooking.getStartTime() == null || eduClassroomBooking.getEndTime() == null)
        {
            throw new ServiceException("教室、日期、开始时间和结束时间不能为空");
        }
        if (eduClassroomBooking.getStartTime().compareTo(eduClassroomBooking.getEndTime()) >= 0)
        {
            throw new ServiceException("结束时间必须晚于开始时间");
        }
    }
}


