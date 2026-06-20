<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input v-model="queryParams.title" placeholder="请输入回放标题" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="直播间" prop="roomId">
        <el-select v-model="queryParams.roomId" placeholder="请选择直播间" clearable filterable>
          <el-option v-for="room in roomOptions" :key="room.roomId" :label="room.roomName" :value="room.roomId" />
        </el-select>
      </el-form-item>
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="教师" prop="teacherId">
        <el-select v-model="queryParams.teacherId" placeholder="请选择教师" clearable filterable>
          <el-option v-for="teacher in teacherOptions" :key="teacher.teacherId" :label="teacher.realName" :value="teacher.teacherId" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="待发布" value="0" />
          <el-option label="已发布" value="1" />
          <el-option label="已下架" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item label="发布时间">
        <el-date-picker
          v-model="daterangePublishTime"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:replay:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:replay:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:replay:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:replay:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="replayList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="回放标题" align="center" prop="title" min-width="180" show-overflow-tooltip />
      <el-table-column label="直播间" align="center" prop="roomName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课程" align="center" prop="courseName" min-width="150" show-overflow-tooltip />
      <el-table-column label="教师" align="center" prop="teacherName" width="100" />
      <el-table-column label="时长" align="center" prop="duration" width="90">
        <template slot-scope="scope">{{ durationText(scope.row.duration) }}</template>
      </el-table-column>
      <el-table-column label="文件大小" align="center" prop="fileSize" width="110">
        <template slot-scope="scope">{{ fileSizeText(scope.row.fileSize) }}</template>
      </el-table-column>
      <el-table-column label="观看" align="center" prop="viewCount" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发布时间" align="center" prop="publishTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.publishTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="230">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-upload2" :disabled="scope.row.status === '1'" @click="handlePublish(scope.row)" v-hasPermi="['education:replay:edit']">发布</el-button>
          <el-button size="mini" type="text" icon="el-icon-download" :disabled="scope.row.status === '2'" @click="handleOffline(scope.row)" v-hasPermi="['education:replay:edit']">下架</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:replay:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:replay:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="860px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="回放标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入回放标题" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="直播间" prop="roomId">
              <el-select v-model="form.roomId" placeholder="请选择直播间" clearable filterable style="width: 100%" @change="handleRoomChange">
                <el-option v-for="room in roomOptions" :key="room.roomId" :label="room.roomName" :value="room.roomId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" clearable filterable style="width: 100%">
                <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="教师" prop="teacherId">
              <el-select v-model="form.teacherId" placeholder="请选择教师" clearable filterable style="width: 100%">
                <el-option v-for="teacher in teacherOptions" :key="teacher.teacherId" :label="teacher.realName" :value="teacher.teacherId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="回放地址" prop="replayUrl">
              <el-input v-model="form.replayUrl" placeholder="请输入回放视频地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="封面图片" prop="coverImage">
              <el-input v-model="form.coverImage" placeholder="请输入封面图片地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="时长秒数" prop="duration">
              <el-input-number v-model="form.duration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="文件字节" prop="fileSize">
              <el-input-number v-model="form.fileSize" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态" style="width: 100%">
                <el-option label="待发布" value="0" />
                <el-option label="已发布" value="1" />
                <el-option label="已下架" value="2" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="发布时间" prop="publishTime">
              <el-date-picker v-model="form.publishTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择发布时间" style="width: 100%" />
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
  </div>
</template>

<script>
import { listReplay, getReplay, delReplay, addReplay, updateReplay, publishReplay, offlineReplay } from '@/api/education/live/replay'
import { optionLiveRoom } from '@/api/education/live/liveRoom'
import { optionCourse } from '@/api/education/course/course'
import { optionTeacher } from '@/api/education/user/teacher'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduLiveReplay',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      replayList: [],
      roomOptions: [],
      courseOptions: [],
      teacherOptions: [],
      daterangePublishTime: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: undefined,
        roomId: undefined,
        courseId: undefined,
        teacherId: undefined,
        status: undefined
      },
      form: {},
      rules: {
        title: [{ required: true, message: '回放标题不能为空', trigger: 'blur' }],
        replayUrl: [{ required: true, message: '回放地址不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getRoomOptions()
    this.getCourseOptions()
    this.getTeacherOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      this.queryParams.params = {}
      if (this.daterangePublishTime && this.daterangePublishTime.length === 2) {
        this.queryParams.params.beginPublishTime = this.daterangePublishTime[0]
        this.queryParams.params.endPublishTime = this.daterangePublishTime[1]
      }
      listReplay(this.queryParams).then(response => {
        this.replayList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getRoomOptions() {
      optionLiveRoom().then(response => {
        this.roomOptions = response.data || []
      })
    },
    getCourseOptions() {
      optionCourse().then(response => {
        this.courseOptions = response.data || []
      })
    },
    getTeacherOptions() {
      optionTeacher().then(response => {
        this.teacherOptions = response.data || []
      })
    },
    handleRoomChange(roomId) {
      const room = this.roomOptions.find(item => item.roomId === roomId)
      if (room) {
        this.form.courseId = room.courseId
        this.form.teacherId = room.teacherId
        if (!this.form.title) {
          this.form.title = room.roomName + '回放'
        }
        if (!this.form.coverImage) {
          this.form.coverImage = room.coverImage
        }
        if (!this.form.replayUrl) {
          this.form.replayUrl = room.recordUrl
        }
      }
    },
    statusText(value) {
      return educationText('replayStatus', value)
    },
    statusTag(value) {
      return educationTag('replayStatusTag', value, 'info')
    },
    durationText(value) {
      if (!value) {
        return '0秒'
      }
      const minutes = Math.floor(value / 60)
      const seconds = value % 60
      return minutes > 0 ? minutes + '分' + seconds + '秒' : seconds + '秒'
    },
    fileSizeText(value) {
      if (!value) {
        return '-'
      }
      if (value >= 1024 * 1024 * 1024) {
        return (value / 1024 / 1024 / 1024).toFixed(2) + 'GB'
      }
      if (value >= 1024 * 1024) {
        return (value / 1024 / 1024).toFixed(2) + 'MB'
      }
      return (value / 1024).toFixed(2) + 'KB'
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        replayId: undefined,
        roomId: undefined,
        courseId: undefined,
        teacherId: undefined,
        title: undefined,
        replayUrl: undefined,
        coverImage: undefined,
        duration: 0,
        fileSize: 0,
        viewCount: 0,
        status: '0',
        publishTime: undefined,
        remark: undefined
      }
      this.resetForm('form')
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangePublishTime = []
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.replayId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加直播回放'
    },
    handleUpdate(row) {
      this.reset()
      const replayId = row.replayId || this.ids
      getReplay(replayId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改直播回放'
      })
    },
    handlePublish(row) {
      this.$modal.confirm('确认发布回放"' + row.title + '"吗？').then(function() {
        return publishReplay(row.replayId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('发布成功')
      }).catch(() => {})
    },
    handleOffline(row) {
      this.$modal.confirm('确认下架回放"' + row.title + '"吗？').then(function() {
        return offlineReplay(row.replayId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('下架成功')
      }).catch(() => {})
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.replayId != null) {
            updateReplay(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addReplay(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const replayIds = row.replayId || this.ids
      this.$modal.confirm('是否确认删除直播回放编号为"' + replayIds + '"的数据项？').then(function() {
        return delReplay(replayIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/replay/export', {
        ...this.queryParams
      }, `replay_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
