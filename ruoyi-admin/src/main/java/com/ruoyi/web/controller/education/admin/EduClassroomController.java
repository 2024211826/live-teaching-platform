package com.ruoyi.web.controller.education.admin;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduClassroom;
import com.ruoyi.education.service.classroom.IEduClassroomService;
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
 * 教室Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/classroom")
public class EduClassroomController extends BaseController
{
    @Autowired
    private IEduClassroomService eduClassroomService;

    /**
     * 查询教室列表
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduClassroom eduClassroom)
    {
        startPage();
        List<EduClassroom> list = eduClassroomService.selectEduClassroomList(eduClassroom);
        return getDataTable(list);
    }

    /**
     * 教室下拉选项
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:query')")
    @GetMapping("/options")
    public AjaxResult options()
    {
        EduClassroom query = new EduClassroom();
        query.setStatus(EduStatusConstants.CLASSROOM_NORMAL);
        return success(eduClassroomService.selectEduClassroomList(query));
    }

    /**
     * 导出教室列表
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:export')")
    @Log(title = "教室管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduClassroom eduClassroom)
    {
        List<EduClassroom> list = eduClassroomService.selectEduClassroomList(eduClassroom);
        ExcelUtil<EduClassroom> util = new ExcelUtil<EduClassroom>(EduClassroom.class);
        util.exportExcel(response, list, "教室数据");
    }

    /**
     * 获取教室详细信息
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:query')")
    @GetMapping(value = "/{classroomId}")
    public AjaxResult getInfo(@PathVariable Long classroomId)
    {
        return success(eduClassroomService.selectEduClassroomByClassroomId(classroomId));
    }

    /**
     * 新增教室
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:add')")
    @Log(title = "教室管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduClassroom eduClassroom)
    {
        eduClassroom.setCreateBy(getUsername());
        return toAjax(eduClassroomService.insertEduClassroom(eduClassroom));
    }

    /**
     * 修改教室
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:edit')")
    @Log(title = "教室管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduClassroom eduClassroom)
    {
        eduClassroom.setUpdateBy(getUsername());
        return toAjax(eduClassroomService.updateEduClassroom(eduClassroom));
    }

    /**
     * 删除教室
     */
    @PreAuthorize("@ss.hasPermi('education:classroom:remove')")
    @Log(title = "教室管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{classroomIds}")
    public AjaxResult remove(@PathVariable Long[] classroomIds)
    {
        return toAjax(eduClassroomService.deleteEduClassroomByClassroomIds(classroomIds));
    }
}

