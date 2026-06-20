-- ----------------------------
-- 直播课堂平台业务表与菜单
-- 先执行 ry_20260417.sql、quartz.sql，再执行本脚本
-- ----------------------------

set names utf8mb4;

-- ----------------------------
-- 清理旧菜单，便于重复执行
-- ----------------------------
delete from sys_role_menu where menu_id between 2000 and 2299;
delete from sys_menu where menu_id between 2000 and 2299;

-- ----------------------------
-- 1、学生表
-- ----------------------------
drop table if exists edu_student;
create table edu_student (
  student_id          bigint(20)      not null auto_increment    comment '学生ID',
  user_id             bigint(20)      default null               comment '用户ID',
  student_no          varchar(20)     not null                   comment '学号',
  real_name           varchar(30)     not null                   comment '真实姓名',
  grade               varchar(20)     default null               comment '年级',
  class_name          varchar(50)     default null               comment '班级',
  major               varchar(50)     default null               comment '专业',
  admission_date      date            default null               comment '入学日期',
  member_level        varchar(2)      default '0'                comment '会员等级（0普通 1VIP 2SVIP）',
  member_expire_time  datetime        default null               comment '会员过期时间',
  total_study_time    int(11)         default 0                  comment '总学习时长（分钟）',
  course_count        int(11)         default 0                  comment '已修课程数',
  status              char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by           varchar(64)     default ''                 comment '创建者',
  create_time         datetime        default null               comment '创建时间',
  update_by           varchar(64)     default ''                 comment '更新者',
  update_time         datetime        default null               comment '更新时间',
  remark              varchar(500)    default null               comment '备注',
  primary key (student_id),
  unique key uk_student_no (student_no),
  key idx_student_user_id (user_id)
) engine=innodb default charset=utf8mb4 comment='学生表';

-- ----------------------------
-- 2、教师表
-- ----------------------------
drop table if exists edu_teacher;
create table edu_teacher (
  teacher_id      bigint(20)      not null auto_increment    comment '教师ID',
  user_id         bigint(20)      default null               comment '用户ID',
  teacher_no      varchar(20)     not null                   comment '教师工号',
  real_name       varchar(30)     not null                   comment '真实姓名',
  title           varchar(50)     default null               comment '职称',
  education       varchar(20)     default null               comment '学历',
  specialty       varchar(100)    default null               comment '专业特长',
  introduction    text                                      comment '教师简介',
  teaching_years  int(11)         default 0                  comment '教龄',
  total_courses   int(11)         default 0                  comment '授课课程数',
  total_students  int(11)         default 0                  comment '授课学生数',
  rating          decimal(3,2)    default 0.00               comment '教师评分',
  status          char(1)         default '0'                comment '状态（0正常 1禁用）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime        default null               comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime        default null               comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (teacher_id),
  unique key uk_teacher_no (teacher_no),
  key idx_teacher_user_id (user_id)
) engine=innodb default charset=utf8mb4 comment='教师表';

-- ----------------------------
-- 3、课程表
-- ----------------------------
drop table if exists edu_course;
create table edu_course (
  course_id       bigint(20)      not null auto_increment    comment '课程ID',
  course_name     varchar(100)    not null                   comment '课程名称',
  course_code     varchar(50)     not null                   comment '课程编码',
  teacher_id      bigint(20)      not null                   comment '教师ID',
  category_id     bigint(20)      default null               comment '分类ID',
  cover_image     varchar(200)    default null               comment '封面图片',
  introduction    text                                      comment '课程简介',
  description     text                                      comment '课程描述',
  price           decimal(10,2)   default 0.00               comment '课程价格',
  original_price  decimal(10,2)   default 0.00               comment '原价',
  level           varchar(20)     default null               comment '难度级别',
  duration        int(11)         default 0                  comment '课程时长（分钟）',
  lesson_count    int(11)         default 0                  comment '课时数量',
  student_count   int(11)         default 0                  comment '学生数量',
  view_count      int(11)         default 0                  comment '浏览次数',
  rating          decimal(3,2)    default 0.00               comment '课程评分',
  tags            varchar(200)    default null               comment '标签',
  status          char(1)         default '0'                comment '状态（0草稿 1已发布 2已下架）',
  is_free         char(1)         default '0'                comment '是否免费（0否 1是）',
  publish_time    datetime        default null               comment '发布时间',
  create_by       varchar(64)     default null               comment '创建者',
  create_time     datetime        default null               comment '创建时间',
  update_by       varchar(64)     default null               comment '更新者',
  update_time     datetime        default null               comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (course_id),
  unique key uk_course_code (course_code),
  key idx_course_teacher_id (teacher_id),
  key idx_course_category_id (category_id)
) engine=innodb default charset=utf8mb4 comment='课程表';

-- ----------------------------
-- 4、教室表
-- ----------------------------
drop table if exists edu_classroom;
create table edu_classroom (
  classroom_id    bigint(20)      not null auto_increment    comment '教室ID',
  classroom_name  varchar(100)    not null                   comment '教室名称',
  classroom_code  varchar(50)     not null                   comment '教室编码',
  classroom_type  varchar(20)     default 'virtual'          comment '教室类型（normal普通 multimedia多媒体 laboratory实验室 virtual虚拟直播间）',
  capacity        int(11)         default 0                  comment '容纳人数',
  location        varchar(200)    default null               comment '教室位置',
  equipment       varchar(500)    default null               comment '设备信息',
  description     varchar(500)    default null               comment '教室描述',
  status          char(1)         default '0'                comment '状态（0正常 1维修中 2已停用）',
  image           varchar(200)    default null               comment '教室图片',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime        default null               comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime        default null               comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (classroom_id),
  unique key uk_classroom_code (classroom_code)
) engine=innodb default charset=utf8mb4 comment='教室表';

-- ----------------------------
-- 5、直播间表
-- ----------------------------
drop table if exists edu_live_room;
create table edu_live_room (
  room_id          bigint(20)      not null auto_increment    comment '直播间ID',
  room_name        varchar(100)    not null                   comment '直播间名称',
  room_code        varchar(50)     not null                   comment '直播间编码',
  course_id        bigint(20)      default null               comment '关联课程ID',
  teacher_id       bigint(20)      not null                   comment '教师ID',
  cover_image      varchar(200)    default null               comment '封面图片',
  description      varchar(500)    default null               comment '直播间描述',
  start_time       datetime        not null                   comment '开始时间',
  end_time         datetime        default null               comment '结束时间',
  duration         int(11)         default 0                  comment '直播时长（分钟）',
  max_viewers      int(11)         default 0                  comment '最大观看人数',
  current_viewers  int(11)         default 0                  comment '当前观看人数',
  total_viewers    int(11)         default 0                  comment '总观看人数',
  like_count       int(11)         default 0                  comment '点赞数',
  status           varchar(20)     default 'pending'          comment '状态（pending未开始 living直播中 paused暂停 ended已结束 cancelled已取消）',
  live_type        varchar(20)     default 'public'           comment '直播类型（public公开 private私有 password密码）',
  password         varchar(20)     default null               comment '直播密码',
  push_url         varchar(500)    default null               comment '推流地址',
  play_url         varchar(500)    default null               comment '播放地址',
  record_url       varchar(500)    default null               comment '录制地址',
  is_record        char(1)         default '1'                comment '是否录制（0否 1是）',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime        default null               comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime        default null               comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (room_id),
  unique key uk_room_code (room_code),
  key idx_live_course_id (course_id),
  key idx_live_teacher_id (teacher_id),
  key idx_live_start_time (start_time)
) engine=innodb default charset=utf8mb4 comment='直播间表';

-- ----------------------------
-- 6、课程章节表
-- ----------------------------
drop table if exists edu_chapter;
create table edu_chapter (
  chapter_id      bigint(20)      not null auto_increment    comment '章节ID',
  course_id       bigint(20)      not null                   comment '课程ID',
  chapter_name    varchar(100)    not null                   comment '章节名称',
  chapter_no      int(11)         not null                   comment '章节序号',
  description     varchar(500)    default null               comment '章节描述',
  duration        int(11)         default 0                  comment '章节时长（分钟）',
  lesson_count    int(11)         default 0                  comment '课时数量',
  is_free         char(1)         default '0'                comment '是否免费试看（0否 1是）',
  create_time     datetime        default null               comment '创建时间',
  update_time     datetime        default null               comment '更新时间',
  primary key (chapter_id),
  key idx_chapter_course_id (course_id)
) engine=innodb default charset=utf8mb4 comment='课程章节表';

