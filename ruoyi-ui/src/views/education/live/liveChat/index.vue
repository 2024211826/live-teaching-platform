<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="直播间" prop="roomId">
        <el-select v-model="queryParams.roomId" placeholder="请选择直播间" clearable filterable>
          <el-option v-for="room in roomOptions" :key="room.roomId" :label="room.roomName" :value="room.roomId" />
        </el-select>
      </el-form-item>
      <el-form-item label="学生" prop="studentId">
        <el-select v-model="queryParams.studentId" placeholder="请选择学生" clearable filterable>
          <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
        </el-select>
      </el-form-item>
      <el-form-item label="发送人" prop="senderName">
        <el-input v-model="queryParams.senderName" placeholder="请输入发送人" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="类型" prop="senderType">
        <el-select v-model="queryParams.senderType" placeholder="请选择" clearable>
          <el-option label="学生" value="student" />
          <el-option label="教师" value="teacher" />
          <el-option label="管理员" value="admin" />
          <el-option label="系统" value="system" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择" clearable>
          <el-option label="正常" value="0" />
          <el-option label="隐藏" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="内容" prop="content">
        <el-input v-model="queryParams.content" placeholder="请输入内容" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:liveChat:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:liveChat:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:liveChat:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="chatList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="直播间" align="center" prop="roomName" min-width="170" show-overflow-tooltip />
      <el-table-column label="发送人" align="center" prop="senderName" width="120" />
      <el-table-column label="类型" align="center" prop="senderType" width="90">
        <template slot-scope="scope">{{ senderTypeText(scope.row.senderType) }}</template>
      </el-table-column>
      <el-table-column label="学生" align="center" prop="studentName" width="110" />
      <el-table-column label="用户ID" align="center" prop="userId" width="90" />
      <el-table-column label="内容" align="left" prop="content" min-width="260" show-overflow-tooltip />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.status === '0' ? 'success' : 'info'">{{ scope.row.status === '0' ? '正常' : '隐藏' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="IP地址" align="center" prop="ipAddress" width="130" />
      <el-table-column label="发送时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="190">
        <template slot-scope="scope">
          <el-button size="mini" type="text" :icon="scope.row.status === '0' ? 'el-icon-view' : 'el-icon-check'" @click="handleStatus(scope.row)" v-hasPermi="['education:liveChat:edit']">{{ scope.row.status === '0' ? '隐藏' : '显示' }}</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:liveChat:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:liveChat:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="640px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="86px">
        <el-form-item label="发送人">
          <el-input v-model="form.senderName" disabled />
        </el-form-item>
        <el-form-item label="消息内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="4" placeholder="请输入消息内容" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="0">正常</el-radio>
            <el-radio label="1">隐藏</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listLiveChat, getLiveChat, delLiveChat, updateLiveChat, hideLiveChat, showLiveChat } from '@/api/education/live/liveChat'
import { optionLiveRoom } from '@/api/education/live/liveRoom'
import { optionStudent } from '@/api/education/user/student'
import { educationText } from '@/utils/educationDict'

export default {
  name: 'EduLiveChat',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      chatList: [],
      roomOptions: [],
      studentOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: undefined,
        studentId: undefined,
        senderName: undefined,
        senderType: undefined,
        content: undefined,
        status: undefined
      },
      form: {},
      rules: {
        content: [{ required: true, message: '消息内容不能为空', trigger: 'blur' }],
        status: [{ required: true, message: '状态不能为空', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getRoomOptions()
    this.getStudentOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listLiveChat(this.queryParams).then(response => {
        this.chatList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getRoomOptions() {
      optionLiveRoom().then(response => {
        this.roomOptions = response.data || []
      })
    },
    getStudentOptions() {
      optionStudent().then(response => {
        this.studentOptions = response.data || []
      })
    },
    senderTypeText(value) {
      return educationText('senderType', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        messageId: undefined,
        senderName: undefined,
        content: undefined,
        status: '0',
        remark: undefined
      }
      this.resetForm('form')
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
      this.ids = selection.map(item => item.messageId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleUpdate(row) {
      this.reset()
      const messageId = row.messageId || this.ids
      getLiveChat(messageId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改聊天消息'
      })
    },
    handleStatus(row) {
      const request = row.status === '0' ? hideLiveChat(row.messageId) : showLiveChat(row.messageId)
      request.then(() => {
        this.$modal.msgSuccess('操作成功')
        this.getList()
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          updateLiveChat(this.form).then(() => {
            this.$modal.msgSuccess('修改成功')
            this.open = false
            this.getList()
          })
        }
      })
    },
    handleDelete(row) {
      const messageIds = row.messageId || this.ids
      this.$modal.confirm('是否确认删除聊天消息编号为"' + messageIds + '"的数据项？').then(function() {
        return delLiveChat(messageIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/liveChat/export', {
        ...this.queryParams
      }, `liveChat_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
