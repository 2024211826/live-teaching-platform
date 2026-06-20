package com.ruoyi.education.mapper;

import java.util.Date;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.education.domain.EduClassroomBooking;

/**
 * 教室预订Mapper接口
 *
 * @author ruoyi
 */
public interface EduClassroomBookingMapper
{
    public EduClassroomBooking selectEduClassroomBookingByBookingId(Long bookingId);

    public List<EduClassroomBooking> selectEduClassroomBookingList(EduClassroomBooking eduClassroomBooking);

    public int countTimeConflict(@Param("classroomId") Long classroomId, @Param("bookingDate") Date bookingDate,
            @Param("startTime") String startTime, @Param("endTime") String endTime, @Param("bookingId") Long bookingId);

    public int insertEduClassroomBooking(EduClassroomBooking eduClassroomBooking);

    public int updateEduClassroomBooking(EduClassroomBooking eduClassroomBooking);

    public int cancelEduClassroomBooking(Long bookingId);

    public int deleteEduClassroomBookingByBookingId(Long bookingId);

    public int deleteEduClassroomBookingByBookingIds(Long[] bookingIds);
}
