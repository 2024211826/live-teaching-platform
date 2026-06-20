<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="考试名" prop="examName">
        <el-input v-model="queryParams.examName" placeholder="请输入考试名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="类型" prop="examType">
        <el-select v-model="queryParams.examType" placeholder="请选择类型" clearable>
          <el-option label="练习" value="practice" />
          <el-option label="测验" value="quiz" />
          <el-option label="期中" value="midterm" />
          <el-option label="期末" value="final" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="草稿" value="0" />
          <el-option label="已发布" value="1" />
          <el-option label="已结束" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:exam:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:exam:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:exam:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:exam:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="examList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="课程" align="center" prop="courseName" min-width="170" show-overflow-tooltip />
      <el-table-column label="教师" align="center" prop="teacherName" width="100" />
      <el-table-column label="考试名称" align="center" prop="examName" min-width="180" show-overflow-tooltip />
      <el-table-column label="类型" align="center" prop="examType" width="90">
        <template slot-scope="scope">{{ examTypeText(scope.row.examType) }}</template>
      </el-table-column>
      <el-table-column label="时长" align="center" prop="duration" width="80" />
      <el-table-column label="总分" align="center" prop="totalScore" width="80" />
      <el-table-column label="及格分" align="center" prop="passScore" width="90" />
      <el-table-column label="题目" align="center" prop="questionCount" width="80" />
      <el-table-column label="提交" align="center" prop="submitCount" width="80" />
      <el-table-column label="开始时间" align="center" prop="startTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.startTime) }}</template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:exam:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:exam:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="820px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" filterable style="width: 100%">
                <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="教师" prop="teacherId">
              <el-select v-model="form.teacherId" placeholder="请选择教师" filterable style="width: 100%">
                <el-option v-for="teacher in teacherOptions" :key="teacher.teacherId" :label="teacher.realName" :value="teacher.teacherId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考试名称" prop="examName">
              <el-input v-model="form.examName" placeholder="请输入考试名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="考试类型" prop="examType">
              <el-select v-model="form.examType" placeholder="请选择考试类型" style="width: 100%">
                <el-option label="练习" value="practice" />
                <el-option label="测验" value="quiz" />
                <el-option label="期中" value="midterm" />
                <el-option label="期末" value="final" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开始时间" prop="startTime">
              <el-date-picker v-model="form.startTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择开始时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间" prop="endTime">
              <el-date-picker v-model="form.endTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择结束时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="时长分钟" prop="duration">
              <el-input-number v-model="form.duration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="总分" prop="totalScore">
              <el-input-number v-model="form.totalScore" :min="0" :precision="2" :step="10" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="及格分" prop="passScore">
              <el-input-number v-model="form.passScore" :min="0" :precision="2" :step="10" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">草稿</el-radio>
                <el-radio label="1">已发布</el-radio>
                <el-radio label="2">已结束</el-radio>
              </el-radio-group>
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
import { listExam, getExam, delExam, addExam, updateExam } from '@/api/education/resource/exam'
import { optionCourse } from '@/api/education/course/course'
import { optionTeacher } from '@/api/education/user/teacher'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduExam',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      examList: [],
      courseOptions: [],
      teacherOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        courseId: undefined,
        examName: undefined,
        examType: undefined,
        status: undefined
      },
      form: {},
      rules: {
        courseId: [{ required: true, message: '课程不能为空', trigger: 'change' }],
        teacherId: [{ required: true, message: '教师不能为空', trigger: 'change' }],
        examName: [{ required: true, message: '考试名称不能为空', trigger: 'blur' }],
        examType: [{ required: true, message: '考试类型不能为空', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listExam(this.queryParams).then(response => {
        this.examList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getOptions() {
      optionCourse().then(response => { this.courseOptions = response.data || [] })
      optionTeacher().then(response => { this.teacherOptions = response.data || [] })
    },
    examTypeText(value) {
      return educationText('examType', value)
    },
    statusText(value) {
      return educationText('examStatus', value)
    },
    statusTag(value) {
      return educationTag('examStatusTag', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = { examId: undefined, courseId: undefined, teacherId: undefined, examName: undefined, examType: 'quiz', startTime: undefined, endTime: undefined, duration: 90, totalScore: 100, passScore: 60, status: '0', remark: undefined }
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
      this.ids = selection.map(item => item.examId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加考试'
    },
    handleUpdate(row) {
      this.reset()
      const examId = row.examId || this.ids
      getExam(examId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改考试'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.examId != null) {
            updateExam(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addExam(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const examIds = row.examId || this.ids
      this.$modal.confirm('是否确认删除考试编号为"' + examIds + '"的数据项？').then(function() {
        return delExam(examIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/exam/export', { ...this.queryParams }, `exam_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