-- ----------------------------
-- 7、视频资源表
-- ----------------------------
drop table if exists edu_video;
create table edu_video (
  video_id              bigint(20)      not null auto_increment    comment '视频ID',
  video_name            varchar(100)    not null                   comment '视频名称',
  video_code            varchar(50)     default null               comment '视频编码',
  original_name         varchar(200)    default null               comment '原始文件名',
  video_url             varchar(500)    not null                   comment '视频地址',
  cover_image           varchar(200)    default null               comment '封面图片',
  file_size             bigint(20)      default 0                  comment '文件大小（字节）',
  duration              int(11)         default 0                  comment '视频时长（秒）',
  file_ext              varchar(20)     default null               comment '文件后缀',
  resolution            varchar(50)     default null               comment '分辨率',
  status                char(1)         default '0'                comment '状态（0待审核 1审核通过 2审核拒绝 3已下架）',
  audit_by              varchar(64)     default ''                 comment '审核人',
  audit_time            datetime        default null               comment '审核时间',
  audit_remark          varchar(500)    default null               comment '审核备注',
  play_count            int(11)         default 0                  comment '播放次数',
  study_count           int(11)         default 0                  comment '学习人数',
  total_watch_duration  int(11)         default 0                  comment '总观看时长（秒）',
  create_by             varchar(64)     default ''                 comment '创建者',
  create_time           datetime        default null               comment '创建时间',
  update_by             varchar(64)     default ''                 comment '更新者',
  update_time           datetime        default null               comment '更新时间',
  remark                varchar(500)    default null               comment '备注',
  primary key (video_id),
  unique key uk_video_code (video_code),
  key idx_video_status (status)
) engine=innodb default charset=utf8mb4 comment='视频资源表';

-- ----------------------------
-- 8、视频上传记录表
-- ----------------------------
drop table if exists edu_video_upload_record;
create table edu_video_upload_record (
  upload_id      bigint(20)      not null auto_increment    comment '上传记录ID',
  video_id       bigint(20)      default null               comment '视频ID',
  original_name  varchar(200)    default null               comment '原始文件名',
  file_name      varchar(500)    default null               comment '存储文件名',
  file_url       varchar(500)    default null               comment '文件地址',
  file_size      bigint(20)      default 0                  comment '文件大小（字节）',
  file_ext       varchar(20)     default null               comment '文件后缀',
  upload_status  char(1)         default '1'                comment '上传状态（0上传中 1成功 2失败）',
  fail_reason    varchar(500)    default null               comment '失败原因',
  create_by      varchar(64)     default ''                 comment '上传人',
  create_time    datetime        default null               comment '上传时间',
  primary key (upload_id),
  key idx_video_upload_video_id (video_id),
  key idx_video_upload_status (upload_status)
) engine=innodb default charset=utf8mb4 comment='视频上传记录表';

-- ----------------------------
-- 9、课程课时表
-- ----------------------------
drop table if exists edu_lesson;
create table edu_lesson (
  lesson_id       bigint(20)      not null auto_increment    comment '课时ID',
  chapter_id      bigint(20)      not null                   comment '章节ID',
  course_id       bigint(20)      not null                   comment '课程ID',
  lesson_name     varchar(100)    not null                   comment '课时名称',
  lesson_no       int(11)         not null                   comment '课时序号',
  lesson_type     varchar(20)     default 'video'            comment '课时类型（video视频 audio音频 live直播）',
  video_id        bigint(20)      default null               comment '视频ID',
  video_url       varchar(500)    default null               comment '视频地址',
  video_duration  int(11)         default 0                  comment '视频时长（秒）',
  cover_image     varchar(200)    default null               comment '封面图片',
  description     varchar(500)    default null               comment '课时描述',
  is_free         char(1)         default '0'                comment '是否免费试看（0否 1是）',
  status          char(1)         default '0'                comment '状态（0正常 1禁用）',
  view_count      int(11)         default 0                  comment '观看次数',
  create_time     datetime        default null               comment '创建时间',
  update_time     datetime        default null               comment '更新时间',
  primary key (lesson_id),
  key idx_lesson_chapter_id (chapter_id),
  key idx_lesson_course_id (course_id),
  key idx_lesson_video_id (video_id)
) engine=innodb default charset=utf8mb4 comment='课程课时表';

-- ----------------------------
-- 8、学习记录表
-- ----------------------------
drop table if exists edu_study_record;
create table edu_study_record (
  record_id        bigint(20)      not null auto_increment    comment '记录ID',
  student_id       bigint(20)      not null                   comment '学生ID',
  course_id        bigint(20)      not null                   comment '课程ID',
  lesson_id        bigint(20)      default null               comment '课时ID',
  study_duration   int(11)         default 0                  comment '学习时长（秒）',
  progress         decimal(5,2)    default 0.00               comment '学习进度（%）',
  last_position    int(11)         default 0                  comment '最后观看位置（秒）',
  is_completed     char(1)         default '0'                comment '是否完成（0否 1是）',
  study_count      int(11)         default 0                  comment '学习次数',
  last_study_time  datetime        default null               comment '最后学习时间',
  create_time      datetime        default null               comment '创建时间',
  update_time      datetime        default null               comment '更新时间',
  primary key (record_id),
  unique key uk_student_lesson (student_id, lesson_id),
  key idx_study_course_id (course_id)
) engine=innodb default charset=utf8mb4 comment='学习记录表';

-- ----------------------------
-- 视频播放记录表
-- ----------------------------
drop table if exists edu_video_watch_record;
create table edu_video_watch_record (
  watch_id        bigint(20)      not null auto_increment    comment '播放记录ID',
  video_id        bigint(20)      not null                   comment '视频ID',
  course_id       bigint(20)      default null               comment '课程ID',
  lesson_id       bigint(20)      default null               comment '课时ID',
  student_id      bigint(20)      default null               comment '学生ID',
  user_id         bigint(20)      default null               comment '用户ID',
  play_time       datetime        default null               comment '播放时间',
  watch_duration  int(11)         default 0                  comment '观看时长（秒）',
  progress        decimal(5,2)    default 0.00               comment '播放进度（%）',
  last_position   int(11)         default 0                  comment '最后观看位置（秒）',
  is_completed    char(1)         default '0'                comment '是否完成（0否 1是）',
  device_type     varchar(20)     default null               comment '设备类型',
  ip_address      varchar(50)     default null               comment 'IP地址',
  create_time     datetime        default null               comment '创建时间',
  update_time     datetime        default null               comment '更新时间',
  primary key (watch_id),
  key idx_video_watch_video_id (video_id),
  key idx_video_watch_course_id (course_id),
  key idx_video_watch_lesson_id (lesson_id),
  key idx_video_watch_student_id (student_id)
) engine=innodb default charset=utf8mb4 comment='视频播放记录表';

-- ----------------------------
-- 9、课程评论表
-- ----------------------------
drop table if exists edu_course_comment;
create table edu_course_comment (
  comment_id    bigint(20)      not null auto_increment    comment '评论ID',
  course_id     bigint(20)      not null                   comment '课程ID',
  student_id    bigint(20)      not null                   comment '学生ID',
  parent_id     bigint(20)      default 0                  comment '父评论ID',
  content       text            not null                   comment '评论内容',
  rating        int(11)         default 5                  comment '评分（1-5分）',
  like_count    int(11)         default 0                  comment '点赞数',
  reply_count   int(11)         default 0                  comment '回复数',
  status        char(1)         default '0'                comment '状态（0正常 1隐藏）',
  create_time   datetime        default null               comment '创建时间',
  update_time   datetime        default null               comment '更新时间',
  primary key (comment_id),
  key idx_comment_course_id (course_id),
  key idx_comment_student_id (student_id),
  key idx_comment_parent_id (parent_id)
) engine=innodb default charset=utf8mb4 comment='课程评论表';

-- ----------------------------
-- 10、课程收藏表
-- ----------------------------
drop table if exists edu_course_favorite;
create table edu_course_favorite (
  favorite_id    bigint(20)      not null auto_increment    comment '收藏ID',
  student_id     bigint(20)      not null                   comment '学生ID',
  course_id      bigint(20)      not null                   comment '课程ID',
  create_time    datetime        default null               comment '收藏时间',
  primary key (favorite_id),
  unique key uk_student_course (student_id, course_id),
  key idx_favorite_course_id (course_id)
) engine=innodb default charset=utf8mb4 comment='课程收藏表';

-- ----------------------------
-- 11、课程报名表
-- ----------------------------
drop table if exists edu_course_enroll;
create table edu_course_enroll (
  enroll_id    bigint(20)      not null auto_increment    comment '报名ID',
  student_id   bigint(20)      not null                   comment '学生ID',
  course_id    bigint(20)      not null                   comment '课程ID',
  enroll_type  varchar(20)     default 'manual'           comment '报名类型（free免费 manual人工授权 paid付费 vip会员）',
  status       char(1)         default '0'                comment '状态（0正常 1停用）',
  expire_time  datetime        default null               comment '过期时间',
  create_time  datetime        default null               comment '创建时间',
  update_time  datetime        default null               comment '更新时间',
  primary key (enroll_id),
  unique key uk_student_course_enroll (student_id, course_id),
  key idx_enroll_course_id (course_id)
) engine=innodb default charset=utf8mb4 comment='课程报名表';

