<template>
  <div class="app-container portal-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
      <el-form-item label="课程名" prop="courseName">
        <el-input v-model="queryParams.courseName" placeholder="请输入课程名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="草稿" value="0" />
          <el-option label="已发布" value="1" />
          <el-option label="已下架" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="16" class="mb16">
      <el-col :xs="24" :sm="8">
        <el-card shadow="never">
          <div class="metric-value">{{ total }}</div>
          <div class="metric-label">课程数量</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="8">
        <el-card shadow="never">
          <div class="metric-value">{{ publishedCount }}</div>
          <div class="metric-label">已发布</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="8">
        <el-card shadow="never">
          <div class="metric-value">{{ studentCount }}</div>
          <div class="metric-label">累计学员</div>
        </el-card>
      </el-col>
    </el-row>

    <el-table v-loading="loading" :data="courseList" border>
      <el-table-column label="课程编码" prop="courseCode" width="150" />
      <el-table-column label="课程名称" prop="courseName" min-width="180" show-overflow-tooltip />
      <el-table-column label="难度" prop="level" width="90">
        <template slot-scope="scope">{{ levelText(scope.row.level) }}</template>
      </el-table-column>
      <el-table-column label="课时" prop="lessonCount" width="80" />
      <el-table-column label="学员" prop="studentCount" width="80" />
      <el-table-column label="评分" prop="rating" width="80" />
      <el-table-column label="状态" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="courseStatusTag(scope.row.status)">{{ courseStatusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发布时间" prop="publishTime" width="170">
        <template slot-scope="scope">{{ parseTime(scope.row.publishTime) }}</template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
  </div>
</template>

<script>
import { listTeacherPortalCourse } from '@/api/portal/teacher'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'PortalTeacherCourse',
  data() {
    return {
      loading: true,
      total: 0,
      courseList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        courseName: undefined,
        status: undefined
      }
    }
  },
  computed: {
    publishedCount() {
      return this.courseList.filter(item => item.status === '1').length
    },
    studentCount() {
      return this.courseList.reduce((sum, item) => sum + Number(item.studentCount || 0), 0)
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listTeacherPortalCourse(this.queryParams).then(response => {
        this.courseList = response.rows || []
        this.total = response.total || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    levelText(value) {
      return educationText('courseLevel', value)
    },
    courseStatusText(value) {
      return educationText('courseStatus', value)
    },
    courseStatusTag(value) {
      return educationTag('courseStatusTag', value, 'info')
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
.mb16 {
  margin-bottom: 16px;
}
.metric-value {
  font-size: 30px;
  font-weight: 700;
  color: #1f2937;
}
.metric-label {
  margin-top: 6px;
  color: #6b7280;
}
</style>
