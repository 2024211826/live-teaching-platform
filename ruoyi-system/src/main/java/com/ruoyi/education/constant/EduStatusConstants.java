package com.ruoyi.education.constant;

/**
 * 教育业务状态常量
 *
 * @author ruoyi
 */
public class EduStatusConstants
{
    private EduStatusConstants()
    {
    }

    /** 通用是否：否 */
    public static final String NO = "0";

    /** 通用是否：是 */
    public static final String YES = "1";

    /** 通用档案状态：正常/启用 */
    public static final String ENABLED = "0";

    /** 通用档案状态：停用/禁用 */
    public static final String DISABLED = "1";

    /** 课程状态：草稿 */
    public static final String COURSE_DRAFT = "0";

    /** 课程状态：已发布 */
    public static final String COURSE_PUBLISHED = "1";

    /** 课程状态：已下架 */
    public static final String COURSE_OFFLINE = "2";

    /** 报名状态：有效 */
    public static final String ENROLL_ACTIVE = "0";

    /** 报名状态：禁用 */
    public static final String ENROLL_DISABLED = "1";

    /** 报名状态：过期 */
    public static final String ENROLL_EXPIRED = "2";

    /** 报名类型：免费课程 */
    public static final String ENROLL_TYPE_FREE = "free";

    /** 报名类型：人工授权 */
    public static final String ENROLL_TYPE_MANUAL = "manual";

    /** 报名类型：付费 */
    public static final String ENROLL_TYPE_PAID = "paid";

    /** 报名类型：会员 */
    public static final String ENROLL_TYPE_VIP = "vip";

    /** 课程评论状态：正常 */
    public static final String COMMENT_NORMAL = "0";

    /** 课程评论状态：隐藏 */
    public static final String COMMENT_HIDDEN = "1";

    /** 课时状态：正常 */
    public static final String LESSON_NORMAL = "0";

    /** 课时状态：禁用 */
    public static final String LESSON_DISABLED = "1";

    /** 资料状态：正常 */
    public static final String MATERIAL_NORMAL = "0";

    /** 资料状态：下架 */
    public static final String MATERIAL_OFFLINE = "1";

    /** 作业状态：草稿 */
    public static final String HOMEWORK_DRAFT = "0";

    /** 作业状态：已发布 */
    public static final String HOMEWORK_PUBLISHED = "1";

    /** 作业状态：已截止 */
    public static final String HOMEWORK_ENDED = "2";

    /** 作业提交状态：已提交 */
    public static final String HOMEWORK_SUBMITTED = "0";

    /** 作业提交状态：已批改 */
    public static final String HOMEWORK_GRADED = "1";

    /** 作业提交状态：退回 */
    public static final String HOMEWORK_RETURNED = "2";

    /** 考试状态：草稿 */
    public static final String EXAM_DRAFT = "0";

    /** 考试状态：已发布 */
    public static final String EXAM_PUBLISHED = "1";

    /** 考试状态：已结束 */
    public static final String EXAM_ENDED = "2";

    /** 试题状态：正常 */
    public static final String EXAM_QUESTION_NORMAL = "0";

    /** 试题状态：停用 */
    public static final String EXAM_QUESTION_DISABLED = "1";

    /** 考试提交状态：已提交 */
    public static final String EXAM_SUBMITTED = "0";

    /** 考试提交状态：已批改 */
    public static final String EXAM_GRADED = "1";

    /** 考试提交状态：退回 */
    public static final String EXAM_RETURNED = "2";

    /** 视频状态：待审核 */
    public static final String VIDEO_PENDING = "0";

    /** 视频状态：审核通过 */
    public static final String VIDEO_APPROVED = "1";

    /** 视频状态：审核拒绝 */
    public static final String VIDEO_REJECTED = "2";

    /** 视频状态：已下架 */
    public static final String VIDEO_OFFLINE = "3";

    /** 视频上传状态：上传中 */
    public static final String VIDEO_UPLOAD_UPLOADING = "0";

    /** 视频上传状态：成功 */
    public static final String VIDEO_UPLOAD_SUCCESS = "1";

    /** 视频上传状态：失败 */
    public static final String VIDEO_UPLOAD_FAILED = "2";

    /** 直播聊天消息状态：正常 */
    public static final String LIVE_MESSAGE_NORMAL = "0";

    /** 直播聊天消息状态：隐藏 */
    public static final String LIVE_MESSAGE_HIDDEN = "1";

    /** 禁言状态：生效 */
    public static final String LIVE_MUTE_ACTIVE = "0";

    /** 禁言状态：解除 */
    public static final String LIVE_MUTE_RELEASED = "1";

    /** 禁言状态：过期 */
    public static final String LIVE_MUTE_EXPIRED = "2";

    /** 直播回放状态：待发布 */
    public static final String LIVE_REPLAY_PENDING = "0";

    /** 直播回放状态：已发布 */
    public static final String LIVE_REPLAY_PUBLISHED = "1";

    /** 直播回放状态：已下架 */
    public static final String LIVE_REPLAY_OFFLINE = "2";

    /** 教室状态：正常 */
    public static final String CLASSROOM_NORMAL = "0";

    /** 教室状态：维修中 */
    public static final String CLASSROOM_MAINTENANCE = "1";

    /** 教室状态：已停用 */
    public static final String CLASSROOM_DISABLED = "2";

    /** 教室预订状态：正常 */
    public static final String CLASSROOM_BOOKING_NORMAL = "0";

    /** 教室预订状态：已取消 */
    public static final String CLASSROOM_BOOKING_CANCELLED = "1";
}