-- ----------------------------
-- 12、教室预订表
-- ----------------------------
drop table if exists edu_classroom_booking;
create table edu_classroom_booking (
  booking_id      bigint(20)      not null auto_increment    comment '预订ID',
  classroom_id    bigint(20)      not null                   comment '教室ID',
  course_id       bigint(20)      default null               comment '课程ID',
  teacher_id      bigint(20)      not null                   comment '教师ID',
  booking_date    date            not null                   comment '预订日期',
  start_time      time            not null                   comment '开始时间',
  end_time        time            not null                   comment '结束时间',
  purpose         varchar(200)    default null               comment '使用用途',
  status          char(1)         default '0'                comment '状态（0正常 1已取消）',
  remark          varchar(500)    default null               comment '备注',
  create_by       varchar(64)     default null               comment '创建者',
  create_time     datetime        default null               comment '创建时间',
  update_time     datetime        default null               comment '更新时间',
  primary key (booking_id),
  key idx_booking_classroom_id (classroom_id),
  key idx_booking_date (booking_date)
) engine=innodb default charset=utf8mb4 comment='教室预订表';

-- ----------------------------
-- 13、直播记录表
-- ----------------------------
drop table if exists edu_live_record;
create table edu_live_record (
  record_id       bigint(20)      not null auto_increment    comment '记录ID',
  room_id         bigint(20)      not null                   comment '直播间ID',
  student_id      bigint(20)      default null               comment '学生ID',
  user_id         bigint(20)      not null                   comment '用户ID',
  join_time       datetime        not null                   comment '进入时间',
  leave_time      datetime        default null               comment '离开时间',
  watch_duration  int(11)         default 0                  comment '观看时长（秒）',
  device_type     varchar(20)     default null               comment '设备类型',
  ip_address      varchar(50)     default null               comment 'IP地址',
  create_time     datetime        default null               comment '创建时间',
  primary key (record_id),
  key idx_live_record_room_id (room_id),
  key idx_live_record_student_id (student_id)
) engine=innodb default charset=utf8mb4 comment='直播记录表';

-- ----------------------------
-- 14、直播回放表
-- ----------------------------
drop table if exists edu_live_replay;
create table edu_live_replay (
  replay_id      bigint(20)      not null auto_increment    comment '回放ID',
  room_id        bigint(20)      not null                   comment '直播间ID',
  course_id      bigint(20)      default null               comment '课程ID',
  teacher_id     bigint(20)      default null               comment '教师ID',
  title          varchar(100)    not null                   comment '回放标题',
  replay_url     varchar(500)    not null                   comment '回放地址',
  cover_image    varchar(200)    default null               comment '封面图片',
  duration       int(11)         default 0                  comment '回放时长（秒）',
  file_size      bigint(20)      default 0                  comment '文件大小（字节）',
  view_count     int(11)         default 0                  comment '观看次数',
  status         char(1)         default '0'                comment '状态（0待发布 1已发布 2已下架）',
  publish_time   datetime        default null               comment '发布时间',
  create_by      varchar(64)     default ''                 comment '创建者',
  create_time    datetime        default null               comment '创建时间',
  update_by      varchar(64)     default ''                 comment '更新者',
  update_time    datetime        default null               comment '更新时间',
  remark         varchar(500)    default null               comment '备注',
  primary key (replay_id),
  key idx_replay_room_id (room_id),
  key idx_replay_course_id (course_id),
  key idx_replay_teacher_id (teacher_id),
  key idx_replay_status (status)
) engine=innodb default charset=utf8mb4 comment='直播回放表';

-- ----------------------------
-- 15、直播聊天消息表
-- ----------------------------
drop table if exists edu_live_chat_message;
create table edu_live_chat_message (
  message_id    bigint(20)      not null auto_increment    comment '消息ID',
  room_id       bigint(20)      not null                   comment '直播间ID',
  user_id       bigint(20)      default null               comment '用户ID',
  student_id    bigint(20)      default null               comment '学生ID',
  sender_name   varchar(50)     default null               comment '发送人名称',
  sender_type   varchar(20)     default 'student'          comment '发送人类型（student学生 teacher教师 admin管理员 system系统）',
  message_type  varchar(20)     default 'text'             comment '消息类型（text文本 system系统）',
  content       varchar(500)    not null                   comment '消息内容',
  status        char(1)         default '0'                comment '状态（0正常 1隐藏）',
  ip_address    varchar(50)     default null               comment 'IP地址',
  create_by     varchar(64)     default ''                 comment '创建者',
  create_time   datetime        default null               comment '创建时间',
  update_by     varchar(64)     default ''                 comment '更新者',
  update_time   datetime        default null               comment '更新时间',
  remark        varchar(500)    default null               comment '备注',
  primary key (message_id),
  key idx_live_chat_room_id (room_id),
  key idx_live_chat_student_id (student_id),
  key idx_live_chat_user_id (user_id),
  key idx_live_chat_status (status),
  key idx_live_chat_create_time (create_time)
) engine=innodb default charset=utf8mb4 comment='直播聊天消息表';

-- ----------------------------
-- 16、直播禁言表
-- ----------------------------
drop table if exists edu_live_mute;
create table edu_live_mute (
  mute_id      bigint(20)      not null auto_increment    comment '禁言ID',
  room_id      bigint(20)      not null                   comment '直播间ID',
  user_id      bigint(20)      default null               comment '用户ID',
  student_id   bigint(20)      default null               comment '学生ID',
  target_name  varchar(50)     default null               comment '被禁言人名称',
  mute_reason  varchar(500)    default null               comment '禁言原因',
  start_time   datetime        not null                   comment '开始时间',
  end_time     datetime        default null               comment '结束时间',
  status       char(1)         default '0'                comment '状态（0生效 1解除 2过期）',
  create_by    varchar(64)     default ''                 comment '创建者',
  create_time  datetime        default null               comment '创建时间',
  update_by    varchar(64)     default ''                 comment '更新者',
  update_time  datetime        default null               comment '更新时间',
  remark       varchar(500)    default null               comment '备注',
  primary key (mute_id),
  key idx_live_mute_room_id (room_id),
  key idx_live_mute_user_id (user_id),
  key idx_live_mute_student_id (student_id),
  key idx_live_mute_status (status),
  key idx_live_mute_time (start_time, end_time)
) engine=innodb default charset=utf8mb4 comment='直播禁言表';

-- ----------------------------
-- 17、课程资料表
-- ----------------------------
drop table if exists edu_course_material;
create table edu_course_material (
  material_id     bigint(20)      not null auto_increment    comment '资料ID',
  course_id       bigint(20)      not null                   comment '课程ID',
  lesson_id       bigint(20)      default null               comment '课时ID',
  material_name   varchar(100)    not null                   comment '资料名称',
  material_type   varchar(20)     default 'doc'              comment '资料类型（doc文档 video视频 audio音频 image图片 zip压缩包 link链接 other其他）',
  file_url        varchar(500)    default null               comment '资料地址',
  file_size       bigint(20)      default 0                  comment '文件大小（字节）',
  download_count  int(11)         default 0                  comment '下载次数',
  is_free         char(1)         default '0'                comment '是否免费（0否 1是）',
  status          char(1)         default '0'                comment '状态（0正常 1下架）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime        default null               comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime        default null               comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (material_id),
  key idx_material_course_id (course_id),
  key idx_material_lesson_id (lesson_id),
  key idx_material_type (material_type),
  key idx_material_status (status)
) engine=innodb default charset=utf8mb4 comment='课程资料表';

-- ----------------------------
-- 18、作业表
-- ----------------------------
drop table if exists edu_homework;
create table edu_homework (
  homework_id    bigint(20)      not null auto_increment    comment '作业ID',
  course_id      bigint(20)      not null                   comment '课程ID',
  lesson_id      bigint(20)      default null               comment '课时ID',
  teacher_id     bigint(20)      not null                   comment '教师ID',
  title          varchar(100)    not null                   comment '作业标题',
  content        text                                      comment '作业内容',
  attachment_url varchar(500)    default null               comment '附件地址',
  start_time     datetime        default null               comment '开始时间',
  deadline       datetime        default null               comment '截止时间',
  total_score    decimal(10,2)   default 100.00             comment '总分',
  submit_count   int(11)         default 0                  comment '提交数',
  status         char(1)         default '0'                comment '状态（0草稿 1已发布 2已截止）',
  create_by      varchar(64)     default ''                 comment '创建者',
  create_time    datetime        default null               comment '创建时间',
  update_by      varchar(64)     default ''                 comment '更新者',
  update_time    datetime        default null               comment '更新时间',
  remark         varchar(500)    default null               comment '备注',
  primary key (homework_id),
  key idx_homework_course_id (course_id),
  key idx_homework_lesson_id (lesson_id),
  key idx_homework_teacher_id (teacher_id),
  key idx_homework_status (status)
) engine=innodb default charset=utf8mb4 comment='作业表';

