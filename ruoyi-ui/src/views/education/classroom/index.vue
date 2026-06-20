<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="教室名" prop="classroomName">
        <el-input v-model="queryParams.classroomName" placeholder="请输入教室名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="编码" prop="classroomCode">
        <el-input v-model="queryParams.classroomCode" placeholder="请输入教室编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="类型" prop="classroomType">
        <el-select v-model="queryParams.classroomType" placeholder="请选择类型" clearable>
          <el-option label="虚拟直播间" value="virtual" />
          <el-option label="普通教室" value="normal" />
          <el-option label="多媒体" value="multimedia" />
          <el-option label="实验室" value="laboratory" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="正常" value="0" />
          <el-option label="维修中" value="1" />
          <el-option label="已停用" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:classroom:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:classroom:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:classroom:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:classroom:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="classroomList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="教室编码" align="center" prop="classroomCode" min-width="120" />
      <el-table-column label="教室名称" align="center" prop="classroomName" min-width="150" />
      <el-table-column label="类型" align="center" prop="classroomType" width="110">
        <template slot-scope="scope">{{ classroomTypeText(scope.row.classroomType) }}</template>
      </el-table-column>
      <el-table-column label="容量" align="center" prop="capacity" width="80" />
      <el-table-column label="位置" align="center" prop="location" min-width="140" show-overflow-tooltip />
      <el-table-column label="设备" align="center" prop="equipment" min-width="180" show-overflow-tooltip />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="classroomStatusTag(scope.row.status)">{{ classroomStatusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:classroom:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:classroom:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="教室名称" prop="classroomName">
              <el-input v-model="form.classroomName" placeholder="请输入教室名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="教室编码" prop="classroomCode">
              <el-input v-model="form.classroomCode" placeholder="请输入教室编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="教室类型" prop="classroomType">
              <el-select v-model="form.classroomType" placeholder="请选择教室类型" style="width: 100%">
                <el-option label="虚拟直播间" value="virtual" />
                <el-option label="普通教室" value="normal" />
                <el-option label="多媒体" value="multimedia" />
                <el-option label="实验室" value="laboratory" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="容量" prop="capacity">
              <el-input-number v-model="form.capacity" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="位置" prop="location">
              <el-input v-model="form.location" placeholder="请输入教室位置" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">维修中</el-radio>
                <el-radio label="2">已停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="设备信息" prop="equipment">
              <el-input v-model="form.equipment" type="textarea" :rows="2" placeholder="请输入设备信息" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="教室描述" prop="description">
              <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入教室描述" />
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
import { listClassroom, getClassroom, delClassroom, addClassroom, updateClassroom } from '@/api/education/classroom/classroom'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduClassroom',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      classroomList: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        classroomName: undefined,
        classroomCode: undefined,
        classroomType: undefined,
        status: undefined
      },
      form: {},
      rules: {
        classroomName: [{ required: true, message: '教室名称不能为空', trigger: 'blur' }],
        classroomCode: [{ required: true, message: '教室编码不能为空', trigger: 'blur' }],
        classroomType: [{ required: true, message: '教室类型不能为空', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listClassroom(this.queryParams).then(response => {
        this.classroomList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    classroomTypeText(value) {
      return educationText('classroomType', value)
    },
    classroomStatusText(value) {
      return educationText('classroomStatus', value, '正常')
    },
    classroomStatusTag(value) {
      return educationTag('classroomStatusTag', value, 'info')
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        classroomId: undefined,
        classroomName: undefined,
        classroomCode: undefined,
        classroomType: 'virtual',
        capacity: 0,
        location: undefined,
        equipment: undefined,
        description: undefined,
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
      this.ids = selection.map(item => item.classroomId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加教室'
    },
    handleUpdate(row) {
      this.reset()
      const classroomId = row.classroomId || this.ids
      getClassroom(classroomId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改教室'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.classroomId != null) {
            updateClassroom(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addClassroom(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const classroomIds = row.classroomId || this.ids
      this.$modal.confirm('是否确认删除教室编号为"' + classroomIds + '"的数据项？').then(function() {
        return delClassroom(classroomIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/classroom/export', {
        ...this.queryParams
      }, `classroom_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
