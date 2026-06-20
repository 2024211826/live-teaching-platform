package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.education.domain.EduLiveChatMessage;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.service.user.IEduCurrentUserService;
import com.ruoyi.education.service.live.IEduLiveChatMessageService;
import com.ruoyi.education.service.live.IEduLiveRoomService;
import com.ruoyi.education.service.portal.IEduPortalService;
import com.ruoyi.web.controller.education.live.websocket.LiveSocketSessionManager;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生端直播Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/live")
public class EduPortalLiveController extends BaseController
{
    @Autowired
    private IEduLiveRoomService eduLiveRoomService;

    @Autowired
    private IEduPortalService eduPortalService;

    @Autowired
    private IEduCurrentUserService eduCurrentUserService;

    @Autowired
    private IEduLiveChatMessageService eduLiveChatMessageService;

    @Autowired
    private LiveSocketSessionManager liveSocketSessionManager;

    @Anonymous
    @GetMapping("/list")
    public TableDataInfo list(EduLiveRoom eduLiveRoom)
    {
        startPage();
        List<EduLiveRoom> list = eduLiveRoomService.selectEduLiveRoomList(eduLiveRoom);
        list.forEach(this::safeRoom);
        return getDataTable(list);
    }

    @Anonymous
    @GetMapping("/{roomId}")
    public AjaxResult getInfo(@PathVariable Long roomId)
    {
        EduLiveRoom room = eduLiveRoomService.selectEduLiveRoomByRoomId(roomId);
        if (room == null)
        {
            return error("直播间不存在");
        }
        return success(safeRoom(room));
    }

    @Anonymous
    @GetMapping("/{roomId}/messages")
    public AjaxResult messages(@PathVariable Long roomId, @RequestParam(required = false, defaultValue = "50") Integer limit)
    {
        List<EduLiveChatMessage> list = eduLiveChatMessageService.selectVisibleEduLiveChatMessageList(roomId, limit);
        return success(list);
    }

    @Anonymous
    @GetMapping("/{roomId}/online")
    public AjaxResult online(@PathVariable Long roomId)
    {
        return success(liveSocketSessionManager.getOnlineInfo(roomId));
    }

    @GetMapping("/{roomId}/play")
    public AjaxResult play(@PathVariable Long roomId, @RequestParam(required = false) String password)
    {
        return success(eduPortalService.selectLivePlayInfo(roomId, password));
    }

    @PostMapping("/{roomId}/enter")
    public AjaxResult enter(@PathVariable Long roomId, @RequestParam(required = false) String password,
            @RequestParam(required = false, defaultValue = "pc") String deviceType)
    {
        return success(eduPortalService.enterLiveRoom(roomId, password, deviceType, IpUtils.getIpAddr()));
    }

    @PostMapping("/{roomId}/leave")
    public AjaxResult leave(@PathVariable Long roomId, @RequestParam(required = false) Long recordId,
            @RequestParam(required = false, defaultValue = "false") Boolean auto)
    {
        if (Boolean.TRUE.equals(auto) && liveSocketSessionManager.hasActiveStudentConnection(roomId,
                eduCurrentUserService.resolveStudentId(), eduCurrentUserService.getCurrentUserId()))
        {
            return success();
        }
        return success(eduPortalService.leaveLiveRoom(roomId, recordId));
    }

    private EduLiveRoom safeRoom(EduLiveRoom room)
    {
        room.setPushUrl(null);
        room.setPlayUrl(null);
        room.setPassword(null);
        return room;
    }
}