-- ----------------------------
-- 19、作业提交表
-- ----------------------------
drop table if exists edu_homework_submit;
create table edu_homework_submit (
  submit_id      bigint(20)      not null auto_increment    comment '提交ID',
  homework_id    bigint(20)      not null                   comment '作业ID',
  student_id     bigint(20)      not null                   comment '学生ID',
  user_id        bigint(20)      default null               comment '用户ID',
  answer_content text                                      comment '提交内容',
  attachment_url varchar(500)    default null               comment '附件地址',
  submit_time    datetime        default null               comment '提交时间',
  score          decimal(10,2)   default null               comment '得分',
  grade_by       varchar(64)     default null               comment '批改人',
  grade_time     datetime        default null               comment '批改时间',
  grade_remark   varchar(500)    default null               comment '批改意见',
  status         char(1)         default '0'                comment '状态（0已提交 1已批改 2退回）',
  create_by      varchar(64)     default ''                 comment '创建者',
  create_time    datetime        default null               comment '创建时间',
  update_by      varchar(64)     default ''                 comment '更新者',
  update_time    datetime        default null               comment '更新时间',
  remark         varchar(500)    default null               comment '备注',
  primary key (submit_id),
  key idx_homework_submit_homework_id (homework_id),
  key idx_homework_submit_student_id (student_id),
  key idx_homework_submit_status (status)
) engine=innodb default charset=utf8mb4 comment='作业提交表';

-- ----------------------------
-- 20、考试表
-- ----------------------------
drop table if exists edu_exam;
create table edu_exam (
  exam_id         bigint(20)      not null auto_increment    comment '考试ID',
  course_id       bigint(20)      not null                   comment '课程ID',
  teacher_id      bigint(20)      not null                   comment '教师ID',
  exam_name       varchar(100)    not null                   comment '考试名称',
  exam_type       varchar(20)     default 'quiz'             comment '考试类型（practice练习 quiz测验 midterm期中 final期末）',
  start_time      datetime        default null               comment '开始时间',
  end_time        datetime        default null               comment '结束时间',
  duration        int(11)         default 0                  comment '考试时长（分钟）',
  total_score     decimal(10,2)   default 0.00               comment '总分',
  pass_score      decimal(10,2)   default 0.00               comment '及格分',
  question_count  int(11)         default 0                  comment '题目数',
  submit_count    int(11)         default 0                  comment '提交数',
  status          char(1)         default '0'                comment '状态（0草稿 1已发布 2已结束）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime        default null               comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime        default null               comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (exam_id),
  key idx_exam_course_id (course_id),
  key idx_exam_teacher_id (teacher_id),
  key idx_exam_type (exam_type),
  key idx_exam_status (status)
) engine=innodb default charset=utf8mb4 comment='考试表';

-- ----------------------------
-- 21、考试试题表
-- ----------------------------
drop table if exists edu_exam_question;
create table edu_exam_question (
  question_id      bigint(20)      not null auto_increment    comment '试题ID',
  exam_id          bigint(20)      not null                   comment '考试ID',
  question_type    varchar(20)     default 'single'           comment '题型（single单选 multiple多选 judge判断 short简答）',
  question_title   text            not null                   comment '题干',
  question_options text                                      comment '选项',
  answer           text                                      comment '答案',
  analysis         text                                      comment '解析',
  score            decimal(10,2)   default 0.00               comment '分值',
  sort_order       int(11)         default 0                  comment '排序',
  status           char(1)         default '0'                comment '状态（0正常 1停用）',
  create_by        varchar(64)     default ''                 comment '创建者',
  create_time      datetime        default null               comment '创建时间',
  update_by        varchar(64)     default ''                 comment '更新者',
  update_time      datetime        default null               comment '更新时间',
  remark           varchar(500)    default null               comment '备注',
  primary key (question_id),
  key idx_exam_question_exam_id (exam_id),
  key idx_exam_question_type (question_type),
  key idx_exam_question_status (status)
) engine=innodb default charset=utf8mb4 comment='考试试题表';

-- ----------------------------
-- 22、考试答题记录表
-- ----------------------------
drop table if exists edu_exam_submit;
create table edu_exam_submit (
  submit_id         bigint(20)      not null auto_increment    comment '提交ID',
  exam_id           bigint(20)      not null                   comment '考试ID',
  student_id        bigint(20)      not null                   comment '学生ID',
  user_id           bigint(20)      default null               comment '用户ID',
  answer_content    text                                      comment '答题内容',
  objective_score   decimal(10,2)   default 0.00               comment '客观题分',
  subjective_score  decimal(10,2)   default 0.00               comment '主观题分',
  total_score       decimal(10,2)   default 0.00               comment '总分',
  is_passed         char(1)         default '0'                comment '是否通过（0否 1是）',
  submit_time       datetime        default null               comment '提交时间',
  duration          int(11)         default 0                  comment '答题时长（分钟）',
  grade_by          varchar(64)     default null               comment '批改人',
  grade_time        datetime        default null               comment '批改时间',
  grade_remark      varchar(500)    default null               comment '批改意见',
  status            char(1)         default '0'                comment '状态（0已提交 1已批改 2退回）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime        default null               comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime        default null               comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (submit_id),
  key idx_exam_submit_exam_id (exam_id),
  key idx_exam_submit_student_id (student_id),
  key idx_exam_submit_status (status)
) engine=innodb default charset=utf8mb4 comment='考试答题记录表';

-- ----------------------------
-- 初始化业务数据
-- ----------------------------
insert into edu_teacher values
(1, 103, 'T2026001', '张明', '高级讲师', '硕士', 'Java后端、Spring Boot', '负责后端架构和工程实践课程。', 8, 2, 180, 4.80, '0', 'admin', sysdate(), '', null, null),
(2, 104, 'T2026002', '李薇', '金牌讲师', '硕士', '前端工程化、Vue', '长期负责前端项目实战和直播授课。', 6, 2, 160, 4.90, '0', 'admin', sysdate(), '', null, null);

insert into edu_student values
(1, 101, 'S2026001', '王一鸣', '2026级', '软件一班', '软件工程', '2026-09-01', '1', date_add(sysdate(), interval 1 year), 45, 2, '0', 'admin', sysdate(), '', null, null),
(2, 102, 'S2026002', '陈雨', '2026级', '软件二班', '计算机科学', '2026-09-01', '0', null, 20, 1, '0', 'admin', sysdate(), '', null, null);

insert into edu_classroom values
(1, '云端一号直播间', 'ROOM-001', 'virtual', 500, '线上', 'SRS推流、Web播放器、互动聊天', '适合公开直播课和大型公开课。', '0', null, 'admin', sysdate(), '', null, null),
(2, '多媒体教室A101', 'ROOM-A101', 'multimedia', 80, '教学楼A101', '投影、采集卡、无线麦克风', '适合线下录播和混合直播。', '0', null, 'admin', sysdate(), '', null, null);

insert into edu_course values
(1, 'Spring Boot直播实战', 'COURSE-JAVA-001', 1, null, null, '从若依框架出发构建企业后台。', '覆盖接口设计、权限、MyBatis和部署。', 199.00, 299.00, 'intermediate', 720, 24, 2, 1200, 4.80, 'Java,Spring Boot,后台管理', '1', '0', sysdate(), 'admin', sysdate(), '', null, null),
(2, 'Vue后台管理系统实战', 'COURSE-VUE-001', 2, null, null, '使用Vue和Element UI构建管理端。', '覆盖页面搭建、接口联调、权限按钮和表单体验。', 159.00, 259.00, 'beginner', 480, 16, 1, 980, 4.70, 'Vue,Element UI,前端', '1', '0', sysdate(), 'admin', sysdate(), '', null, null);

insert into edu_course_enroll(enroll_id, student_id, course_id, enroll_type, status, expire_time, create_time, update_time) values
(1, 1, 1, 'manual', '0', null, sysdate(), sysdate()),
(2, 1, 2, 'manual', '0', null, sysdate(), sysdate()),
(3, 2, 1, 'manual', '0', null, sysdate(), sysdate());

insert into edu_live_room values
(1, 'Spring Boot项目启动课', 'LIVE-202606-001', 1, 1, null, '直播讲解若依项目结构和业务模块落地路径。', date_add(sysdate(), interval 1 day), null, 90, 0, 0, 0, 0, 'pending', 'public', null, 'rtmp://127.0.0.1:1935/live/LIVE-202606-001', 'http://127.0.0.1:8088/live/LIVE-202606-001.m3u8', null, '1', 'admin', sysdate(), '', null, null),
(2, 'Vue管理端页面搭建', 'LIVE-202606-002', 2, 2, null, '从列表页、表单弹窗到权限按钮完整实现。', date_add(sysdate(), interval 2 day), null, 90, 0, 0, 0, 0, 'pending', 'public', null, 'rtmp://127.0.0.1:1935/live/LIVE-202606-002', 'http://127.0.0.1:8088/live/LIVE-202606-002.m3u8', null, '1', 'admin', sysdate(), '', null, null);

