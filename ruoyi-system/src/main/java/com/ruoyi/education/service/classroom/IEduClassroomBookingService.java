package com.ruoyi.education.service.classroom;

import java.util.List;
import com.ruoyi.education.domain.EduClassroomBooking;

/**
 * 教室预订Service接口
 *
 * @author ruoyi
 */
public interface IEduClassroomBookingService
{
    public EduClassroomBooking selectEduClassroomBookingByBookingId(Long bookingId);

    public List<EduClassroomBooking> selectEduClassroomBookingList(EduClassroomBooking eduClassroomBooking);

    public boolean checkTimeConflict(EduClassroomBooking eduClassroomBooking);

    public int insertEduClassroomBooking(EduClassroomBooking eduClassroomBooking);

    public int updateEduClassroomBooking(EduClassroomBooking eduClassroomBooking);

    public int cancelEduClassroomBooking(Long bookingId);

    public int deleteEduClassroomBookingByBookingIds(Long[] bookingIds);

    public int deleteEduClassroomBookingByBookingId(Long bookingId);
}

