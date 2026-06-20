package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.education.domain.EduStudyRecord;
import com.ruoyi.education.service.portal.IEduPortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生端学习Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/study")
public class EduPortalStudyController extends BaseController
{
    @Autowired
    private IEduPortalService eduPortalService;

    @PostMapping("/progress")
    public AjaxResult progress(@RequestBody EduStudyRecord eduStudyRecord)
    {
        return toAjax(eduPortalService.saveStudyProgress(eduStudyRecord));
    }

    @GetMapping("/report")
    public AjaxResult report()
    {
        return success(eduPortalService.selectStudentStudyReport());
    }
}

