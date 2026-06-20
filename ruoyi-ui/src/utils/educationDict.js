export const EDUCATION_DICT = {
  courseStatus: {
    '0': '草稿',
    '1': '已发布',
    '2': '已下架'
  },
  courseStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'danger'
  },
  courseLevel: {
    beginner: '入门',
    intermediate: '进阶',
    advanced: '高级'
  },
  studentMemberLevel: {
    '0': '普通',
    '1': 'VIP',
    '2': 'SVIP'
  },
  studentMemberLevelTag: {
    '0': 'info',
    '1': 'warning',
    '2': 'success'
  },
  liveStatus: {
    pending: '未开始',
    living: '直播中',
    paused: '已暂停',
    ended: '已结束',
    cancelled: '已取消'
  },
  liveStatusTag: {
    pending: 'info',
    living: 'success',
    paused: 'warning',
    ended: '',
    cancelled: 'danger'
  },
  liveType: {
    public: '公开',
    private: '私有',
    password: '密码'
  },
  lessonType: {
    video: '视频',
    audio: '音频',
    live: '直播',
    text: '图文'
  },
  materialType: {
    doc: '文档',
    video: '视频',
    audio: '音频',
    image: '图片',
    zip: '压缩包',
    link: '链接',
    other: '其他'
  },
  examType: {
    practice: '练习',
    quiz: '测验',
    midterm: '期中',
    final: '期末'
  },
  questionType: {
    single: '单选',
    multiple: '多选',
    judge: '判断',
    fill: '填空',
    answer: '问答',
    short: '简答'
  },
  senderType: {
    student: '学生',
    teacher: '教师',
    admin: '管理员',
    system: '系统'
  },
  deviceType: {
    pc: 'PC',
    mobile: '手机',
    tablet: '平板',
    other: '其他'
  },
  classroomType: {
    virtual: '虚拟直播间',
    normal: '普通教室',
    multimedia: '多媒体',
    laboratory: '实验室'
  },
  classroomStatus: {
    '0': '正常',
    '1': '维修中',
    '2': '已停用'
  },
  classroomStatusTag: {
    '0': 'success',
    '1': 'warning',
    '2': 'danger'
  },
  homeworkStatus: {
    '0': '草稿',
    '1': '已发布',
    '2': '已截止'
  },
  homeworkStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'warning'
  },
  homeworkSubmitStatus: {
    '0': '已提交',
    '1': '已批改',
    '2': '退回'
  },
  homeworkSubmitStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'warning'
  },
  examStatus: {
    '0': '草稿',
    '1': '已发布',
    '2': '已结束'
  },
  examStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'warning'
  },
  examSubmitStatus: {
    '0': '已提交',
    '1': '已批改',
    '2': '退回'
  },
  examSubmitStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'warning'
  },
  videoStatus: {
    '0': '待审核',
    '1': '已通过',
    '2': '已拒绝',
    '3': '已下架'
  },
  videoStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'danger',
    '3': 'warning'
  },
  videoUploadStatus: {
    '0': '上传中',
    '1': '成功',
    '2': '失败'
  },
  videoUploadStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'danger'
  },
  liveMuteStatus: {
    '0': '生效',
    '1': '解除',
    '2': '过期'
  },
  liveMuteStatusTag: {
    '0': 'danger',
    '1': 'info',
    '2': 'warning'
  },
  replayStatus: {
    '0': '待发布',
    '1': '已发布',
    '2': '已下架'
  },
  replayStatusTag: {
    '0': 'info',
    '1': 'success',
    '2': 'warning'
  }
}

export function educationText(dictName, value, fallback = '') {
  const dict = EDUCATION_DICT[dictName] || {}
  return Object.prototype.hasOwnProperty.call(dict, value) ? dict[value] : (fallback || value || '')
}

export function educationTag(dictName, value, fallback = '') {
  const dict = EDUCATION_DICT[dictName] || {}
  return Object.prototype.hasOwnProperty.call(dict, value) ? dict[value] : fallback
}
