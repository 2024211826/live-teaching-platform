package com.ruoyi.web.controller.education.live;

import java.util.HashMap;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.education.service.live.IEduLiveStreamService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 直播平台回调Controller
 *
 * @author ruoyi
 */
@Anonymous
@RestController
@RequestMapping("/live/callback")
public class EduLiveCallbackController extends BaseController
{
    @Autowired
    private IEduLiveStreamService eduLiveStreamService;

    @PostMapping("/publish")
    public AjaxResult publish(@RequestBody(required = false) Map<String, Object> body,
            @RequestParam Map<String, String> params, HttpServletRequest request)
    {
        return success(eduLiveStreamService.handlePublishCallback(payload(body, params, request)));
    }

    @PostMapping("/unpublish")
    public AjaxResult unpublish(@RequestBody(required = false) Map<String, Object> body,
            @RequestParam Map<String, String> params, HttpServletRequest request)
    {
        return success(eduLiveStreamService.handleUnpublishCallback(payload(body, params, request)));
    }

    @PostMapping("/record")
    public AjaxResult record(@RequestBody(required = false) Map<String, Object> body,
            @RequestParam Map<String, String> params, HttpServletRequest request)
    {
        return success(eduLiveStreamService.handleRecordCallback(payload(body, params, request)));
    }

    private Map<String, Object> payload(Map<String, Object> body, Map<String, String> params, HttpServletRequest request)
    {
        Map<String, Object> result = new HashMap<String, Object>();
        if (body != null)
        {
            result.putAll(body);
        }
        if (params != null)
        {
            result.putAll(params);
        }
        putHeaderIfAbsent(result, request, "X-Live-Signature", "signature");
        putHeaderIfAbsent(result, request, "X-Live-Sign", "sign");
        putHeaderIfAbsent(result, request, "X-Live-Timestamp", "timestamp");
        putHeaderIfAbsent(result, request, "X-Live-Nonce", "nonce");
        return result;
    }

    private void putHeaderIfAbsent(Map<String, Object> payload, HttpServletRequest request, String headerName, String payloadKey)
    {
        String value = request == null ? null : request.getHeader(headerName);
        if (StringUtils.isNotBlank(value) && !payload.containsKey(payloadKey))
        {
            payload.put(payloadKey, value);
        }
    }
}

