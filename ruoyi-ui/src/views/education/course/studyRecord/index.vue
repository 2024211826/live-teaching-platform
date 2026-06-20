<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="学生" prop="studentId">
        <el-select v-model="queryParams.studentId" placeholder="请选择学生" clearable filterable>
          <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
        </el-select>
      </el-form-item>
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="完成" prop="isCompleted">
        <el-select v-model="queryParams.isCompleted" placeholder="请选择" clearable>
          <el-option label="否" value="0" />
          <el-option label="是" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:studyRecord:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:studyRecord:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:studyRecord:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:studyRecord:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="recordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学生" align="center" prop="studentName" width="110" />
      <el-table-column label="课程" align="center" prop="courseName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课时" align="center" prop="lessonName" min-width="160" show-overflow-tooltip />
      <el-table-column label="学习时长" align="center" prop="studyDuration" width="100" />
      <el-table-column label="进度" align="center" prop="progress" width="120">
        <template slot-scope="scope">
          <el-progress :percentage="Number(scope.row.progress || 0)" :stroke-width="10" />
        </template>
      </el-table-column>
      <el-table-column label="位置" align="center" prop="lastPosition" width="90" />
      <el-table-column label="次数" align="center" prop="studyCount" width="80" />
      <el-table-column label="完成" align="center" prop="isCompleted" width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.isCompleted === '1' ? 'success' : 'info'">{{ scope.row.isCompleted === '1' ? '是' : '否' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="最后学习" align="center" prop="lastStudyTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.lastStudyTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:studyRecord:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:studyRecord:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="学生" prop="studentId">
              <el-select v-model="form.studentId" placeholder="请选择学生" filterable style="width: 100%">
                <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" filterable style="width: 100%" @change="loadLessonOptions">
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
            <el-form-item label="最后学习" prop="lastStudyTime">
              <el-date-picker v-model="form.lastStudyTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="学习时长" prop="studyDuration">
              <el-input-number v-model="form.studyDuration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="进度" prop="progress">
              <el-input-number v-model="form.progress" :min="0" :max="100" :precision="2" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="观看位置" prop="lastPosition">
              <el-input-number v-model="form.lastPosition" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学习次数" prop="studyCount">
              <el-input-number v-model="form.studyCount" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否完成" prop="isCompleted">
              <el-radio-group v-model="form.isCompleted">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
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
import { listStudyRecord, getStudyRecord, delStudyRecord, addStudyRecord, updateStudyRecord } from '@/api/education/course/studyRecord'
import { optionStudent } from '@/api/education/user/student'
import { optionCourse } from '@/api/education/course/course'
import { optionLesson } from '@/api/education/course/lesson'

export default {
  name: 'EduStudyRecord',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      recordList: [],
      studentOptions: [],
      courseOptions: [],
      lessonOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        studentId: undefined,
        courseId: undefined,
        isCompleted: undefined
      },
      form: {},
      rules: {
        studentId: [{ required: true, message: '学生不能为空', trigger: 'change' }],
        courseId: [{ required: true, message: '课程不能为空', trigger: 'change' }]
      }
    }
  },
  created() {
    this.getStudentOptions()
    this.getCourseOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listStudyRecord(this.queryParams).then(response => {
        this.recordList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getStudentOptions() {
      optionStudent().then(response => {
        this.studentOptions = response.data || []
      })
    },
    getCourseOptions() {
      optionCourse().then(response => {
        this.courseOptions = response.data || []
      })
    },
    loadLessonOptions(courseId) {
      this.form.lessonId = undefined
      optionLesson({ courseId: courseId }).then(response => {
        this.lessonOptions = response.data || []
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        recordId: undefined,
        studentId: undefined,
        courseId: undefined,
        lessonId: undefined,
        studyDuration: 0,
        progress: 0,
        lastPosition: 0,
        isCompleted: '0',
        studyCount: 1,
        lastStudyTime: undefined
      }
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
      this.ids = selection.map(item => item.recordId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加学习记录'
    },
    handleUpdate(row) {
      this.reset()
      const recordId = row.recordId || this.ids
      getStudyRecord(recordId).then(response => {
        this.form = response.data
        optionLesson({ courseId: this.form.courseId }).then(res => {
          this.lessonOptions = res.data || []
        })
        this.open = true
        this.title = '修改学习记录'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.recordId != null) {
            updateStudyRecord(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addStudyRecord(this.form).then(() => {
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
      this.$modal.confirm('是否确认删除学习记录编号为"' + recordIds + '"的数据项？').then(function() {
        return delStudyRecord(recordIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/studyRecord/export', {
        ...this.queryParams
      }, `studyRecord_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
