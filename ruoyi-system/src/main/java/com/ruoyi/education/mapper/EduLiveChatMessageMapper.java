package com.ruoyi.education.mapper;

import java.util.List;
import com.ruoyi.education.domain.EduLiveChatMessage;
import org.apache.ibatis.annotations.Param;

/**
 * 直播聊天消息Mapper接口
 *
 * @author ruoyi
 */
public interface EduLiveChatMessageMapper
{
    public EduLiveChatMessage selectEduLiveChatMessageByMessageId(Long messageId);

    public List<EduLiveChatMessage> selectEduLiveChatMessageList(EduLiveChatMessage eduLiveChatMessage);

    public List<EduLiveChatMessage> selectVisibleEduLiveChatMessageList(@Param("roomId") Long roomId, @Param("limit") Integer limit);

    public int insertEduLiveChatMessage(EduLiveChatMessage eduLiveChatMessage);

    public int updateEduLiveChatMessage(EduLiveChatMessage eduLiveChatMessage);

    public int updateEduLiveChatMessageStatus(@Param("messageId") Long messageId, @Param("status") String status, @Param("updateBy") String updateBy);

    public int deleteEduLiveChatMessageByMessageId(Long messageId);

    public int deleteEduLiveChatMessageByMessageIds(Long[] messageIds);
}
