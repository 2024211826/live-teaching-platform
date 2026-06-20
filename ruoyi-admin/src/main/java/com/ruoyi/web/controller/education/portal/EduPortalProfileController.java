package com.ruoyi.web.controller.education.portal;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.domain.EduTeacher;
import com.ruoyi.education.service.user.IEduCurrentUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 门户端当前身份Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/portal/profile")
public class EduPortalProfileController extends BaseController
{
    @Autowired
    private IEduCurrentUserService eduCurrentUserService;

    @GetMapping("/student")
    public AjaxResult student()
    {
        EduStudent student = eduCurrentUserService.getCurrentStudent();
        if (student == null)
        {
            throw new ServiceException("当前登录用户未绑定可用的学生，请先在学生管理中绑定 user_id 并启用");
        }
        return success(student);
    }

    @GetMapping("/teacher")
    public AjaxResult teacher()
    {
        EduTeacher teacher = eduCurrentUserService.getCurrentTeacher();
        if (teacher == null)
        {
            throw new ServiceException("当前登录用户未绑定可用的教师，请先在教师管理中绑定 user_id 并启用");
        }
        return success(teacher);
    }
}

