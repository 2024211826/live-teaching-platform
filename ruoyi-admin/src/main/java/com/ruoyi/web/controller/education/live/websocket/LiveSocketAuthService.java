package com.ruoyi.web.controller.education.live.websocket;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.domain.EduStudent;
import com.ruoyi.education.domain.EduTeacher;
import com.ruoyi.education.service.user.IEduCurrentUserService;
import com.ruoyi.education.service.user.IEduStudentService;
import com.ruoyi.education.service.user.IEduTeacherService;
import com.ruoyi.framework.web.service.TokenService;
import jakarta.websocket.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 直播WebSocket握手身份认证
 *
 * @author ruoyi
 */
@Component
public class LiveSocketAuthService
{
    @Autowired
    private TokenService tokenService;

    @Autowired
    private IEduCurrentUserService eduCurrentUserService;

    @Autowired
    private IEduStudentService eduStudentService;

    @Autowired
    private IEduTeacherService eduTeacherService;

    public LiveSocketClientInfo authenticate(Long roomId, Session session)
    {
        String token = LiveSocketMessageUtils.firstParam(session, "token");
        if (StringUtils.isBlank(token))
        {
            throw new ServiceException("登录状态已失效，请重新登录");
        }

        LoginUser loginUser = tokenService.getLoginUser(token);
        if (loginUser == null || loginUser.getUserId() == null)
        {
            throw new ServiceException("登录状态已失效，请重新登录");
        }
        tokenService.verifyToken(loginUser);

        EduStudent student = eduStudentService.selectEduStudentByUserId(loginUser.getUserId());
        if (eduCurrentUserService.isActiveStudent(student))
        {
            return new LiveSocketClientInfo(roomId, loginUser.getUserId(), student.getStudentId(),
                    defaultIfBlank(student.getRealName(), loginUser.getUsername()), "student");
        }

        EduTeacher teacher = eduTeacherService.selectEduTeacherByUserId(loginUser.getUserId());
        if (eduCurrentUserService.isActiveTeacher(teacher))
        {
            return new LiveSocketClientInfo(roomId, loginUser.getUserId(), null,
                    defaultIfBlank(teacher.getRealName(), loginUser.getUsername()), "teacher");
        }

        throw new ServiceException("当前登录用户未绑定可用的学生或教师身份");
    }

    private String defaultIfBlank(String value, String fallback)
    {
        return StringUtils.defaultIfBlank(value, StringUtils.defaultIfBlank(fallback, "用户"));
    }
}

