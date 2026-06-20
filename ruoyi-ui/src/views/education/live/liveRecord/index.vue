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
      <el-form-item label="设备" prop="deviceType">
        <el-select v-model="queryParams.deviceType" placeholder="请选择" clearable>
          <el-option label="PC" value="pc" />
          <el-option label="手机" value="mobile" />
          <el-option label="平板" value="tablet" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:liveRecord:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:liveRecord:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:liveRecord:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:liveRecord:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="recordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="直播间" align="center" prop="roomName" min-width="170" show-overflow-tooltip />
      <el-table-column label="学生" align="center" prop="studentName" width="110" />
      <el-table-column label="用户ID" align="center" prop="userId" width="100" />
      <el-table-column label="进入时间" align="center" prop="joinTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.joinTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="离开时间" align="center" prop="leaveTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.leaveTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="观看秒数" align="center" prop="watchDuration" width="100" />
      <el-table-column label="设备" align="center" prop="deviceType" width="90">
        <template slot-scope="scope">{{ deviceTypeText(scope.row.deviceType) }}</template>
      </el-table-column>
      <el-table-column label="IP地址" align="center" prop="ipAddress" width="130" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="190">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-switch-button" :disabled="!!scope.row.leaveTime" @click="handleLeave(scope.row)" v-hasPermi="['education:liveRecord:edit']">离开</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:liveRecord:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:liveRecord:remove']">删除</el-button>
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
              <el-select v-model="form.studentId" placeholder="请选择学生" clearable filterable style="width: 100%">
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
            <el-form-item label="设备类型" prop="deviceType">
              <el-select v-model="form.deviceType" clearable style="width: 100%">
                <el-option label="PC" value="pc" />
                <el-option label="手机" value="mobile" />
                <el-option label="平板" value="tablet" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="进入时间" prop="joinTime">
              <el-date-picker v-model="form.joinTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择进入时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="离开时间" prop="leaveTime">
              <el-date-picker v-model="form.leaveTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择离开时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="观看时长" prop="watchDuration">
              <el-input-number v-model="form.watchDuration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="IP地址" prop="ipAddress">
              <el-input v-model="form.ipAddress" placeholder="请输入IP地址" />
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
import { listLiveRecord, getLiveRecord, delLiveRecord, addLiveRecord, updateLiveRecord, leaveLiveRecord } from '@/api/education/live/liveRecord'
import { optionLiveRoom } from '@/api/education/live/liveRoom'
import { optionStudent } from '@/api/education/user/student'
import { educationText } from '@/utils/educationDict'

export default {
  name: 'EduLiveRecord',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      recordList: [],
      roomOptions: [],
      studentOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        roomId: undefined,
        studentId: undefined,
        deviceType: undefined
      },
      form: {},
      rules: {
        roomId: [{ required: true, message: '直播间不能为空', trigger: 'change' }],
        userId: [{ required: true, message: '用户ID不能为空', trigger: 'blur' }]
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
      listLiveRecord(this.queryParams).then(response => {
        this.recordList = response.rows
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
    deviceTypeText(value) {
      return educationText('deviceType', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        recordId: undefined,
        roomId: undefined,
        studentId: undefined,
        userId: undefined,
        joinTime: undefined,
        leaveTime: undefined,
        watchDuration: 0,
        deviceType: 'pc',
        ipAddress: undefined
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
      this.ids = selection.map(item => item.recordId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加直播记录'
    },
    handleUpdate(row) {
      this.reset()
      const recordId = row.recordId || this.ids
      getLiveRecord(recordId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改直播记录'
      })
    },
    handleLeave(row) {
      leaveLiveRecord(row.recordId).then(() => {
        this.$modal.msgSuccess('操作成功')
        this.getList()
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.recordId != null) {
            updateLiveRecord(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addLiveRecord(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const recordIds = row.recordId || this.ids
      this.$modal.confirm('是否确认删除直播记录编号为"' + recordIds + '"的数据项？').then(function() {
        return delLiveRecord(recordIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/liveRecord/export', {
        ...this.queryParams
      }, `liveRecord_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
