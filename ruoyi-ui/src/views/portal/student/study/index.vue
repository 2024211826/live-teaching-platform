<template>
  <div class="app-container portal-page">
    <div class="toolbar">
      <el-button type="primary" icon="el-icon-refresh" size="mini" @click="loadReport">刷新</el-button>
    </div>

    <el-row :gutter="16" class="mb16">
      <el-col :xs="24" :sm="8">
        <el-card shadow="never">
          <div class="metric-value">{{ Math.floor((summary.totalStudyDuration || 0) / 60) }}</div>
          <div class="metric-label">学习分钟</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="8">
        <el-card shadow="never">
          <div class="metric-value">{{ summary.courseCount || 0 }}</div>
          <div class="metric-label">学习课程</div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="8">
        <el-card shadow="never">
          <div class="metric-value">{{ summary.completedCount || 0 }}</div>
          <div class="metric-label">完成课时</div>
        </el-card>
      </el-col>
    </el-row>

    <el-card shadow="never">
      <div slot="header">学习记录</div>
      <el-table v-loading="loading" :data="records" border>
        <el-table-column label="课程" prop="courseName" min-width="160" show-overflow-tooltip />
        <el-table-column label="课时" prop="lessonName" min-width="160" show-overflow-tooltip />
        <el-table-column label="学习时长" prop="studyDuration" width="100">
          <template slot-scope="scope">{{ Math.floor((scope.row.studyDuration || 0) / 60) }} 分钟</template>
        </el-table-column>
        <el-table-column label="进度" prop="progress" width="170">
          <template slot-scope="scope">
            <el-progress :percentage="Number(scope.row.progress || 0)" :stroke-width="8" />
          </template>
        </el-table-column>
        <el-table-column label="完成" prop="isCompleted" width="80">
          <template slot-scope="scope">
            <el-tag size="mini" :type="scope.row.isCompleted === '1' ? 'success' : 'info'">{{ scope.row.isCompleted === '1' ? '是' : '否' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="最后学习" prop="lastStudyTime" width="170">
          <template slot-scope="scope">{{ parseTime(scope.row.lastStudyTime) }}</template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
import { getPortalStudyReport } from '@/api/portal/study'

export default {
  name: 'PortalStudentStudy',
  data() {
    return {
      loading: true,
      summary: {},
      records: []
    }
  },
  created() {
    this.loadReport()
  },
  methods: {
    loadReport() {
      this.loading = true
      getPortalStudyReport().then(response => {
        const data = response.data || {}
        this.summary = data.summary || {}
        this.records = data.records || []
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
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
.toolbar {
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
