<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="视频" prop="videoId">
        <el-select v-model="queryParams.videoId" placeholder="请选择视频" clearable filterable>
          <el-option v-for="video in videoOptions" :key="video.videoId" :label="video.videoName" :value="video.videoId" />
        </el-select>
      </el-form-item>
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="学生" prop="studentId">
        <el-select v-model="queryParams.studentId" placeholder="请选择学生" clearable filterable>
          <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
        </el-select>
      </el-form-item>
      <el-form-item label="完成" prop="isCompleted">
        <el-select v-model="queryParams.isCompleted" placeholder="请选择" clearable>
          <el-option label="未完成" value="0" />
          <el-option label="已完成" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="播放时间">
        <el-date-picker
          v-model="daterangePlayTime"
          type="datetimerange"
          value-format="yyyy-MM-dd HH:mm:ss"
          range-separator="-"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          style="width: 320px"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:videoWatch:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:videoWatch:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="watchList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="视频" align="center" prop="videoName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课程" align="center" prop="courseName" min-width="160" show-overflow-tooltip />
      <el-table-column label="课时" align="center" prop="lessonName" min-width="160" show-overflow-tooltip />
      <el-table-column label="学生" align="center" prop="studentName" width="110" />
      <el-table-column label="用户ID" align="center" prop="userId" width="90" />
      <el-table-column label="播放时间" align="center" prop="playTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.playTime) }}</template>
      </el-table-column>
      <el-table-column label="观看时长" align="center" prop="watchDuration" width="100">
        <template slot-scope="scope">{{ durationText(scope.row.watchDuration) }}</template>
      </el-table-column>
      <el-table-column label="进度" align="center" prop="progress" width="90">
        <template slot-scope="scope">{{ scope.row.progress || 0 }}%</template>
      </el-table-column>
      <el-table-column label="位置" align="center" prop="lastPosition" width="90" />
      <el-table-column label="完成" align="center" prop="isCompleted" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.isCompleted === '1' ? 'success' : 'info'">{{ scope.row.isCompleted === '1' ? '已完成' : '未完成' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="设备" align="center" prop="deviceType" width="90" />
      <el-table-column label="IP地址" align="center" prop="ipAddress" width="130" />
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
  </div>
</template>

<script>
import { listVideoWatch, delVideoWatch } from '@/api/education/course/videoWatch'
import { optionVideo } from '@/api/education/course/video'
import { optionCourse } from '@/api/education/course/course'
import { optionStudent } from '@/api/education/user/student'

export default {
  name: 'EduVideoWatch',
  data() {
    return {
      loading: true,
      ids: [],
      multiple: true,
      showSearch: true,
      total: 0,
      watchList: [],
      videoOptions: [],
      courseOptions: [],
      studentOptions: [],
      daterangePlayTime: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        videoId: undefined,
        courseId: undefined,
        studentId: undefined,
        isCompleted: undefined
      }
    }
  },
  created() {
    this.getVideoOptions()
    this.getCourseOptions()
    this.getStudentOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      this.queryParams.params = {}
      if (this.daterangePlayTime && this.daterangePlayTime.length === 2) {
        this.queryParams.params.beginPlayTime = this.daterangePlayTime[0]
        this.queryParams.params.endPlayTime = this.daterangePlayTime[1]
      }
      listVideoWatch(this.queryParams).then(response => {
        this.watchList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getVideoOptions() {
      optionVideo({ status: undefined }).then(response => {
        this.videoOptions = response.data || []
      })
    },
    getCourseOptions() {
      optionCourse().then(response => {
        this.courseOptions = response.data || []
      })
    },
    getStudentOptions() {
      optionStudent().then(response => {
        this.studentOptions = response.data || []
      })
    },
    durationText(value) {
      if (!value) return '0秒'
      const minutes = Math.floor(value / 60)
      const seconds = value % 60
      return minutes + '分' + seconds + '秒'
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangePlayTime = []
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.watchId)
      this.multiple = !selection.length
    },
    handleDelete(row) {
      const watchIds = row.watchId || this.ids
      this.$modal.confirm('是否确认删除播放记录编号为"' + watchIds + '"的数据项？').then(function() {
        return delVideoWatch(watchIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/videoWatch/export', {
        ...this.queryParams
      }, `videoWatch_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
