<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="标题" prop="title">
        <el-input v-model="queryParams.title" placeholder="请输入作业标题" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="草稿" value="0" />
          <el-option label="已发布" value="1" />
          <el-option label="已截止" value="2" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:homework:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:homework:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:homework:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:homework:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="homeworkList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="课程" align="center" prop="courseName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课时" align="center" prop="lessonName" min-width="150" show-overflow-tooltip />
      <el-table-column label="教师" align="center" prop="teacherName" width="100" />
      <el-table-column label="作业标题" align="center" prop="title" min-width="180" show-overflow-tooltip />
      <el-table-column label="总分" align="center" prop="totalScore" width="90" />
      <el-table-column label="提交数" align="center" prop="submitCount" width="90" />
      <el-table-column label="截止时间" align="center" prop="deadline" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.deadline) }}</template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTag(scope.row.status)">{{ statusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:homework:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:homework:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="820px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" filterable style="width: 100%" @change="handleCourseChange">
                <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课时" prop="lessonId">
              <el-select v-model="form.lessonId" placeholder="请选择课时" clearable filterable style="width: 100%">
                <el-option v-for="lesson in lessonOptions" :key="lesson.lessonId" :label="lesson.lessonName" :value="lesson.lessonId" />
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
            <el-form-item label="作业标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入作业标题" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="作业内容" prop="content">
              <el-input v-model="form.content" type="textarea" :rows="3" placeholder="请输入作业内容" />
            </el-form-item>
          </el-col>
          <el-col :span="16">
            <el-form-item label="附件地址" prop="attachmentUrl">
              <el-input v-model="form.attachmentUrl" placeholder="请输入附件URL或资源路径" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="总分" prop="totalScore">
              <el-input-number v-model="form.totalScore" :min="0" :precision="2" :step="10" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开始时间" prop="startTime">
              <el-date-picker v-model="form.startTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择开始时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="截止时间" prop="deadline">
              <el-date-picker v-model="form.deadline" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择截止时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">草稿</el-radio>
                <el-radio label="1">已发布</el-radio>
                <el-radio label="2">已截止</el-radio>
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
import { listHomework, getHomework, delHomework, addHomework, updateHomework } from '@/api/education/resource/homework'
import { optionCourse } from '@/api/education/course/course'
import { optionLesson } from '@/api/education/course/lesson'
import { optionTeacher } from '@/api/education/user/teacher'
import { educationText, educationTag } from '@/utils/educationDict'

export default {
  name: 'EduHomework',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      homeworkList: [],
      courseOptions: [],
      lessonOptions: [],
      teacherOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        courseId: undefined,
        title: undefined,
        status: undefined
      },
      form: {},
      rules: {
        courseId: [{ required: true, message: '课程不能为空', trigger: 'change' }],
        teacherId: [{ required: true, message: '教师不能为空', trigger: 'change' }],
        title: [{ required: true, message: '作业标题不能为空', trigger: 'blur' }]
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
      listHomework(this.queryParams).then(response => {
        this.homeworkList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getOptions() {
      optionCourse().then(response => { this.courseOptions = response.data || [] })
      optionTeacher().then(response => { this.teacherOptions = response.data || [] })
    },
    handleCourseChange(courseId) {
      this.form.lessonId = undefined
      optionLesson({ courseId: courseId }).then(response => { this.lessonOptions = response.data || [] })
    },
    statusText(value) {
      return educationText('homeworkStatus', value)
    },
    statusTag(value) {
      return educationTag('homeworkStatusTag', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = { homeworkId: undefined, courseId: undefined, lessonId: undefined, teacherId: undefined, title: undefined, content: undefined, attachmentUrl: undefined, startTime: undefined, deadline: undefined, totalScore: 100, status: '0', remark: undefined }
      this.lessonOptions = []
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
      this.ids = selection.map(item => item.homeworkId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加作业'
    },
    handleUpdate(row) {
      this.reset()
      const homeworkId = row.homeworkId || this.ids
      getHomework(homeworkId).then(response => {
        this.form = response.data
        if (this.form.courseId) {
          optionLesson({ courseId: this.form.courseId }).then(res => { this.lessonOptions = res.data || [] })
        }
        this.open = true
        this.title = '修改作业'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.homeworkId != null) {
            updateHomework(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addHomework(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const homeworkIds = row.homeworkId || this.ids
      this.$modal.confirm('是否确认删除作业编号为"' + homeworkIds + '"的数据项？').then(function() {
        return delHomework(homeworkIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/homework/export', { ...this.queryParams }, `homework_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
