<template>
  <el-card class="detail-card" shadow="never" v-loading="loading">
    <el-row :gutter="20">
      <el-col :xs="24" :md="16">
        <h2>{{ course.courseName }}</h2>
        <p class="summary">{{ course.description || course.introduction || '暂无课程描述' }}</p>
        <div class="meta-line">
          <el-tag size="mini" :type="course.isFree === '1' ? 'success' : 'info'">{{ course.isFree === '1' ? '免费课程' : '授权课程' }}</el-tag>
          <span>教师：{{ course.teacherName || '-' }}</span>
          <span>课时：{{ course.lessonCount || 0 }}</span>
          <span>评分：{{ course.rating || 0 }}</span>
        </div>
      </el-col>
      <el-col :xs="24" :md="8">
        <div class="action-panel">
          <el-button type="primary" icon="el-icon-circle-plus-outline" @click="$emit('enroll')">报名课程</el-button>
          <el-button :type="favoriteInfo.favorited ? 'warning' : 'default'" :icon="favoriteInfo.favorited ? 'el-icon-star-on' : 'el-icon-star-off'" @click="$emit('toggle-favorite')">
            {{ favoriteInfo.favorited ? '取消收藏' : '收藏课程' }}
          </el-button>
          <el-button icon="el-icon-key" @click="$emit('refresh-access')">刷新权限</el-button>
          <span class="favorite-count">收藏 {{ favoriteInfo.favoriteCount || 0 }}</span>
        </div>
      </el-col>
    </el-row>
  </el-card>
</template>

<script>
export default {
  name: 'CourseHeader',
  props: {
    loading: {
      type: Boolean,
      default: false
    },
    course: {
      type: Object,
      default: () => ({})
    },
    favoriteInfo: {
      type: Object,
      default: () => ({
        favorited: false,
        favoriteCount: 0
      })
    }
  }
}
</script>

<style scoped>
.detail-card {
  margin-top: 16px;
}
.summary {
  color: #4b5563;
  line-height: 24px;
}
.meta-line {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
  align-items: center;
  color: #606266;
}
.action-panel {
  display: grid;
  gap: 10px;
}
.favorite-count {
  color: #606266;
  font-size: 13px;
}
</style>
