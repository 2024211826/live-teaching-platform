package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.domain.EduClassroomBooking;
import com.ruoyi.education.service.classroom.IEduClassroomBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教室预订Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/booking")
public class EduClassroomBookingController extends BaseController
{
    @Autowired
    private IEduClassroomBookingService eduClassroomBookingService;

    @PreAuthorize("@ss.hasPermi('education:booking:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduClassroomBooking eduClassroomBooking)
    {
        startPage();
        List<EduClassroomBooking> list = eduClassroomBookingService.selectEduClassroomBookingList(eduClassroomBooking);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('education:booking:export')")
    @Log(title = "教室预订", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduClassroomBooking eduClassroomBooking)
    {
        List<EduClassroomBooking> list = eduClassroomBookingService.selectEduClassroomBookingList(eduClassroomBooking);
        ExcelUtil<EduClassroomBooking> util = new ExcelUtil<EduClassroomBooking>(EduClassroomBooking.class);
        util.exportExcel(response, list, "教室预订数据");
    }

    @PreAuthorize("@ss.hasPermi('education:booking:query')")
    @GetMapping(value = "/{bookingId}")
    public AjaxResult getInfo(@PathVariable Long bookingId)
    {
        return success(eduClassroomBookingService.selectEduClassroomBookingByBookingId(bookingId));
    }

    @PostMapping("/conflict/check")
    public AjaxResult checkConflict(@RequestBody EduClassroomBooking eduClassroomBooking)
    {
        return success(eduClassroomBookingService.checkTimeConflict(eduClassroomBooking));
    }

    @PreAuthorize("@ss.hasPermi('education:booking:add')")
    @Log(title = "教室预订", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduClassroomBooking eduClassroomBooking)
    {
        eduClassroomBooking.setCreateBy(getUsername());
        return toAjax(eduClassroomBookingService.insertEduClassroomBooking(eduClassroomBooking));
    }

    @PreAuthorize("@ss.hasPermi('education:booking:edit')")
    @Log(title = "教室预订", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduClassroomBooking eduClassroomBooking)
    {
        return toAjax(eduClassroomBookingService.updateEduClassroomBooking(eduClassroomBooking));
    }

    @PreAuthorize("@ss.hasPermi('education:booking:edit')")
    @Log(title = "取消教室预订", businessType = BusinessType.UPDATE)
    @PutMapping("/{bookingId}/cancel")
    public AjaxResult cancel(@PathVariable Long bookingId)
    {
        return toAjax(eduClassroomBookingService.cancelEduClassroomBooking(bookingId));
    }

    @PreAuthorize("@ss.hasPermi('education:booking:remove')")
    @Log(title = "教室预订", businessType = BusinessType.DELETE)
    @DeleteMapping("/{bookingIds}")
    public AjaxResult remove(@PathVariable Long[] bookingIds)
    {
        return toAjax(eduClassroomBookingService.deleteEduClassroomBookingByBookingIds(bookingIds));
    }
}

