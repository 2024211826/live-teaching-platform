<template>
  <div class="app-container portal-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
      <el-form-item label="课程名" prop="courseName">
        <el-input v-model="queryParams.courseName" placeholder="请输入课程名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="难度" prop="level">
        <el-select v-model="queryParams.level" placeholder="请选择难度" clearable>
          <el-option label="入门" value="beginner" />
          <el-option label="进阶" value="intermediate" />
          <el-option label="高级" value="advanced" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        <el-button icon="el-icon-star-off" size="mini" @click="openFavorites">我的收藏</el-button>
      </el-form-item>
    </el-form>

    <el-row v-loading="loading" :gutter="16">
      <el-col v-for="course in courseList" :key="course.courseId" :xs="24" :sm="12" :lg="8">
        <el-card class="course-card" shadow="hover">
          <div class="course-cover">
            <span>{{ course.courseName }}</span>
          </div>
          <div class="course-body">
            <div class="course-title">{{ course.courseName }}</div>
            <div class="course-meta">
              <el-tag size="mini" :type="course.isFree === '1' ? 'success' : 'info'">{{ course.isFree === '1' ? '免费' : '授权' }}</el-tag>
              <span>{{ levelText(course.level) }}</span>
              <span>{{ course.teacherName || '未分配教师' }}</span>
            </div>
            <p class="course-desc">{{ course.introduction || course.description || '暂无课程简介' }}</p>
            <div class="course-stats">
              <span>课时 {{ course.lessonCount || 0 }}</span>
              <span>学员 {{ course.studentCount || 0 }}</span>
              <span>评分 {{ course.rating || 0 }}</span>
            </div>
          </div>
          <div class="course-actions">
            <el-button size="mini" type="primary" icon="el-icon-reading" @click="openDetail(course)">学习</el-button>
            <el-button size="mini" plain icon="el-icon-circle-plus-outline" @click="handleEnroll(course)">报名</el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-empty v-if="!loading && courseList.length === 0" description="暂无课程" />
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog title="我的收藏" :visible.sync="favoriteDialog" width="720px" append-to-body>
      <el-table v-loading="favoriteLoading" :data="favoriteList" border>
        <el-table-column label="课程编码" prop="courseCode" width="140" />
        <el-table-column label="课程名称" prop="courseName" min-width="180" show-overflow-tooltip />
        <el-table-column label="收藏时间" prop="createTime" width="160" />
        <el-table-column label="操作" width="90" align="center">
          <template slot-scope="scope">
            <el-button size="mini" type="text" icon="el-icon-reading" @click="openDetail(scope.row)">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-empty v-if="!favoriteLoading && favoriteList.length === 0" description="暂无收藏" />
    </el-dialog>
  </div>
</template>

<script>
import { listPortalCourse, enrollPortalCourse, listPortalFavoriteCourses } from '@/api/portal/course'
import { educationText } from '@/utils/educationDict'

export default {
  name: 'PortalStudentCourse',
  data() {
    return {
      loading: true,
      favoriteDialog: false,
      favoriteLoading: false,
      total: 0,
      courseList: [],
      favoriteList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 9,
        courseName: undefined,
        level: undefined
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listPortalCourse(this.queryParams).then(response => {
        this.courseList = response.rows || []
        this.total = response.total || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    levelText(value) {
      return educationText('courseLevel', value, '通用')
    },
    openDetail(course) {
      this.$router.push({ path: '/portal/course-detail', query: { courseId: course.courseId } })
    },
    handleEnroll(course) {
      enrollPortalCourse(course.courseId).then(() => {
        this.$modal.msgSuccess('报名成功')
        this.getList()
      })
    },
    openFavorites() {
      this.favoriteDialog = true
      this.favoriteLoading = true
      listPortalFavoriteCourses({ pageNum: 1, pageSize: 50 }).then(response => {
        this.favoriteList = response.rows || []
        this.favoriteLoading = false
      }).catch(() => {
        this.favoriteLoading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    }
  }
}
</script>

<style scoped>
.portal-page {
  background: #f6f8fb;
  min-height: calc(100vh - 84px);
}
.course-card {
  margin-bottom: 16px;
}
.course-cover {
  height: 118px;
  display: flex;
  align-items: flex-end;
  padding: 16px;
  color: #fff;
  font-size: 18px;
  font-weight: 600;
  background: linear-gradient(135deg, #2563eb, #14b8a6);
  border-radius: 4px;
}
.course-body {
  min-height: 138px;
  padding-top: 12px;
}
.course-title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
  line-height: 24px;
}
.course-meta,
.course-stats {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
  color: #6b7280;
  margin-top: 8px;
}
.course-desc {
  color: #4b5563;
  line-height: 22px;
  height: 44px;
  overflow: hidden;
  margin: 10px 0 0;
}
.course-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  border-top: 1px solid #edf0f5;
  padding-top: 12px;
}
</style>
