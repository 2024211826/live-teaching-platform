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
      <el-form-item label="对象" prop="targetName">
        <el-input v-model="queryParams.targetName" placeholder="请输入对象" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择" clearable>
          <el-option label="生效" value="0" />
          <el-option label="解除" value="1" />
          <el-option label="过期" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:liveMute:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:liveMute:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:liveMute:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:liveMute:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="muteList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="直播间" align="center" prop="roomName" min-width="170" show-overflow-tooltip />
      <el-table-column label="对象" align="center" prop="targetName" width="120" />
      <el-table-column label="学生" align="center" prop="studentName" width="110" />
      <el-table-column label="用户ID" align="center" prop="userId" width="90" />
      <el-table-column label="原因" align="left" prop="muteReason" min-width="220" show-overflow-tooltip />
      <el-table-column label="开始时间" align="center" prop="startTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结束时间" align="center" prop="endTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endTime) || '不限' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-unlock" :disabled="scope.row.status !== '0'" @click="handleRelease(scope.row)" v-hasPermi="['education:liveMute:edit']">解除</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:liveMute:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:liveMute:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="直播间" prop="roomId">
              <el-select v-model="form.roomId" placeholder="请选择直播间" filterable style="width: 100%">
                <el-option v-for="room in roomOptions" :key="room.roomId" :label="room.roomName" :value="room.roomId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学生" prop="studentId">
              <el-select v-model="form.studentId" placeholder="请选择学生" clearable filterable style="width: 100%" @change="handleStudentChange">
                <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户ID" prop="userId">
              <el-input-number v-model="form.userId" :min="1" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="对象名称" prop="targetName">
              <el-input v-model="form.targetName" placeholder="请输入被禁言对象" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开始时间" prop="startTime">
              <el-date-picker v-model="form.startTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="默认当前时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间" prop="endTime">
              <el-date-picker v-model="form.endTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="不填表示不限时" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">生效</el-radio>
                <el-radio label="1">解除</el-radio>
                <el-radio label="2">过期</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="禁言原因" prop="muteReason">
              <el-input v-model="form.muteReason" type="textarea" :rows="3" placeholder="请输入禁言原因" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="请输入备注" />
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
import { listLiveMute, getLiveMute, delLiveMute, addLiveMute, updateLiveMute, releaseLiveMute } from '@/api/education/live/liveMute'
import { optionLiveRoom } from '@/api/education/live/liveRoom'
import { optionStudent } from '@/api/education/user/student'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduLiveMute',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      muteList: [],
      roomOptions: [],
      studentOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: undefined,
        studentId: undefined,
        targetName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        roomId: [{ required: true, message: '直播间不能为空', trigger: 'change' }],
        targetName: [{ required: true, message: '对象名称不能为空', trigger: 'blur' }],
        muteReason: [{ required: true, message: '禁言原因不能为空', trigger: 'blur' }],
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
      listLiveMute(this.queryParams).then(response => {
        this.muteList = response.rows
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
    statusText(value) {
      return educationText('liveMuteStatus', value)
    },
    statusTag(value) {
      return educationTag('liveMuteStatusTag', value, 'info')
    },
    handleStudentChange(studentId) {
      const student = this.studentOptions.find(item => item.studentId === studentId)
      if (student) {
        this.form.userId = student.userId || this.form.userId
        this.form.targetName = student.realName || this.form.targetName
      }
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        muteId: undefined,
        roomId: undefined,
        userId: undefined,
        studentId: undefined,
        targetName: undefined,
        muteReason: undefined,
        startTime: undefined,
        endTime: undefined,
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
      this.ids = selection.map(item => item.muteId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加直播禁言'
    },
    handleUpdate(row) {
      this.reset()
      const muteId = row.muteId || this.ids
      getLiveMute(muteId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改直播禁言'
      })
    },
    handleRelease(row) {
      this.$modal.confirm('是否确认解除"' + row.targetName + '"的直播禁言？').then(function() {
        return releaseLiveMute(row.muteId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('解除成功')
      }).catch(() => {})
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.muteId != null) {
            updateLiveMute(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addLiveMute(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const muteIds = row.muteId || this.ids
      this.$modal.confirm('是否确认删除直播禁言编号为"' + muteIds + '"的数据项？').then(function() {
        return delLiveMute(muteIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/liveMute/export', {
        ...this.queryParams
      }, `liveMute_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
