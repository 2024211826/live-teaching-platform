<template>
  <div class="app-container portal-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="68px">
      <el-form-item label="直播名" prop="roomName">
        <el-input v-model="queryParams.roomName" placeholder="请输入直播名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="未开始" value="pending" />
          <el-option label="直播中" value="living" />
          <el-option label="已暂停" value="paused" />
          <el-option label="已结束" value="ended" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="liveList" border>
      <el-table-column label="直播名称" prop="roomName" min-width="180" show-overflow-tooltip />
      <el-table-column label="课程" prop="courseName" min-width="160" show-overflow-tooltip />
      <el-table-column label="教师" prop="teacherName" width="100" />
      <el-table-column label="开播时间" prop="startTime" width="170">
        <template slot-scope="scope">{{ parseTime(scope.row.startTime) }}</template>
      </el-table-column>
      <el-table-column label="状态" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="当前观看" prop="currentViewers" width="90" />
      <el-table-column label="类型" prop="liveType" width="90">
        <template slot-scope="scope">{{ liveTypeText(scope.row.liveType) }}</template>
      </el-table-column>
      <el-table-column label="操作" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" icon="el-icon-video-camera" @click="openRoom(scope.row)">进入</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
  </div>
</template>

<script>
import { listPortalLive } from '@/api/portal/live'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'PortalStudentLive',
  data() {
    return {
      loading: true,
      total: 0,
      liveList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomName: undefined,
        status: undefined
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listPortalLive(this.queryParams).then(response => {
        this.liveList = response.rows || []
        this.total = response.total || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    openRoom(row) {
      this.$router.push({ path: '/portal/live-room', query: { roomId: row.roomId } })
    },
    statusText(value) {
      return educationText('liveStatus', value)
    },
    statusTag(value) {
      return educationTag('liveStatusTag', value, 'info')
    },
    liveTypeText(value) {
      return educationText('liveType', value)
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
</style>
