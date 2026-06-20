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
import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.service.user.IEduStudentService;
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
 * 学生Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/education/student")
public class EduStudentController extends BaseController
{
    @Autowired
    private IEduStudentService eduStudentService;

    /**
     * 查询学生列表
     */
    @PreAuthorize("@ss.hasPermi('education:student:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduStudent eduStudent)
    {
        startPage();
        List<EduStudent> list = eduStudentService.selectEduStudentList(eduStudent);
        return getDataTable(list);
    }

    /**
     * 学生下拉选项
     */
    @PreAuthorize("@ss.hasPermi('education:student:query')")
    @GetMapping("/options")
    public AjaxResult options()
    {
        EduStudent query = new EduStudent();
        query.setStatus(EduStatusConstants.ENABLED);
        return success(eduStudentService.selectEduStudentList(query));
    }

    /**
     * 导出学生列表
     */
    @PreAuthorize("@ss.hasPermi('education:student:export')")
    @Log(title = "学生管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduStudent eduStudent)
    {
        List<EduStudent> list = eduStudentService.selectEduStudentList(eduStudent);
        ExcelUtil<EduStudent> util = new ExcelUtil<EduStudent>(EduStudent.class);
        util.exportExcel(response, list, "学生数据");
    }

    /**
     * 获取学生详细信息
     */
    @PreAuthorize("@ss.hasPermi('education:student:query')")
    @GetMapping(value = "/{studentId}")
    public AjaxResult getInfo(@PathVariable Long studentId)
    {
        return success(eduStudentService.selectEduStudentByStudentId(studentId));
    }

    /**
     * 新增学生
     */
    @PreAuthorize("@ss.hasPermi('education:student:add')")
    @Log(title = "学生管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EduStudent eduStudent)
    {
        eduStudent.setCreateBy(getUsername());
        return toAjax(eduStudentService.insertEduStudent(eduStudent));
    }

    /**
     * 修改学生
     */
    @PreAuthorize("@ss.hasPermi('education:student:edit')")
    @Log(title = "学生管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EduStudent eduStudent)
    {
        eduStudent.setUpdateBy(getUsername());
        return toAjax(eduStudentService.updateEduStudent(eduStudent));
    }

    /**
     * 删除学生
     */
    @PreAuthorize("@ss.hasPermi('education:student:remove')")
    @Log(title = "学生管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{studentIds}")
    public AjaxResult remove(@PathVariable Long[] studentIds)
    {
        return toAjax(eduStudentService.deleteEduStudentByStudentIds(studentIds));
    }
}

