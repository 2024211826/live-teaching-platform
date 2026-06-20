package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.education.domain.EduCourse;
import com.ruoyi.education.domain.EduLiveRoom;
import com.ruoyi.education.service.portal.IEduPortalTeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教师端门户Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/teacher")
public class EduPortalTeacherController extends BaseController
{
    @Autowired
    private IEduPortalTeacherService eduPortalTeacherService;

    @GetMapping("/course/list")
    public TableDataInfo courseList(EduCourse eduCourse)
    {
        Long teacherId = eduPortalTeacherService.resolveCurrentTeacherId();
        startPage();
        return getDataTable(eduPortalTeacherService.selectTeacherCourseList(eduCourse, teacherId));
    }

    @GetMapping("/live/list")
    public TableDataInfo liveList(EduLiveRoom eduLiveRoom)
    {
        Long teacherId = eduPortalTeacherService.resolveCurrentTeacherId();
        startPage();
        return getDataTable(eduPortalTeacherService.selectTeacherLiveRoomList(eduLiveRoom, teacherId));
    }

    @GetMapping("/live/{roomId}")
    public AjaxResult liveInfo(@PathVariable Long roomId)
    {
        return success(eduPortalTeacherService.selectTeacherLiveRoom(roomId));
    }

    @PostMapping("/live")
    public AjaxResult addLive(@RequestBody EduLiveRoom eduLiveRoom)
    {
        return toAjax(eduPortalTeacherService.insertTeacherLiveRoom(eduLiveRoom));
    }

    @PutMapping("/live")
    public AjaxResult editLive(@RequestBody EduLiveRoom eduLiveRoom)
    {
        return toAjax(eduPortalTeacherService.updateTeacherLiveRoom(eduLiveRoom));
    }

    @DeleteMapping("/live/{roomId}")
    public AjaxResult removeLive(@PathVariable Long roomId)
    {
        return toAjax(eduPortalTeacherService.deleteTeacherLiveRoom(roomId));
    }

    @PutMapping("/live/{roomId}/start")
    public AjaxResult start(@PathVariable Long roomId)
    {
        return toAjax(eduPortalTeacherService.startTeacherLiveRoom(roomId));
    }

    @PutMapping("/live/{roomId}/pause")
    public AjaxResult pause(@PathVariable Long roomId)
    {
        return toAjax(eduPortalTeacherService.pauseTeacherLiveRoom(roomId));
    }

    @PutMapping("/live/{roomId}/resume")
    public AjaxResult resume(@PathVariable Long roomId)
    {
        return toAjax(eduPortalTeacherService.resumeTeacherLiveRoom(roomId));
    }

    @PutMapping("/live/{roomId}/end")
    public AjaxResult end(@PathVariable Long roomId)
    {
        return toAjax(eduPortalTeacherService.endTeacherLiveRoom(roomId));
    }

    @PostMapping("/live/{roomId}/stream")
    public AjaxResult stream(@PathVariable Long roomId,
            @RequestParam(required = false, defaultValue = "120") Integer expireMinutes,
            @RequestParam(required = false, defaultValue = "true") Boolean persist)
    {
        return success(eduPortalTeacherService.generateTeacherLiveStream(roomId, expireMinutes, persist));
    }
}

