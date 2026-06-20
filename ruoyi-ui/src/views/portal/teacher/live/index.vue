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
          <el-option label="已取消" value="cancelled" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd">创建直播</el-button>
      </el-col>
    </el-row>

    <el-table v-loading="loading" :data="liveList" border>
      <el-table-column label="直播编码" prop="roomCode" width="150" />
      <el-table-column label="直播名称" prop="roomName" min-width="180" show-overflow-tooltip />
      <el-table-column label="课程" prop="courseName" min-width="160" show-overflow-tooltip />
      <el-table-column label="开播时间" prop="startTime" width="170">
        <template slot-scope="scope">{{ parseTime(scope.row.startTime) }}</template>
      </el-table-column>
      <el-table-column label="状态" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="当前" prop="currentViewers" width="80" />
      <el-table-column label="总观看" prop="totalViewers" width="90" />
      <el-table-column label="操作" width="240">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" icon="el-icon-s-operation" @click="openControl(scope.row)">控制台</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" :disabled="!canEdit(scope.row.status)" @click="handleUpdate(scope.row)">编辑</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" :disabled="!canDelete(scope.row.status)" @click="handleDelete(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="直播名称" prop="roomName">
          <el-input v-model="form.roomName" placeholder="请输入直播名称" maxlength="50" />
        </el-form-item>
        <el-form-item label="直播编码" prop="roomCode">
          <el-input v-model="form.roomCode" placeholder="不填写则自动生成" maxlength="30" />
          <span class="form-tip">用于推流和播放地址，建议使用英文和数字</span>
        </el-form-item>
        <el-form-item label="关联课程" prop="courseId">
          <el-select v-model="form.courseId" placeholder="请选择课程" filterable clearable style="width: 100%">
            <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
          </el-select>
        </el-form-item>
        <el-form-item label="开播时间" prop="startTime">
          <el-date-picker
            v-model="form.startTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="请选择开播时间"
            style="width: 100%"
          />
        </el-form-item>
        <el-form-item label="预计时长" prop="duration">
          <el-input-number v-model="form.duration" :min="0" :max="480" style="width: 100%" />
          <span class="form-tip">单位：分钟，0 表示不限</span>
        </el-form-item>
        <el-form-item label="直播类型" prop="liveType">
          <el-radio-group v-model="form.liveType">
            <el-radio label="public">公开</el-radio>
            <el-radio label="private">私有</el-radio>
            <el-radio label="password">密码</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-if="form.liveType === 'password'" label="直播密码" prop="password">
          <el-input v-model="form.password" placeholder="请输入直播密码" maxlength="20" show-password />
        </el-form-item>
        <el-form-item label="直播简介" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入直播简介" maxlength="500" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="cancel">取 消</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listTeacherPortalCourse,
  listTeacherPortalLive,
  getTeacherPortalLive,
  addTeacherPortalLive,
  updateTeacherPortalLive,
  delTeacherPortalLive
} from '@/api/portal/teacher'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'PortalTeacherLive',
  data() {
    return {
      loading: true,
      total: 0,
      liveList: [],
      courseOptions: [],
      open: false,
      title: '',
      form: {},
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomName: undefined,
        status: undefined
      },
      rules: {
        roomName: [
          { required: true, message: '直播名称不能为空', trigger: 'blur' }
        ],
        startTime: [
          { required: true, message: '开播时间不能为空', trigger: 'change' }
        ],
        liveType: [
          { required: true, message: '直播类型不能为空', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    this.getList()
    this.loadCourseOptions()
  },
  methods: {
    getList() {
      this.loading = true
      listTeacherPortalLive(this.queryParams).then(response => {
        this.liveList = response.rows || []
        this.total = response.total || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    openControl(row) {
      this.$router.push({ path: '/teacherPortal/live-control', query: { roomId: row.roomId } })
    },
    loadCourseOptions() {
      listTeacherPortalCourse({ pageNum: 1, pageSize: 100 }).then(response => {
        this.courseOptions = response.rows || []
      })
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '创建直播'
    },
    handleUpdate(row) {
      this.reset()
      getTeacherPortalLive(row.roomId).then(response => {
        this.form = response.data || {}
        this.open = true
        this.title = '编辑直播'
      })
    },
    handleDelete(row) {
      this.$modal.confirm('确认删除直播间“' + row.roomName + '”吗？').then(() => {
        return delTeacherPortalLive(row.roomId)
      }).then(() => {
        this.$modal.msgSuccess('删除成功')
        this.getList()
      }).catch(() => {})
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (!valid) {
          return
        }
        const action = this.form.roomId ? updateTeacherPortalLive : addTeacherPortalLive
        action(this.form).then(() => {
          this.$modal.msgSuccess(this.form.roomId ? '修改成功' : '创建成功')
          this.open = false
          this.getList()
        })
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        roomId: null,
        roomName: null,
        roomCode: null,
        courseId: null,
        startTime: null,
        duration: 60,
        liveType: 'public',
        password: null,
        description: null
      }
      this.resetForm('form')
    },
    canEdit(status) {
      return ['pending', 'ended', 'cancelled'].includes(status)
    },
    canDelete(status) {
      return ['pending', 'ended', 'cancelled'].includes(status)
    },
    statusText(value) {
      return educationText('liveStatus', value)
    },
    statusTag(value) {
      return educationTag('liveStatusTag', value, 'info')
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
.mb8 {
  margin-bottom: 8px;
}
.form-tip {
  font-size: 12px;
  color: #909399;
  line-height: 1.5;
}
</style>
