package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduLiveRoom;
import org.apache.ibatis.annotations.Param;

/**
 * 直播间Mapper接口
 *
 * @author ruoyi
 */
public interface EduLiveRoomMapper
{
    public EduLiveRoom selectEduLiveRoomByRoomId(Long roomId);

    public EduLiveRoom selectEduLiveRoomByRoomCode(String roomCode);

    public List<EduLiveRoom> selectEduLiveRoomList(EduLiveRoom eduLiveRoom);

    public int insertEduLiveRoom(EduLiveRoom eduLiveRoom);

    public int updateEduLiveRoom(EduLiveRoom eduLiveRoom);

    public int startEduLiveRoom(Long roomId);

    public int endEduLiveRoom(Long roomId);

    public int pauseEduLiveRoom(Long roomId);

    public int resumeEduLiveRoom(Long roomId);

    public int cancelEduLiveRoom(Long roomId);

    public int correctEduLiveRoomViewer(EduLiveRoom eduLiveRoom);

    public int incrementEduLiveRoomTotalViewer(Long roomId);

    public int syncEduLiveRoomPresence(@Param("roomId") Long roomId, @Param("onlineCount") Integer onlineCount,
            @Param("totalIncrement") Integer totalIncrement);

    public int deleteEduLiveRoomByRoomId(Long roomId);

    public int deleteEduLiveRoomByRoomIds(Long[] roomIds);
}
