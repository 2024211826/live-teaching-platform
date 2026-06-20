<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="考试" prop="examId">
        <el-select v-model="queryParams.examId" placeholder="请选择考试" clearable filterable>
          <el-option v-for="exam in examOptions" :key="exam.examId" :label="exam.examName" :value="exam.examId" />
        </el-select>
      </el-form-item>
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="学生" prop="studentId">
        <el-select v-model="queryParams.studentId" placeholder="请选择学生" clearable filterable>
          <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="已提交" value="0" />
          <el-option label="已批改" value="1" />
          <el-option label="退回" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:examSubmit:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:examSubmit:edit']">批改/修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:examSubmit:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:examSubmit:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="submitList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="考试" align="center" prop="examName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课程" align="center" prop="courseName" min-width="150" show-overflow-tooltip />
      <el-table-column label="学生" align="center" prop="studentName" width="100" />
      <el-table-column label="客观题" align="center" prop="objectiveScore" width="90" />
      <el-table-column label="主观题" align="center" prop="subjectiveScore" width="90" />
      <el-table-column label="总分" align="center" prop="totalScore" width="90" />
      <el-table-column label="通过" align="center" prop="isPassed" width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.isPassed === '1' ? 'success' : 'info'">{{ scope.row.isPassed === '1' ? '是' : '否' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="提交时间" align="center" prop="submitTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.submitTime) }}</template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:examSubmit:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:examSubmit:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="860px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="考试" prop="examId">
              <el-select v-model="form.examId" placeholder="请选择考试" filterable style="width: 100%" @change="handleExamChange">
                <el-option v-for="exam in examOptions" :key="exam.examId" :label="exam.examName" :value="exam.examId" />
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
            <el-form-item label="学生" prop="studentId">
              <el-select v-model="form.studentId" placeholder="请选择学生" filterable style="width: 100%" @change="handleStudentChange">
                <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="用户ID" prop="userId">
              <el-input-number v-model="form.userId" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="答题内容" prop="answerContent">
              <el-input v-model="form.answerContent" type="textarea" :rows="4" placeholder="请输入答题内容或JSON记录" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="客观题分" prop="objectiveScore">
              <el-input-number v-model="form.objectiveScore" :min="0" :precision="2" :step="10" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="主观题分" prop="subjectiveScore">
              <el-input-number v-model="form.subjectiveScore" :min="0" :precision="2" :step="10" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="总分" prop="totalScore">
              <el-input-number v-model="form.totalScore" :min="0" :precision="2" :step="10" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="通过" prop="isPassed">
              <el-radio-group v-model="form.isPassed">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="答题时长" prop="duration">
              <el-input-number v-model="form.duration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">已提交</el-radio>
                <el-radio label="1">已批改</el-radio>
                <el-radio label="2">退回</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="提交时间" prop="submitTime">
              <el-date-picker v-model="form.submitTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择提交时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批改时间" prop="gradeTime">
              <el-date-picker v-model="form.gradeTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择批改时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批改人" prop="gradeBy">
              <el-input v-model="form.gradeBy" placeholder="请输入批改人" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="批改意见" prop="gradeRemark">
              <el-input v-model="form.gradeRemark" type="textarea" :rows="2" placeholder="请输入批改意见" />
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
import { listExamSubmit, getExamSubmit, delExamSubmit, addExamSubmit, updateExamSubmit } from '@/api/education/resource/examSubmit'
import { optionExam } from '@/api/education/resource/exam'
import { optionCourse } from '@/api/education/course/course'
import { optionStudent } from '@/api/education/user/student'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduExamSubmit',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      submitList: [],
      examOptions: [],
      courseOptions: [],
      studentOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        examId: undefined,
        courseId: undefined,
        studentId: undefined,
        status: undefined
      },
      form: {},
      rules: {
        examId: [{ required: true, message: '考试不能为空', trigger: 'change' }],
        studentId: [{ required: true, message: '学生不能为空', trigger: 'change' }],
        answerContent: [{ required: true, message: '答题内容不能为空', trigger: 'blur' }]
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
      listExamSubmit(this.queryParams).then(response => {
        this.submitList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getOptions() {
      optionExam().then(response => { this.examOptions = response.data || [] })
      optionCourse().then(response => { this.courseOptions = response.data || [] })
      optionStudent().then(response => { this.studentOptions = response.data || [] })
    },
    handleExamChange(examId) {
      const exam = this.examOptions.find(item => item.examId === examId)
      if (exam) {
        this.form.courseId = exam.courseId
      }
    },
    handleStudentChange(studentId) {
      const student = this.studentOptions.find(item => item.studentId === studentId)
      if (student) {
        this.form.userId = student.userId
      }
    },
    statusText(value) {
      return educationText('examSubmitStatus', value)
    },
    statusTag(value) {
      return educationTag('examSubmitStatusTag', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = { submitId: undefined, examId: undefined, courseId: undefined, studentId: undefined, userId: undefined, answerContent: undefined, objectiveScore: 0, subjectiveScore: 0, totalScore: 0, isPassed: '0', submitTime: undefined, duration: undefined, gradeBy: undefined, gradeTime: undefined, gradeRemark: undefined, status: '0' }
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
      this.ids = selection.map(item => item.submitId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加答题记录'
    },
    handleUpdate(row) {
      this.reset()
      const submitId = row.submitId || this.ids
      getExamSubmit(submitId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改答题记录'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.submitId != null) {
            updateExamSubmit(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addExamSubmit(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const submitIds = row.submitId || this.ids
      this.$modal.confirm('是否确认删除答题记录编号为"' + submitIds + '"的数据项？').then(function() {
        return delExamSubmit(submitIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/examSubmit/export', { ...this.queryParams }, `exam_submit_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
