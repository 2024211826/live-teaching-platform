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
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:favorite:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:favorite:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:favorite:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="favoriteList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学生" align="center" prop="studentName" width="120" />
      <el-table-column label="课程编码" align="center" prop="courseCode" width="150" />
      <el-table-column label="课程名称" align="center" prop="courseName" min-width="180" show-overflow-tooltip />
      <el-table-column label="收藏时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="100">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:favorite:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="560px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="82px">
        <el-form-item label="学生" prop="studentId">
          <el-select v-model="form.studentId" placeholder="请选择学生" filterable style="width: 100%">
            <el-option v-for="student in studentOptions" :key="student.studentId" :label="student.realName" :value="student.studentId" />
          </el-select>
        </el-form-item>
        <el-form-item label="课程" prop="courseId">
          <el-select v-model="form.courseId" placeholder="请选择课程" filterable style="width: 100%">
            <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
          </el-select>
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
import { listFavorite, delFavorite, addFavorite } from '@/api/education/user/favorite'
import { optionStudent } from '@/api/education/user/student'
import { optionCourse } from '@/api/education/course/course'

export default {
  name: 'EduCourseFavorite',
  data() {
    return {
      loading: true,
      ids: [],
      multiple: true,
      showSearch: true,
      total: 0,
      favoriteList: [],
      studentOptions: [],
      courseOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        studentId: undefined,
        courseId: undefined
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
      listFavorite(this.queryParams).then(response => {
        this.favoriteList = response.rows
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
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        favoriteId: undefined,
        studentId: undefined,
        courseId: undefined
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
      this.ids = selection.map(item => item.favoriteId)
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加课程收藏'
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          addFavorite(this.form).then(() => {
            this.$modal.msgSuccess('新增成功')
            this.open = false
            this.getList()
          })
        }
      })
    },
    handleDelete(row) {
      const favoriteIds = row.favoriteId || this.ids
      this.$modal.confirm('是否确认删除收藏编号为"' + favoriteIds + '"的数据项？').then(function() {
        return delFavorite(favoriteIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/favorite/export', {
        ...this.queryParams
      }, `favorite_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
