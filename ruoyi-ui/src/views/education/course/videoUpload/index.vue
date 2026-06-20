<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="视频" prop="videoId">
        <el-select v-model="queryParams.videoId" placeholder="请选择视频" clearable filterable>
          <el-option v-for="video in videoOptions" :key="video.videoId" :label="video.videoName" :value="video.videoId" />
        </el-select>
      </el-form-item>
      <el-form-item label="原文件" prop="originalName">
        <el-input v-model="queryParams.originalName" placeholder="请输入原文件名" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="uploadStatus">
        <el-select v-model="queryParams.uploadStatus" placeholder="请选择状态" clearable>
          <el-option label="上传中" value="0" />
          <el-option label="成功" value="1" />
          <el-option label="失败" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:videoUpload:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:videoUpload:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="uploadList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="视频名称" align="center" prop="videoName" min-width="170" show-overflow-tooltip />
      <el-table-column label="原文件名" align="center" prop="originalName" min-width="180" show-overflow-tooltip />
      <el-table-column label="存储文件" align="center" prop="fileName" min-width="180" show-overflow-tooltip />
      <el-table-column label="后缀" align="center" prop="fileExt" width="80" />
      <el-table-column label="大小" align="center" prop="fileSize" width="110">
        <template slot-scope="scope">{{ fileSizeText(scope.row.fileSize) }}</template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="uploadStatus" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.uploadStatus)">{{ statusText(scope.row.uploadStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="上传人" align="center" prop="createBy" width="110" />
      <el-table-column label="上传时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.createTime) }}</template>
      </el-table-column>
      <el-table-column label="失败原因" align="center" prop="failReason" min-width="160" show-overflow-tooltip />
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
  </div>
</template>

<script>
import { listVideoUpload, delVideoUpload } from '@/api/education/course/videoUpload'
import { optionVideo } from '@/api/education/course/video'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduVideoUpload',
  data() {
    return {
      loading: true,
      ids: [],
      multiple: true,
      showSearch: true,
      total: 0,
      uploadList: [],
      videoOptions: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        videoId: undefined,
        originalName: undefined,
        uploadStatus: undefined
      }
    }
  },
  created() {
    this.getVideoOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listVideoUpload(this.queryParams).then(response => {
        this.uploadList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getVideoOptions() {
      optionVideo({ status: undefined }).then(response => {
        this.videoOptions = response.data || []
      })
    },
    statusText(value) {
      return educationText('videoUploadStatus', value)
    },
    statusTag(value) {
      return educationTag('videoUploadStatusTag', value, 'info')
    },
    fileSizeText(value) {
      if (!value) return '-'
      if (value >= 1024 * 1024 * 1024) return (value / 1024 / 1024 / 1024).toFixed(2) + 'GB'
      if (value >= 1024 * 1024) return (value / 1024 / 1024).toFixed(2) + 'MB'
      return (value / 1024).toFixed(2) + 'KB'
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.uploadId)
      this.multiple = !selection.length
    },
    handleDelete(row) {
      const uploadIds = row.uploadId || this.ids
      this.$modal.confirm('是否确认删除上传记录编号为"' + uploadIds + '"的数据项？').then(function() {
        return delVideoUpload(uploadIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/videoUpload/export', {
        ...this.queryParams
      }, `videoUpload_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
