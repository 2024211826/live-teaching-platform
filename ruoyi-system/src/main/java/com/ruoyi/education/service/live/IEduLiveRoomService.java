package com.ruoyi.education.service.live;

import java.util.List;
import com.ruoyi.education.domain.EduLiveRoom;

/**
 * 直播间Service接口
 *
 * @author ruoyi
 */
public interface IEduLiveRoomService
{
    public EduLiveRoom selectEduLiveRoomByRoomId(Long roomId);

    public List<EduLiveRoom> selectEduLiveRoomList(EduLiveRoom eduLiveRoom);

    public int insertEduLiveRoom(EduLiveRoom eduLiveRoom);

    public int updateEduLiveRoom(EduLiveRoom eduLiveRoom);

    public int startEduLiveRoom(Long roomId);

    public int endEduLiveRoom(Long roomId);

    public int pauseEduLiveRoom(Long roomId);

    public int resumeEduLiveRoom(Long roomId);

    public int cancelEduLiveRoom(Long roomId);

    public int correctEduLiveRoomViewer(EduLiveRoom eduLiveRoom);

    public int deleteEduLiveRoomByRoomIds(Long[] roomIds);

    public int deleteEduLiveRoomByRoomId(Long roomId);
}

