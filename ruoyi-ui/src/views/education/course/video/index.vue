<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="视频名" prop="videoName">
        <el-input v-model="queryParams.videoName" placeholder="请输入视频名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="编码" prop="videoCode">
        <el-input v-model="queryParams.videoCode" placeholder="请输入视频编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="待审核" value="0" />
          <el-option label="已通过" value="1" />
          <el-option label="已拒绝" value="2" />
          <el-option label="已下架" value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="后缀" prop="fileExt">
        <el-select v-model="queryParams.fileExt" placeholder="请选择" clearable>
          <el-option label="mp4" value="mp4" />
          <el-option label="avi" value="avi" />
          <el-option label="rmvb" value="rmvb" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:video:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-upload" size="mini" @click="handleUpload" v-hasPermi="['education:video:upload']">上传视频</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:video:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:video:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:video:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="videoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="视频名称" align="center" prop="videoName" min-width="180" show-overflow-tooltip />
      <el-table-column label="编码" align="center" prop="videoCode" min-width="130" show-overflow-tooltip />
      <el-table-column label="原文件" align="center" prop="originalName" min-width="170" show-overflow-tooltip />
      <el-table-column label="时长" align="center" prop="duration" width="90">
        <template slot-scope="scope">{{ durationText(scope.row.duration) }}</template>
      </el-table-column>
      <el-table-column label="大小" align="center" prop="fileSize" width="110">
        <template slot-scope="scope">{{ fileSizeText(scope.row.fileSize) }}</template>
      </el-table-column>
      <el-table-column label="播放" align="center" prop="playCount" width="80" />
      <el-table-column label="学习" align="center" prop="studyCount" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="260">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-check" :disabled="scope.row.status === '1'" @click="handleAudit(scope.row, '1')" v-hasPermi="['education:video:audit']">通过</el-button>
          <el-button size="mini" type="text" icon="el-icon-close" :disabled="scope.row.status === '2'" @click="handleAudit(scope.row, '2')" v-hasPermi="['education:video:audit']">拒绝</el-button>
          <el-button size="mini" type="text" icon="el-icon-download" :disabled="scope.row.status === '3'" @click="handleAudit(scope.row, '3')" v-hasPermi="['education:video:audit']">下架</el-button>
          <el-button size="mini" type="text" icon="el-icon-data-analysis" @click="handleStats(scope.row)" v-hasPermi="['education:video:query']">统计</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:video:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:video:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="860px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="视频名称" prop="videoName">
              <el-input v-model="form.videoName" placeholder="请输入视频名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="视频编码" prop="videoCode">
              <el-input v-model="form.videoCode" placeholder="请输入视频编码" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="视频地址" prop="videoUrl">
              <el-input v-model="form.videoUrl" placeholder="请输入视频播放地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="封面图片" prop="coverImage">
              <el-input v-model="form.coverImage" placeholder="请输入封面图片地址" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="时长秒数" prop="duration">
              <el-input-number v-model="form.duration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="文件大小" prop="fileSize">
              <el-input-number v-model="form.fileSize" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="文件后缀" prop="fileExt">
              <el-input v-model="form.fileExt" placeholder="mp4" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="分辨率" prop="resolution">
              <el-input v-model="form.resolution" placeholder="例如 1920x1080" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" style="width: 100%">
                <el-option label="待审核" value="0" />
                <el-option label="已通过" value="1" />
                <el-option label="已拒绝" value="2" />
                <el-option label="已下架" value="3" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="原文件名" prop="originalName">
              <el-input v-model="form.originalName" placeholder="请输入原文件名" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="上传视频" :visible.sync="uploadOpen" width="620px" append-to-body>
      <el-form ref="uploadForm" :model="uploadForm" :rules="uploadRules" label-width="98px">
        <el-form-item label="视频名称" prop="videoName">
          <el-input v-model="uploadForm.videoName" placeholder="不填则使用原始文件名" />
        </el-form-item>
        <el-form-item label="视频时长" prop="duration">
          <el-input-number v-model="uploadForm.duration" :min="0" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="视频文件" prop="file">
          <el-upload
            ref="upload"
            action="#"
            :auto-upload="false"
            :limit="1"
            :file-list="uploadFileList"
            :on-change="handleFileChange"
            :on-remove="handleFileRemove"
            accept=".mp4,.avi,.rmvb"
            drag
          >
            <i class="el-icon-upload" />
            <div class="el-upload__text">将视频文件拖到此处，或点击选择</div>
            <div class="el-upload__tip" slot="tip">支持 mp4、avi、rmvb；本地上传沿用若依默认 50M 限制。</div>
          </el-upload>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" :loading="uploading" @click="submitUpload">上 传</el-button>
        <el-button @click="uploadOpen = false">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="播放统计" :visible.sync="statsOpen" width="520px" append-to-body>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="视频名称">{{ stats.videoName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="播放次数">{{ stats.playCount || 0 }}</el-descriptions-item>
        <el-descriptions-item label="学习人数">{{ stats.studyCount || 0 }}</el-descriptions-item>
        <el-descriptions-item label="播放记录">{{ stats.recordCount || 0 }}</el-descriptions-item>
        <el-descriptions-item label="完成人数">{{ stats.completedCount || 0 }}</el-descriptions-item>
        <el-descriptions-item label="平均进度">{{ Number(stats.avgProgress || 0).toFixed(2) }}%</el-descriptions-item>
        <el-descriptions-item label="总观看时长">{{ durationText(stats.totalWatchDuration) }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script>
import { listVideo, getVideo, getVideoStats, delVideo, addVideo, updateVideo, uploadVideo, auditVideo } from '@/api/education/course/video'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduVideo',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      videoList: [],
      title: '',
      open: false,
      uploadOpen: false,
      uploading: false,
      uploadFileList: [],
      statsOpen: false,
      stats: {},
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        videoName: undefined,
        videoCode: undefined,
        status: undefined,
        fileExt: undefined
      },
      form: {},
      uploadForm: {
        videoName: undefined,
        duration: 0,
        file: undefined
      },
      rules: {
        videoName: [{ required: true, message: '视频名称不能为空', trigger: 'blur' }],
        videoUrl: [{ required: true, message: '视频地址不能为空', trigger: 'blur' }]
      },
      uploadRules: {
        file: [{ required: true, message: '请选择视频文件', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listVideo(this.queryParams).then(response => {
        this.videoList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    statusText(value) {
      return educationText('videoStatus', value)
    },
    statusTag(value) {
      return educationTag('videoStatusTag', value, 'info')
    },
    durationText(value) {
      if (!value) return '0秒'
      const hours = Math.floor(value / 3600)
      const minutes = Math.floor((value % 3600) / 60)
      const seconds = value % 60
      return hours > 0 ? hours + '时' + minutes + '分' : minutes + '分' + seconds + '秒'
    },
    fileSizeText(value) {
      if (!value) return '-'
      if (value >= 1024 * 1024 * 1024) return (value / 1024 / 1024 / 1024).toFixed(2) + 'GB'
      if (value >= 1024 * 1024) return (value / 1024 / 1024).toFixed(2) + 'MB'
      return (value / 1024).toFixed(2) + 'KB'
    },
    reset() {
      this.form = {
        videoId: undefined,
        videoName: undefined,
        videoCode: undefined,
        originalName: undefined,
        videoUrl: undefined,
        coverImage: undefined,
        fileSize: 0,
        duration: 0,
        fileExt: 'mp4',
        resolution: undefined,
        status: '0',
        remark: undefined
      }
      this.resetForm('form')
    },
    cancel() {
      this.open = false
      this.reset()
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
      this.ids = selection.map(item => item.videoId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加视频资源'
    },
    handleUpdate(row) {
      this.reset()
      const videoId = row.videoId || this.ids
      getVideo(videoId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改视频资源'
      })
    },
    handleUpload() {
      this.uploadForm = { videoName: undefined, duration: 0, file: undefined }
      this.uploadFileList = []
      this.uploadOpen = true
      this.$nextTick(() => this.resetForm('uploadForm'))
    },
    handleFileChange(file, fileList) {
      this.uploadFileList = fileList.slice(-1)
      this.uploadForm.file = file.raw
      this.$refs.uploadForm && this.$refs.uploadForm.clearValidate('file')
    },
    handleFileRemove() {
      this.uploadFileList = []
      this.uploadForm.file = undefined
    },
    submitUpload() {
      this.$refs.uploadForm.validate(valid => {
        if (!valid) return
        const data = new FormData()
        data.append('file', this.uploadForm.file)
        if (this.uploadForm.videoName) data.append('videoName', this.uploadForm.videoName)
        data.append('duration', this.uploadForm.duration || 0)
        this.uploading = true
        uploadVideo(data).then(() => {
          this.$modal.msgSuccess('上传成功，视频已进入待审核')
          this.uploadOpen = false
          this.getList()
        }).finally(() => {
          this.uploading = false
        })
      })
    },
    handleAudit(row, status) {
      const title = status === '1' ? '审核通过' : status === '2' ? '审核拒绝' : '下架视频'
      this.$prompt('请输入审核备注', title, {
        inputValue: status === '1' ? '审核通过' : '',
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(({ value }) => {
        return auditVideo(row.videoId, { status: status, auditRemark: value })
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('操作成功')
      }).catch(() => {})
    },
    handleStats(row) {
      getVideoStats(row.videoId).then(response => {
        this.stats = response.data || {}
        this.statsOpen = true
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (!valid) return
        if (this.form.videoId != null) {
          updateVideo(this.form).then(() => {
            this.$modal.msgSuccess('修改成功')
            this.open = false
            this.getList()
          })
        } else {
          addVideo(this.form).then(() => {
            this.$modal.msgSuccess('新增成功')
            this.open = false
            this.getList()
          })
        }
      })
    },
    handleDelete(row) {
      const videoIds = row.videoId || this.ids
      this.$modal.confirm('是否确认删除视频资源编号为"' + videoIds + '"的数据项？').then(function() {
        return delVideo(videoIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/video/export', {
        ...this.queryParams
      }, `video_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
