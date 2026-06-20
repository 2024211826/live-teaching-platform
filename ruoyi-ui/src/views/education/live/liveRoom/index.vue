<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="直播名" prop="roomName">
        <el-input v-model="queryParams.roomName" placeholder="请输入直播间名称" clearable @keyup.enter.native="handleQuery" />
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
          <el-option label="未开始" value="pending" />
          <el-option label="直播中" value="living" />
          <el-option label="已暂停" value="paused" />
          <el-option label="已结束" value="ended" />
          <el-option label="已取消" value="cancelled" />
        </el-select>
      </el-form-item>
      <el-form-item label="开播时间">
        <el-date-picker
          v-model="daterangeStartTime"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:live:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:live:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:live:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:live:export']">导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="el-icon-link" size="mini" :disabled="single" @click="handleGenerateStream" v-hasPermi="['education:live:stream']">生成地址</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="liveRoomList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="直播编码" align="center" prop="roomCode" min-width="130" />
      <el-table-column label="直播名称" align="center" prop="roomName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课程" align="center" prop="courseName" min-width="150" show-overflow-tooltip />
      <el-table-column label="教师" align="center" prop="teacherName" width="100" />
      <el-table-column label="开播时间" align="center" prop="startTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="时长" align="center" prop="duration" width="70" />
      <el-table-column label="当前" align="center" prop="currentViewers" width="70" />
      <el-table-column label="最高" align="center" prop="maxViewers" width="70" />
      <el-table-column label="总观看" align="center" prop="totalViewers" width="80" />
      <el-table-column label="类型" align="center" prop="liveType" width="90">
        <template slot-scope="scope">{{ liveTypeText(scope.row.liveType) }}</template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="liveStatusTag(scope.row.status)">{{ liveStatusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="430">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-video-play" :disabled="scope.row.status !== 'pending'" @click="handleStart(scope.row)" v-hasPermi="['education:live:start']">开始</el-button>
          <el-button size="mini" type="text" icon="el-icon-video-pause" :disabled="scope.row.status !== 'living'" @click="handlePause(scope.row)" v-hasPermi="['education:live:pause']">暂停</el-button>
          <el-button size="mini" type="text" icon="el-icon-refresh-right" :disabled="scope.row.status !== 'paused'" @click="handleResume(scope.row)" v-hasPermi="['education:live:resume']">恢复</el-button>
          <el-button size="mini" type="text" icon="el-icon-switch-button" :disabled="!canEnd(scope.row.status)" @click="handleEnd(scope.row)" v-hasPermi="['education:live:end']">结束</el-button>
          <el-button size="mini" type="text" icon="el-icon-close" :disabled="!canCancelLive(scope.row.status)" @click="handleCancelLive(scope.row)" v-hasPermi="['education:live:cancel']">取消</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:live:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-data-analysis" @click="handleCorrectViewer(scope.row)" v-hasPermi="['education:live:edit']">修正观看</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:live:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="900px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="直播名称" prop="roomName">
              <el-input v-model="form.roomName" placeholder="请输入直播间名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="直播编码" prop="roomCode">
              <el-input v-model="form.roomCode" placeholder="请输入直播间编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="关联课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" filterable clearable style="width: 100%" @change="handleCourseChange">
                <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="授课教师" prop="teacherId">
              <el-select v-model="form.teacherId" placeholder="请选择教师" filterable style="width: 100%">
                <el-option v-for="teacher in teacherOptions" :key="teacher.teacherId" :label="teacher.realName" :value="teacher.teacherId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开播时间" prop="startTime">
              <el-date-picker v-model="form.startTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择开播时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="直播时长" prop="duration">
              <el-input-number v-model="form.duration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="直播类型" prop="liveType">
              <el-select v-model="form.liveType" placeholder="请选择直播类型" style="width: 100%">
                <el-option label="公开" value="public" />
                <el-option label="私有" value="private" />
                <el-option label="密码" value="password" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="直播密码" prop="password">
              <el-input v-model="form.password" placeholder="密码直播时填写" show-password />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-tag :type="liveStatusTag(form.status)">{{ liveStatusText(form.status) || '未开始' }}</el-tag>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否录制" prop="isRecord">
              <el-radio-group v-model="form.isRecord">
                <el-radio label="1">是</el-radio>
                <el-radio label="0">否</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="推流地址" prop="pushUrl">
              <el-input v-model="form.pushUrl" placeholder="请输入 RTMP 推流地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="播放地址" prop="playUrl">
              <el-input v-model="form.playUrl" placeholder="请输入 HLS/HTTP-FLV/WebRTC 播放地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="录制地址" prop="recordUrl">
              <el-input v-model="form.recordUrl" placeholder="直播结束后填写或由录制任务回写" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="直播描述" prop="description">
              <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入直播描述" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="人工修正观看数据" :visible.sync="viewerOpen" width="460px" append-to-body>
      <el-form ref="viewerForm" :model="viewerForm" :rules="viewerRules" label-width="98px">
        <el-form-item label="直播名称">
          <el-input v-model="viewerForm.roomName" disabled />
        </el-form-item>
        <el-form-item label="当前观看">
          <el-input :value="viewerForm.currentViewers || 0" disabled />
        </el-form-item>
        <el-form-item label="最高观看" prop="maxViewers">
          <el-input-number v-model="viewerForm.maxViewers" :min="0" controls-position="right" style="width: 100%" />
        </el-form-item>
        <el-form-item label="总观看" prop="totalViewers">
          <el-input-number v-model="viewerForm.totalViewers" :min="0" controls-position="right" style="width: 100%" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitViewerCorrection">确 定</el-button>
        <el-button @click="viewerOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listLiveRoom, getLiveRoom, delLiveRoom, addLiveRoom, updateLiveRoom, startLiveRoom, pauseLiveRoom, resumeLiveRoom, endLiveRoom, cancelLiveRoom, generateLiveStream, correctLiveRoomViewer } from '@/api/education/live/liveRoom'
import { optionCourse } from '@/api/education/course/course'
import { optionTeacher } from '@/api/education/user/teacher'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduLiveRoom',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      liveRoomList: [],
      courseOptions: [],
      teacherOptions: [],
      daterangeStartTime: [],
      title: '',
      open: false,
      viewerOpen: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomName: undefined,
        courseId: undefined,
        teacherId: undefined,
        status: undefined
      },
      form: {},
      viewerForm: {},
      rules: {
        roomName: [{ required: true, message: '直播名称不能为空', trigger: 'blur' }],
        roomCode: [{ required: true, message: '直播编码不能为空', trigger: 'blur' }],
        teacherId: [{ required: true, message: '授课教师不能为空', trigger: 'change' }],
        startTime: [{ required: true, message: '开播时间不能为空', trigger: 'change' }]
      },
      viewerRules: {
        maxViewers: [{ required: true, message: '最高观看不能为空', trigger: 'blur' }],
        totalViewers: [{ required: true, message: '总观看不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getCourseOptions()
    this.getTeacherOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      this.queryParams.params = {}
      if (this.daterangeStartTime && this.daterangeStartTime.length === 2) {
        this.queryParams.params.beginStartTime = this.daterangeStartTime[0]
        this.queryParams.params.endStartTime = this.daterangeStartTime[1]
      }
      listLiveRoom(this.queryParams).then(response => {
        this.liveRoomList = response.rows
        this.total = response.total
        this.loading = false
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
    handleCourseChange(courseId) {
      const course = this.courseOptions.find(item => item.courseId === courseId)
      if (course && course.teacherId) {
        this.form.teacherId = course.teacherId
      }
    },
    liveStatusText(value) {
      return educationText('liveStatus', value)
    },
    liveStatusTag(value) {
      return educationTag('liveStatusTag', value, 'info')
    },
    canEnd(status) {
      return ['living', 'paused'].includes(status)
    },
    canCancelLive(status) {
      return ['pending', 'living', 'paused'].includes(status)
    },
    liveTypeText(value) {
      return educationText('liveType', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        roomId: undefined,
        roomName: undefined,
        roomCode: undefined,
        courseId: undefined,
        teacherId: undefined,
        coverImage: undefined,
        description: undefined,
        startTime: undefined,
        endTime: undefined,
        duration: 90,
        maxViewers: 0,
        currentViewers: 0,
        totalViewers: 0,
        likeCount: 0,
        status: 'pending',
        liveType: 'public',
        password: undefined,
        pushUrl: undefined,
        playUrl: undefined,
        recordUrl: undefined,
        isRecord: '1',
        remark: undefined
      }
      this.resetForm('form')
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangeStartTime = []
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.roomId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加直播间'
    },
    handleUpdate(row) {
      this.reset()
      const roomId = row.roomId || this.ids
      getLiveRoom(roomId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改直播间'
      })
    },
    buildRoomPayload() {
      const data = { ...this.form }
      delete data.currentViewers
      delete data.maxViewers
      delete data.totalViewers
      return data
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const data = this.buildRoomPayload()
          if (this.form.roomId != null) {
            updateLiveRoom(data).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addLiveRoom(data).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleStart(row) {
      this.$modal.confirm('确认开始直播"' + row.roomName + '"吗？').then(function() {
        return startLiveRoom(row.roomId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('直播已开始')
      }).catch(() => {})
    },
    handlePause(row) {
      this.$modal.confirm('确认暂停直播"' + row.roomName + '"吗？').then(function() {
        return pauseLiveRoom(row.roomId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('直播已暂停')
      }).catch(() => {})
    },
    handleResume(row) {
      this.$modal.confirm('确认恢复直播"' + row.roomName + '"吗？').then(function() {
        return resumeLiveRoom(row.roomId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('直播已恢复')
      }).catch(() => {})
    },
    handleEnd(row) {
      this.$modal.confirm('确认结束直播"' + row.roomName + '"吗？').then(function() {
        return endLiveRoom(row.roomId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('直播已结束')
      }).catch(() => {})
    },
    handleCancelLive(row) {
      this.$modal.confirm('确认取消直播"' + row.roomName + '"吗？').then(function() {
        return cancelLiveRoom(row.roomId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('直播已取消')
      }).catch(() => {})
    },
    handleCorrectViewer(row) {
      this.viewerForm = {
        roomId: row.roomId,
        roomName: row.roomName,
        currentViewers: row.currentViewers || 0,
        maxViewers: row.maxViewers || 0,
        totalViewers: row.totalViewers || 0
      }
      this.viewerOpen = true
      this.$nextTick(() => {
        this.$refs.viewerForm && this.$refs.viewerForm.clearValidate()
      })
    },
    submitViewerCorrection() {
      this.$refs.viewerForm.validate(valid => {
        if (valid) {
          correctLiveRoomViewer({
            roomId: this.viewerForm.roomId,
            maxViewers: this.viewerForm.maxViewers,
            totalViewers: this.viewerForm.totalViewers
          }).then(() => {
            this.$modal.msgSuccess('修正成功')
            this.viewerOpen = false
            this.getList()
          })
        }
      })
    },
    handleGenerateStream() {
      const roomId = this.ids[0]
      generateLiveStream(roomId, { expireMinutes: 120, persist: true }).then(response => {
        const data = response.data || {}
        this.getList()
        this.$alert('推流地址：' + data.pushUrl + '\n\n播放地址：' + data.playUrl, '签名地址已生成，有效期' + data.expireMinutes + '分钟', {
          confirmButtonText: '知道了'
        })
      })
    },
    handleDelete(row) {
      const roomIds = row.roomId || this.ids
      this.$modal.confirm('是否确认删除直播间编号为"' + roomIds + '"的数据项？').then(function() {
        return delLiveRoom(roomIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/liveRoom/export', {
        ...this.queryParams
      }, `liveRoom_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