insert into edu_chapter(chapter_id, course_id, chapter_name, chapter_no, description, duration, lesson_count, is_free, create_time) values
(1, 1, '项目初始化与环境准备', 1, '讲解若依项目结构、启动流程和开发规范。', 90, 2, '1', sysdate()),
(2, 1, '后端业务模块开发', 2, '完成实体、Mapper、Service、Controller和权限菜单。', 120, 2, '0', sysdate()),
(3, 2, 'Vue管理端基础', 1, '熟悉Vue2、Element UI和若依前端目录。', 80, 1, '1', sysdate()),
(4, 2, '表格表单联调', 2, '完成列表查询、弹窗表单和按钮权限联调。', 100, 1, '0', sysdate());

insert into edu_video(video_id, video_name, video_code, original_name, video_url, cover_image, file_size, duration, file_ext, resolution, status, audit_by, audit_time, audit_remark, play_count, study_count, total_watch_duration, create_by, create_time) values
(1, '若依项目结构导读视频', 'VIDEO-JAVA-001', 'lesson01.mp4', 'https://video.example.com/java/lesson01.mp4', null, 188743680, 1800, 'mp4', '1920x1080', '1', 'admin', sysdate(), '审核通过', 126, 1, 1800, 'admin', sysdate()),
(2, '数据库与菜单脚本准备视频', 'VIDEO-JAVA-002', 'lesson02.mp4', 'https://video.example.com/java/lesson02.mp4', null, 220200960, 2100, 'mp4', '1920x1080', '1', 'admin', sysdate(), '审核通过', 98, 1, 900, 'admin', sysdate()),
(3, 'MyBatis XML开发视频', 'VIDEO-JAVA-003', 'lesson03.mp4', 'https://video.example.com/java/lesson03.mp4', null, 251658240, 2400, 'mp4', '1920x1080', '1', 'admin', sysdate(), '审核通过', 86, 0, 0, 'admin', sysdate()),
(4, 'Controller权限与导出视频', 'VIDEO-JAVA-004', 'lesson04.mp4', 'https://video.example.com/java/lesson04.mp4', null, 220200960, 2100, 'mp4', '1920x1080', '1', 'admin', sysdate(), '审核通过', 74, 0, 0, 'admin', sysdate()),
(5, 'Element UI列表页视频', 'VIDEO-VUE-001', 'lesson01.mp4', 'https://video.example.com/vue/lesson01.mp4', null, 188743680, 1800, 'mp4', '1920x1080', '1', 'admin', sysdate(), '审核通过', 110, 1, 1200, 'admin', sysdate()),
(6, '弹窗表单与接口联调视频', 'VIDEO-VUE-002', 'lesson02.mp4', 'https://video.example.com/vue/lesson02.mp4', null, 251658240, 2400, 'mp4', '1920x1080', '0', '', null, null, 92, 0, 0, 'admin', sysdate());

insert into edu_video_upload_record(upload_id, video_id, original_name, file_name, file_url, file_size, file_ext, upload_status, create_by, create_time) values
(1, 1, 'lesson01.mp4', '/profile/upload/2026/06/19/lesson01_001.mp4', 'https://video.example.com/java/lesson01.mp4', 188743680, 'mp4', '1', 'admin', sysdate()),
(2, 2, 'lesson02.mp4', '/profile/upload/2026/06/19/lesson02_001.mp4', 'https://video.example.com/java/lesson02.mp4', 220200960, 'mp4', '1', 'admin', sysdate()),
(3, 6, 'lesson02.mp4', '/profile/upload/2026/06/19/vue_lesson02_001.mp4', 'https://video.example.com/vue/lesson02.mp4', 251658240, 'mp4', '1', 'admin', sysdate());

insert into edu_lesson(lesson_id, chapter_id, course_id, lesson_name, lesson_no, lesson_type, video_id, video_url, video_duration, description, is_free, status, view_count, create_time) values
(1, 1, 1, '若依项目结构导读', 1, 'video', 1, 'https://video.example.com/java/lesson01.mp4', 1800, '了解多模块工程和后台启动入口。', '1', '0', 126, sysdate()),
(2, 1, 1, '数据库与菜单脚本准备', 2, 'video', 2, 'https://video.example.com/java/lesson02.mp4', 2100, '导入基础SQL并配置教育业务菜单。', '1', '0', 98, sysdate()),
(3, 2, 1, 'MyBatis XML开发', 1, 'video', 3, 'https://video.example.com/java/lesson03.mp4', 2400, '使用XML完成业务查询和关联字段。', '0', '0', 86, sysdate()),
(4, 2, 1, 'Controller权限与导出', 2, 'video', 4, 'https://video.example.com/java/lesson04.mp4', 2100, '完成权限标识、日志和Excel导出。', '0', '0', 74, sysdate()),
(5, 3, 2, 'Element UI列表页', 1, 'video', 5, 'https://video.example.com/vue/lesson01.mp4', 1800, '完成查询表单、表格和分页。', '1', '0', 110, sysdate()),
(6, 4, 2, '弹窗表单与接口联调', 1, 'video', null, 'https://video.example.com/vue/lesson02.mp4', 2400, '完成新增修改删除和下拉选项联动。', '0', '0', 92, sysdate());

insert into edu_study_record(record_id, student_id, course_id, lesson_id, study_duration, progress, last_position, is_completed, study_count, last_study_time, create_time, update_time) values
(1, 1, 1, 1, 1800, 100.00, 1800, '1', 2, sysdate(), sysdate(), sysdate()),
(2, 1, 1, 2, 900, 42.86, 900, '0', 1, sysdate(), sysdate(), sysdate()),
(3, 2, 2, 5, 1200, 66.67, 1200, '0', 1, sysdate(), sysdate(), sysdate());

insert into edu_video_watch_record(watch_id, video_id, course_id, lesson_id, student_id, user_id, play_time, watch_duration, progress, last_position, is_completed, device_type, ip_address, create_time, update_time) values
(1, 1, 1, 1, 1, 101, sysdate(), 1800, 100.00, 1800, '1', 'pc', '192.168.1.21', sysdate(), sysdate()),
(2, 2, 1, 2, 1, 101, sysdate(), 900, 42.86, 900, '0', 'pc', '192.168.1.21', sysdate(), sysdate()),
(3, 5, 2, 5, 2, 102, sysdate(), 1200, 66.67, 1200, '0', 'mobile', '192.168.1.22', sysdate(), sysdate());

insert into edu_course_comment(comment_id, course_id, student_id, parent_id, content, rating, like_count, reply_count, status, create_time, update_time) values
(1, 1, 1, 0, '课程结构讲得很清楚，适合跟着项目一步步做。', 5, 8, 1, '0', sysdate(), null),
(2, 1, 2, 1, '同感，MyBatis XML那一节很实用。', 5, 3, 0, '0', sysdate(), null),
(3, 2, 2, 0, '前端页面搭建节奏适中，表单联动讲得比较细。', 4, 5, 0, '0', sysdate(), null);

insert into edu_course_favorite(favorite_id, student_id, course_id, create_time) values
(1, 1, 1, sysdate()),
(2, 1, 2, sysdate()),
(3, 2, 2, sysdate());

insert into edu_classroom_booking(booking_id, classroom_id, course_id, teacher_id, booking_date, start_time, end_time, purpose, status, remark, create_by, create_time, update_time) values
(1, 1, 1, 1, date_add(curdate(), interval 1 day), '09:00:00', '10:30:00', 'Spring Boot直播课', '0', '提前30分钟检查推流地址。', 'admin', sysdate(), null),
(2, 2, 2, 2, date_add(curdate(), interval 2 day), '14:00:00', '15:30:00', 'Vue项目录播', '0', '需准备投影和采集卡。', 'admin', sysdate(), null);

insert into edu_live_record(record_id, room_id, student_id, user_id, join_time, leave_time, watch_duration, device_type, ip_address, create_time) values
(1, 1, 1, 101, date_sub(sysdate(), interval 90 minute), date_sub(sysdate(), interval 30 minute), 3600, 'pc', '192.168.1.21', sysdate()),
(2, 1, 2, 102, date_sub(sysdate(), interval 80 minute), null, 0, 'mobile', '192.168.1.22', sysdate()),
(3, 2, 1, 101, date_sub(sysdate(), interval 1 day), date_add(date_sub(sysdate(), interval 1 day), interval 45 minute), 2700, 'tablet', '192.168.1.23', sysdate());

insert into edu_live_replay(replay_id, room_id, course_id, teacher_id, title, replay_url, cover_image, duration, file_size, view_count, status, publish_time, create_by, create_time) values
(1, 1, 1, 1, 'Spring Boot项目启动课回放', 'http://127.0.0.1/live/record/java001.mp4', null, 5400, 734003200, 36, '1', sysdate(), 'admin', sysdate()),
(2, 2, 2, 2, 'Vue管理端页面搭建回放', 'http://127.0.0.1/live/record/vue001.mp4', null, 4800, 650117120, 28, '0', null, 'admin', sysdate());

