package com.ruoyi.education.service.live;

import java.util.List;
import com.ruoyi.education.domain.EduLiveChatMessage;

/**
 * 直播聊天消息Service接口
 *
 * @author ruoyi
 */
public interface IEduLiveChatMessageService
{
    public EduLiveChatMessage selectEduLiveChatMessageByMessageId(Long messageId);

    public List<EduLiveChatMessage> selectEduLiveChatMessageList(EduLiveChatMessage eduLiveChatMessage);

    public List<EduLiveChatMessage> selectVisibleEduLiveChatMessageList(Long roomId, Integer limit);

    public int insertEduLiveChatMessage(EduLiveChatMessage eduLiveChatMessage);

    public int updateEduLiveChatMessage(EduLiveChatMessage eduLiveChatMessage);

    public int hideEduLiveChatMessage(Long messageId, String updateBy);

    public int showEduLiveChatMessage(Long messageId, String updateBy);

    public int deleteEduLiveChatMessageByMessageIds(Long[] messageIds);

    public int deleteEduLiveChatMessageByMessageId(Long messageId);
}

