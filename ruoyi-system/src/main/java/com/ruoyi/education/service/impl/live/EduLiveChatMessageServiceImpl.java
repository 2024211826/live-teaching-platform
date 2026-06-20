package com.ruoyi.education.service.impl.live;

import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduLiveChatMessage;
import com.ruoyi.education.mapper.EduLiveChatMessageMapper;
import com.ruoyi.education.service.live.IEduLiveChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 直播聊天消息Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class EduLiveChatMessageServiceImpl implements IEduLiveChatMessageService
{
    private static final int MAX_CONTENT_LENGTH = 500;

    @Autowired
    private EduLiveChatMessageMapper eduLiveChatMessageMapper;

    @Override
    public EduLiveChatMessage selectEduLiveChatMessageByMessageId(Long messageId)
    {
        return eduLiveChatMessageMapper.selectEduLiveChatMessageByMessageId(messageId);
    }

    @Override
    public List<EduLiveChatMessage> selectEduLiveChatMessageList(EduLiveChatMessage eduLiveChatMessage)
    {
        return eduLiveChatMessageMapper.selectEduLiveChatMessageList(eduLiveChatMessage);
    }

    @Override
    public List<EduLiveChatMessage> selectVisibleEduLiveChatMessageList(Long roomId, Integer limit)
    {
        int realLimit = limit == null ? 50 : Math.max(1, Math.min(limit, 200));
        return eduLiveChatMessageMapper.selectVisibleEduLiveChatMessageList(roomId, realLimit);
    }

    @Override
    public int insertEduLiveChatMessage(EduLiveChatMessage eduLiveChatMessage)
    {
        if (eduLiveChatMessage.getRoomId() == null)
        {
            throw new ServiceException("直播间不能为空");
        }
        if (StringUtils.isBlank(eduLiveChatMessage.getContent()))
        {
            throw new ServiceException("消息内容不能为空");
        }
        eduLiveChatMessage.setContent(eduLiveChatMessage.getContent().trim());
        if (eduLiveChatMessage.getContent().length() > MAX_CONTENT_LENGTH)
        {
            throw new ServiceException("消息内容不能超过" + MAX_CONTENT_LENGTH + "个字符");
        }
        if (StringUtils.isBlank(eduLiveChatMessage.getSenderType()))
        {
            eduLiveChatMessage.setSenderType("student");
        }
        if (StringUtils.isBlank(eduLiveChatMessage.getMessageType()))
        {
            eduLiveChatMessage.setMessageType("text");
        }
        if (StringUtils.isBlank(eduLiveChatMessage.getStatus()))
        {
            eduLiveChatMessage.setStatus(EduStatusConstants.LIVE_MESSAGE_NORMAL);
        }
        if (eduLiveChatMessage.getCreateTime() == null)
        {
            eduLiveChatMessage.setCreateTime(DateUtils.getNowDate());
        }
        return eduLiveChatMessageMapper.insertEduLiveChatMessage(eduLiveChatMessage);
    }

    @Override
    public int updateEduLiveChatMessage(EduLiveChatMessage eduLiveChatMessage)
    {
        eduLiveChatMessage.setUpdateTime(DateUtils.getNowDate());
        return eduLiveChatMessageMapper.updateEduLiveChatMessage(eduLiveChatMessage);
    }

    @Override
    public int hideEduLiveChatMessage(Long messageId, String updateBy)
    {
        return eduLiveChatMessageMapper.updateEduLiveChatMessageStatus(messageId,
                EduStatusConstants.LIVE_MESSAGE_HIDDEN, updateBy);
    }

    @Override
    public int showEduLiveChatMessage(Long messageId, String updateBy)
    {
        return eduLiveChatMessageMapper.updateEduLiveChatMessageStatus(messageId,
                EduStatusConstants.LIVE_MESSAGE_NORMAL, updateBy);
    }

    @Override
    public int deleteEduLiveChatMessageByMessageIds(Long[] messageIds)
    {
        return eduLiveChatMessageMapper.deleteEduLiveChatMessageByMessageIds(messageIds);
    }

    @Override
    public int deleteEduLiveChatMessageByMessageId(Long messageId)
    {
        return eduLiveChatMessageMapper.deleteEduLiveChatMessageByMessageId(messageId);
    }
}