insert into edu_live_chat_message(message_id, room_id, user_id, student_id, sender_name, sender_type, message_type, content, status, ip_address, create_by, create_time) values
(1, 1, 101, 1, '王一鸣', 'student', 'text', '老师，这节课后面会讲接口权限吗？', '0', '192.168.1.21', 'system', sysdate()),
(2, 1, 102, 2, '陈雨', 'student', 'text', '课程结构讲得很清楚。', '0', '192.168.1.22', 'system', sysdate()),
(3, 2, 101, 1, '王一鸣', 'student', 'text', '前端页面搭建节奏可以。', '0', '192.168.1.23', 'system', sysdate());

insert into edu_live_mute(mute_id, room_id, user_id, student_id, target_name, mute_reason, start_time, end_time, status, create_by, create_time) values
(1, 1, 102, 2, '陈雨', '课堂演示用禁言记录，可在后台解除。', date_sub(sysdate(), interval 10 minute), date_add(sysdate(), interval 20 minute), '0', 'admin', sysdate());

insert into edu_course_material(material_id, course_id, lesson_id, material_name, material_type, file_url, file_size, download_count, is_free, status, create_by, create_time) values
(1, 1, 1, '若依项目结构导读课件', 'doc', 'https://resource.example.com/java/lesson01.pdf', 1048576, 12, '1', '0', 'admin', sysdate()),
(2, 1, 2, '数据库与菜单脚本清单', 'doc', 'https://resource.example.com/java/sql-checklist.pdf', 524288, 8, '1', '0', 'admin', sysdate()),
(3, 2, 5, 'Element UI表格表单示例', 'zip', 'https://resource.example.com/vue/element-demo.zip', 2097152, 5, '0', '0', 'admin', sysdate());

insert into edu_homework(homework_id, course_id, lesson_id, teacher_id, title, content, attachment_url, start_time, deadline, total_score, submit_count, status, create_by, create_time) values
(1, 1, 1, 1, '若依项目结构梳理', '请画出 ruoyi-admin、ruoyi-system、ruoyi-framework 的调用关系，并说明教育模块代码放置位置。', 'https://resource.example.com/homework/ruoyi-structure.docx', sysdate(), date_add(sysdate(), interval 7 day), 100.00, 2, '1', 'admin', sysdate()),
(2, 2, 5, 2, 'Element UI列表页练习', '完成一个带筛选、分页、新增和修改弹窗的管理页面。', 'https://resource.example.com/homework/element-list.docx', sysdate(), date_add(sysdate(), interval 10 day), 100.00, 1, '1', 'admin', sysdate());

insert into edu_homework_submit(submit_id, homework_id, student_id, user_id, answer_content, attachment_url, submit_time, score, grade_by, grade_time, grade_remark, status, create_by, create_time) values
(1, 1, 1, 101, '已整理项目结构图，说明 Controller 在 ruoyi-admin，业务实现主要在 ruoyi-system。', 'https://resource.example.com/submit/wang-structure.docx', date_sub(sysdate(), interval 1 day), 92.00, '张明', sysdate(), '结构清晰，权限链路再补充一点。', '1', 'admin', sysdate()),
(2, 1, 2, 102, '补充了多模块依赖关系和数据库脚本执行顺序。', 'https://resource.example.com/submit/chen-structure.docx', sysdate(), null, null, null, null, '0', 'admin', sysdate()),
(3, 2, 2, 102, '完成课程资料管理页的列表和弹窗。', 'https://resource.example.com/submit/chen-element.zip', sysdate(), 88.00, '李薇', sysdate(), '按钮权限写法正确，表单校验可再完善。', '1', 'admin', sysdate());

insert into edu_exam(exam_id, course_id, teacher_id, exam_name, exam_type, start_time, end_time, duration, total_score, pass_score, question_count, submit_count, status, create_by, create_time) values
(1, 1, 1, 'Spring Boot基础测验', 'quiz', date_add(sysdate(), interval 1 day), date_add(date_add(sysdate(), interval 1 day), interval 90 minute), 90, 20.00, 12.00, 3, 2, '1', 'admin', sysdate()),
(2, 2, 2, 'Vue管理端阶段练习', 'practice', date_add(sysdate(), interval 2 day), date_add(date_add(sysdate(), interval 2 day), interval 60 minute), 60, 10.00, 6.00, 1, 0, '1', 'admin', sysdate());

insert into edu_exam_question(question_id, exam_id, question_type, question_title, question_options, answer, analysis, score, sort_order, status, create_by, create_time) values
(1, 1, 'single', '若依后台业务 Controller 通常放在哪个模块？', 'A. ruoyi-admin\nB. ruoyi-system\nC. ruoyi-ui\nD. ruoyi-quartz', 'A', '当前项目 Controller 放在 ruoyi-admin，业务实体和服务在 ruoyi-system。', 5.00, 1, '0', 'admin', sysdate()),
(2, 1, 'judge', '当前项目使用 MyBatis XML，不是 MyBatis-Plus。', '正确\n错误', '正确', '项目沿用若依原生 MyBatis Mapper 与 XML 风格。', 5.00, 2, '0', 'admin', sysdate()),
(3, 1, 'short', '简述新增教育模块菜单权限需要补充哪些内容。', null, '业务菜单、按钮权限、角色授权，以及对应前端路由组件路径。', '回答包含菜单、按钮、角色授权和前端路径即可。', 10.00, 3, '0', 'admin', sysdate()),
(4, 2, 'short', '说明一个 Element UI 管理页通常包含哪些交互。', null, '查询表单、列表表格、分页、新增修改弹窗、删除确认、导出按钮。', '结合若依 CRUD 页面风格回答。', 10.00, 1, '0', 'admin', sysdate());

insert into edu_exam_submit(submit_id, exam_id, student_id, user_id, answer_content, objective_score, subjective_score, total_score, is_passed, submit_time, duration, grade_by, grade_time, grade_remark, status, create_by, create_time) values
(1, 1, 1, 101, '{"1":"A","2":"正确","3":"菜单、按钮权限和角色授权都要补齐"}', 10.00, 8.00, 18.00, '1', sysdate(), 42, '张明', sysdate(), '回答比较完整。', '1', 'admin', sysdate()),
(2, 1, 2, 102, '{"1":"A","2":"正确","3":"需要配置权限"}', 10.00, 0.00, 10.00, '0', sysdate(), 35, null, null, null, '0', 'admin', sysdate());

-- ----------------------------
-- 直播课堂菜单
-- ----------------------------
insert into sys_menu values('2000', '直播课堂', '0', '5', 'education', null, '', '', 1, 0, 'M', '0', '0', '', 'education', 'admin', sysdate(), '', null, '直播课堂目录');
insert into sys_menu values('2001', '学生管理', '2000', '1', 'student', 'education/user/student/index', '', '', 1, 0, 'C', '0', '0', 'education:student:list', 'people', 'admin', sysdate(), '', null, '学生管理菜单');
insert into sys_menu values('2002', '教师管理', '2000', '2', 'teacher', 'education/user/teacher/index', '', '', 1, 0, 'C', '0', '0', 'education:teacher:list', 'peoples', 'admin', sysdate(), '', null, '教师管理菜单');
insert into sys_menu values('2003', '课程管理', '2000', '3', 'course', 'education/course/index', '', '', 1, 0, 'C', '0', '0', 'education:course:list', 'education', 'admin', sysdate(), '', null, '课程管理菜单');
insert into sys_menu values('2004', '教室管理', '2000', '4', 'classroom', 'education/classroom/index', '', '', 1, 0, 'C', '0', '0', 'education:classroom:list', 'component', 'admin', sysdate(), '', null, '教室管理菜单');
insert into sys_menu values('2005', '直播间管理', '2000', '5', 'liveRoom', 'education/live/liveRoom/index', '', '', 1, 0, 'C', '0', '0', 'education:live:list', 'online', 'admin', sysdate(), '', null, '直播间管理菜单');
insert into sys_menu values('2060', '章节管理', '2000', '6', 'chapter', 'education/course/chapter/index', '', '', 1, 0, 'C', '0', '0', 'education:chapter:list', 'tree', 'admin', sysdate(), '', null, '章节管理菜单');
insert into sys_menu values('2061', '课时管理', '2000', '7', 'lesson', 'education/course/lesson/index', '', '', 1, 0, 'C', '0', '0', 'education:lesson:list', 'list', 'admin', sysdate(), '', null, '课时管理菜单');
insert into sys_menu values('2062', '学习记录', '2000', '8', 'studyRecord', 'education/course/studyRecord/index', '', '', 1, 0, 'C', '0', '0', 'education:studyRecord:list', 'time-range', 'admin', sysdate(), '', null, '学习记录菜单');
insert into sys_menu values('2063', '课程评论', '2000', '9', 'comment', 'education/user/comment/index', '', '', 1, 0, 'C', '0', '0', 'education:comment:list', 'message', 'admin', sysdate(), '', null, '课程评论菜单');
insert into sys_menu values('2064', '课程收藏', '2000', '10', 'favorite', 'education/user/favorite/index', '', '', 1, 0, 'C', '0', '0', 'education:favorite:list', 'star', 'admin', sysdate(), '', null, '课程收藏菜单');
insert into sys_menu values('2065', '教室预订', '2000', '11', 'booking', 'education/classroom/booking/index', '', '', 1, 0, 'C', '0', '0', 'education:booking:list', 'date', 'admin', sysdate(), '', null, '教室预订菜单');
insert into sys_menu values('2066', '直播记录', '2000', '12', 'liveRecord', 'education/live/liveRecord/index', '', '', 1, 0, 'C', '0', '0', 'education:liveRecord:list', 'log', 'admin', sysdate(), '', null, '直播记录菜单');
insert into sys_menu values('2067', '报名管理', '2000', '13', 'enroll', 'education/enroll/index', '', '', 1, 0, 'C', '1', '0', 'education:enroll:list', 'user', 'admin', sysdate(), '', null, '课程报名隐藏菜单');
insert into sys_menu values('2068', '数据统计', '2000', '14', 'statistics', 'education/statistics/index', '', '', 1, 0, 'C', '1', '0', 'education:statistics:list', 'chart', 'admin', sysdate(), '', null, '教学统计隐藏菜单');
insert into sys_menu values('2069', '直播回放', '2000', '15', 'replay', 'education/live/replay/index', '', '', 1, 0, 'C', '0', '0', 'education:replay:list', 'online', 'admin', sysdate(), '', null, '直播回放菜单');
insert into sys_menu values('2180', '视频资源', '2000', '16', 'video', 'education/course/video/index', '', '', 1, 0, 'C', '0', '0', 'education:video:list', 'education', 'admin', sysdate(), '', null, '视频资源菜单');
insert into sys_menu values('2181', '上传记录', '2000', '17', 'videoUpload', 'education/course/videoUpload/index', '', '', 1, 0, 'C', '0', '0', 'education:videoUpload:list', 'log', 'admin', sysdate(), '', null, '视频上传记录菜单');
insert into sys_menu values('2182', '播放统计', '2000', '18', 'videoWatch', 'education/course/videoWatch/index', '', '', 1, 0, 'C', '0', '0', 'education:videoWatch:list', 'chart', 'admin', sysdate(), '', null, '视频播放统计菜单');
insert into sys_menu values('2200', '聊天记录', '2000', '19', 'liveChat', 'education/live/liveChat/index', '', '', 1, 0, 'C', '0', '0', 'education:liveChat:list', 'message', 'admin', sysdate(), '', null, '直播聊天记录菜单');
insert into sys_menu values('2201', '禁言管理', '2000', '20', 'liveMute', 'education/live/liveMute/index', '', '', 1, 0, 'C', '0', '0', 'education:liveMute:list', 'lock', 'admin', sysdate(), '', null, '直播禁言管理菜单');
insert into sys_menu values('2220', '课程资料', '2000', '21', 'material', 'education/course/material/index', '', '', 1, 0, 'C', '0', '0', 'education:material:list', 'documentation', 'admin', sysdate(), '', null, '课程资料菜单');
insert into sys_menu values('2221', '作业管理', '2000', '22', 'homework', 'education/resource/homework/index', '', '', 1, 0, 'C', '0', '0', 'education:homework:list', 'form', 'admin', sysdate(), '', null, '作业管理菜单');
insert into sys_menu values('2222', '作业提交', '2000', '23', 'homeworkSubmit', 'education/resource/homeworkSubmit/index', '', '', 1, 0, 'C', '0', '0', 'education:homeworkSubmit:list', 'edit', 'admin', sysdate(), '', null, '作业提交菜单');
insert into sys_menu values('2223', '考试管理', '2000', '24', 'exam', 'education/resource/exam/index', '', '', 1, 0, 'C', '0', '0', 'education:exam:list', 'education', 'admin', sysdate(), '', null, '考试管理菜单');
insert into sys_menu values('2224', '试题管理', '2000', '25', 'examQuestion', 'education/resource/examQuestion/index', '', '', 1, 0, 'C', '0', '0', 'education:examQuestion:list', 'question', 'admin', sysdate(), '', null, '试题管理菜单');
insert into sys_menu values('2225', '答题记录', '2000', '26', 'examSubmit', 'education/resource/examSubmit/index', '', '', 1, 0, 'C', '0', '0', 'education:examSubmit:list', 'log', 'admin', sysdate(), '', null, '答题记录菜单');

-- 用户端第一阶段页面菜单
insert into sys_menu values('2150', '学生端', '0', '6', 'portal', null, '', '', 1, 0, 'M', '0', '0', '', 'education', 'admin', sysdate(), '', null, '学生端页面目录');
insert into sys_menu values('2151', '课程中心', '2150', '1', 'course', 'portal/student/course/index', '', '', 1, 0, 'C', '0', '0', 'portal:student:course', 'education', 'admin', sysdate(), '', null, '学生端课程中心');
insert into sys_menu values('2152', '课程详情', '2150', '2', 'course-detail', 'portal/student/course/detail', '', '', 1, 0, 'C', '1', '0', 'portal:student:course', 'education', 'admin', sysdate(), '', null, '学生端课程详情隐藏路由');
insert into sys_menu values('2153', '直播列表', '2150', '3', 'live', 'portal/student/live/index', '', '', 1, 0, 'C', '0', '0', 'portal:student:live', 'online', 'admin', sysdate(), '', null, '学生端直播列表');
insert into sys_menu values('2154', '直播观看', '2150', '4', 'live-room', 'portal/student/live/room', '', '', 1, 0, 'C', '1', '0', 'portal:student:live', 'online', 'admin', sysdate(), '', null, '学生端直播观看隐藏路由');
insert into sys_menu values('2155', '我的学习', '2150', '5', 'study', 'portal/student/study/index', '', '', 1, 0, 'C', '0', '0', 'portal:student:study', 'time-range', 'admin', sysdate(), '', null, '学生端学习中心');
insert into sys_menu values('2160', '教师端', '0', '7', 'teacherPortal', null, '', '', 1, 0, 'M', '0', '0', '', 'peoples', 'admin', sysdate(), '', null, '教师端页面目录');
insert into sys_menu values('2161', '我的课程', '2160', '1', 'course', 'portal/teacher/course/index', '', '', 1, 0, 'C', '0', '0', 'portal:teacher:course', 'education', 'admin', sysdate(), '', null, '教师端课程');
insert into sys_menu values('2162', '我的直播', '2160', '2', 'live', 'portal/teacher/live/index', '', '', 1, 0, 'C', '0', '0', 'portal:teacher:live', 'online', 'admin', sysdate(), '', null, '教师端直播');
insert into sys_menu values('2163', '直播控制台', '2160', '3', 'live-control', 'portal/teacher/live/control', '', '', 1, 0, 'C', '1', '0', 'portal:teacher:live', 'online', 'admin', sysdate(), '', null, '教师端直播控制隐藏路由');

-- 学生管理按钮
insert into sys_menu values('2010', '学生查询', '2001', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:student:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2011', '学生新增', '2001', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:student:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2012', '学生修改', '2001', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:student:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2013', '学生删除', '2001', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:student:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2014', '学生导出', '2001', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:student:export', '#', 'admin', sysdate(), '', null, '');

-- 教师管理按钮
insert into sys_menu values('2020', '教师查询', '2002', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:teacher:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2021', '教师新增', '2002', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:teacher:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2022', '教师修改', '2002', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:teacher:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2023', '教师删除', '2002', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:teacher:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2024', '教师导出', '2002', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:teacher:export', '#', 'admin', sysdate(), '', null, '');

-- 课程管理按钮
insert into sys_menu values('2030', '课程查询', '2003', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:course:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2031', '课程新增', '2003', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:course:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2032', '课程修改', '2003', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:course:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2033', '课程删除', '2003', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:course:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2034', '课程导出', '2003', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:course:export', '#', 'admin', sysdate(), '', null, '');

-- 教室管理按钮
insert into sys_menu values('2040', '教室查询', '2004', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:classroom:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2041', '教室新增', '2004', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:classroom:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2042', '教室修改', '2004', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:classroom:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2043', '教室删除', '2004', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:classroom:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2044', '教室导出', '2004', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:classroom:export', '#', 'admin', sysdate(), '', null, '');

-- 直播间管理按钮
insert into sys_menu values('2050', '直播查询', '2005', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2051', '直播新增', '2005', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2052', '直播修改', '2005', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2053', '直播删除', '2005', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2054', '直播导出', '2005', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2055', '开始直播', '2005', '6', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:start', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2056', '结束直播', '2005', '7', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:end', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2057', '暂停直播', '2005', '8', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:pause', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2058', '恢复直播', '2005', '9', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:resume', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2059', '生成地址', '2005', '10', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:stream', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2290', '取消直播', '2005', '11', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:live:cancel', '#', 'admin', sysdate(), '', null, '');

-- 章节管理按钮
insert into sys_menu values('2070', '章节查询', '2060', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:chapter:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2071', '章节新增', '2060', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:chapter:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2072', '章节修改', '2060', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:chapter:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2073', '章节删除', '2060', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:chapter:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2074', '章节导出', '2060', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:chapter:export', '#', 'admin', sysdate(), '', null, '');

-- 课时管理按钮
insert into sys_menu values('2080', '课时查询', '2061', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:lesson:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2081', '课时新增', '2061', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:lesson:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2082', '课时修改', '2061', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:lesson:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2083', '课时删除', '2061', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:lesson:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2084', '课时导出', '2061', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:lesson:export', '#', 'admin', sysdate(), '', null, '');

-- 学习记录按钮
insert into sys_menu values('2090', '学习记录查询', '2062', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:studyRecord:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2091', '学习记录新增', '2062', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:studyRecord:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2092', '学习记录修改', '2062', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:studyRecord:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2093', '学习记录删除', '2062', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:studyRecord:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2094', '学习记录导出', '2062', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:studyRecord:export', '#', 'admin', sysdate(), '', null, '');

-- 课程评论按钮
insert into sys_menu values('2100', '评论查询', '2063', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:comment:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2101', '评论新增', '2063', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:comment:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2102', '评论修改', '2063', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:comment:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2103', '评论删除', '2063', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:comment:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2104', '评论导出', '2063', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:comment:export', '#', 'admin', sysdate(), '', null, '');

-- 课程收藏按钮
insert into sys_menu values('2110', '收藏查询', '2064', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:favorite:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2111', '收藏新增', '2064', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:favorite:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2112', '收藏修改', '2064', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:favorite:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2113', '收藏删除', '2064', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:favorite:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2114', '收藏导出', '2064', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:favorite:export', '#', 'admin', sysdate(), '', null, '');

-- 教室预订按钮
insert into sys_menu values('2120', '预订查询', '2065', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:booking:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2121', '预订新增', '2065', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:booking:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2122', '预订修改', '2065', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:booking:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2123', '预订删除', '2065', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:booking:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2124', '预订导出', '2065', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:booking:export', '#', 'admin', sysdate(), '', null, '');

-- 直播记录按钮
insert into sys_menu values('2130', '直播记录查询', '2066', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveRecord:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2131', '直播记录新增', '2066', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveRecord:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2132', '直播记录修改', '2066', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveRecord:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2133', '直播记录删除', '2066', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveRecord:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2134', '直播记录导出', '2066', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveRecord:export', '#', 'admin', sysdate(), '', null, '');

-- 直播回放按钮
insert into sys_menu values('2170', '回放查询', '2069', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:replay:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2171', '回放新增', '2069', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:replay:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2172', '回放修改', '2069', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:replay:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2173', '回放删除', '2069', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:replay:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2174', '回放导出', '2069', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:replay:export', '#', 'admin', sysdate(), '', null, '');

-- 视频资源按钮
insert into sys_menu values('2183', '视频查询', '2180', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2184', '视频新增', '2180', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2185', '视频修改', '2180', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2186', '视频删除', '2180', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2187', '视频导出', '2180', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:export', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2188', '视频上传', '2180', '6', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:upload', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2189', '视频审核', '2180', '7', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:video:audit', '#', 'admin', sysdate(), '', null, '');

-- 视频上传记录按钮
insert into sys_menu values('2190', '上传记录查询', '2181', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:videoUpload:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2191', '上传记录删除', '2181', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:videoUpload:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2192', '上传记录导出', '2181', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:videoUpload:export', '#', 'admin', sysdate(), '', null, '');

-- 视频播放统计按钮
insert into sys_menu values('2193', '播放统计查询', '2182', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:videoWatch:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2194', '播放统计删除', '2182', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:videoWatch:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2195', '播放统计导出', '2182', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:videoWatch:export', '#', 'admin', sysdate(), '', null, '');

-- 聊天记录按钮
insert into sys_menu values('2202', '聊天记录查询', '2200', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveChat:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2203', '聊天记录修改', '2200', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveChat:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2204', '聊天记录删除', '2200', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveChat:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2205', '聊天记录导出', '2200', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveChat:export', '#', 'admin', sysdate(), '', null, '');

-- 禁言管理按钮
insert into sys_menu values('2210', '禁言查询', '2201', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveMute:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2211', '禁言新增', '2201', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveMute:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2212', '禁言修改', '2201', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveMute:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2213', '禁言删除', '2201', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveMute:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2214', '禁言导出', '2201', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:liveMute:export', '#', 'admin', sysdate(), '', null, '');

-- 课程资料按钮
insert into sys_menu values('2230', '资料查询', '2220', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:material:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2231', '资料新增', '2220', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:material:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2232', '资料修改', '2220', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:material:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2233', '资料删除', '2220', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:material:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2234', '资料导出', '2220', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:material:export', '#', 'admin', sysdate(), '', null, '');

-- 作业管理按钮
insert into sys_menu values('2240', '作业查询', '2221', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homework:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2241', '作业新增', '2221', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homework:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2242', '作业修改', '2221', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homework:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2243', '作业删除', '2221', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homework:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2244', '作业导出', '2221', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homework:export', '#', 'admin', sysdate(), '', null, '');

-- 作业提交按钮
insert into sys_menu values('2250', '提交查询', '2222', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homeworkSubmit:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2251', '提交新增', '2222', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homeworkSubmit:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2252', '提交修改', '2222', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homeworkSubmit:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2253', '提交删除', '2222', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homeworkSubmit:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2254', '提交导出', '2222', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:homeworkSubmit:export', '#', 'admin', sysdate(), '', null, '');

-- 考试管理按钮
insert into sys_menu values('2260', '考试查询', '2223', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:exam:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2261', '考试新增', '2223', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:exam:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2262', '考试修改', '2223', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:exam:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2263', '考试删除', '2223', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:exam:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2264', '考试导出', '2223', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:exam:export', '#', 'admin', sysdate(), '', null, '');

-- 试题管理按钮
insert into sys_menu values('2270', '试题查询', '2224', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examQuestion:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2271', '试题新增', '2224', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examQuestion:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2272', '试题修改', '2224', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examQuestion:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2273', '试题删除', '2224', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examQuestion:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2274', '试题导出', '2224', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examQuestion:export', '#', 'admin', sysdate(), '', null, '');

-- 答题记录按钮
insert into sys_menu values('2280', '答题查询', '2225', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examSubmit:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2281', '答题新增', '2225', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examSubmit:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2282', '答题修改', '2225', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examSubmit:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2283', '答题删除', '2225', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examSubmit:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2284', '答题导出', '2225', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:examSubmit:export', '#', 'admin', sysdate(), '', null, '');

-- 报名管理按钮（隐藏菜单权限）
insert into sys_menu values('2140', '报名查询', '2067', '1', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:enroll:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2141', '报名新增', '2067', '2', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:enroll:add', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2142', '报名修改', '2067', '3', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:enroll:edit', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2143', '报名删除', '2067', '4', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:enroll:remove', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2144', '报名导出', '2067', '5', '#', '', '', '', 1, 0, 'F', '0', '0', 'education:enroll:export', '#', 'admin', sysdate(), '', null, '');

-- 学生/教师演示角色
insert into sys_role(role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, remark) values
(100, '学生', 'student', 100, '1', 1, 1, '0', '0', 'admin', sysdate(), '学生端演示角色'),
(101, '教师', 'teacher', 101, '1', 1, 1, '0', '0', 'admin', sysdate(), '教师端演示角色');

-- 学生/教师演示账号，默认密码 123456
insert into sys_user(user_id, dept_id, user_name, nick_name, user_type, email, phonenumber, sex, avatar, password, status, del_flag, create_by, create_time, remark) values
(101, 103, 'S2026001', '王一鸣', '00', 'wangyiming@example.com', '13800001001', '0', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', 'admin', sysdate(), '学生端演示账号'),
(102, 103, 'S2026002', '陈雨', '00', 'chenyu@example.com', '13800001002', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', 'admin', sysdate(), '学生端演示账号'),
(103, 103, 'T2026001', '张明', '00', 'zhangming@example.com', '13800002001', '0', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', 'admin', sysdate(), '教师端演示账号'),
(104, 103, 'T2026002', '李薇', '00', 'liwei@example.com', '13800002002', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', 'admin', sysdate(), '教师端演示账号');

insert into sys_user_role(user_id, role_id) values
(101, 100),
(102, 100),
(103, 101),
(104, 101);

-- 学生/教师角色授权用户端菜单
insert into sys_role_menu(role_id, menu_id) values
(100, 2150),
(100, 2151),
(100, 2152),
(100, 2153),
(100, 2154),
(100, 2155),
(101, 2160),
(101, 2161),
(101, 2162),
(101, 2163);

-- 普通角色授权直播课堂菜单
insert into sys_role_menu(role_id, menu_id)
select 2, menu_id from sys_menu where menu_id between 2000 and 2299;

