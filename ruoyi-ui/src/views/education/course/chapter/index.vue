<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="章节名" prop="chapterName">
        <el-input v-model="queryParams.chapterName" placeholder="请输入章节名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="免费" prop="isFree">
        <el-select v-model="queryParams.isFree" placeholder="请选择" clearable>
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:chapter:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:chapter:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:chapter:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:chapter:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="chapterList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="课程" align="center" prop="courseName" min-width="180" show-overflow-tooltip />
      <el-table-column label="序号" align="center" prop="chapterNo" width="80" />
      <el-table-column label="章节名称" align="center" prop="chapterName" min-width="180" show-overflow-tooltip />
      <el-table-column label="时长" align="center" prop="duration" width="90" />
      <el-table-column label="课时" align="center" prop="lessonCount" width="90" />
      <el-table-column label="免费" align="center" prop="isFree" width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.isFree === '1' ? 'success' : 'info'">{{ scope.row.isFree === '1' ? '是' : '否' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:chapter:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:chapter:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="720px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="所属课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" filterable style="width: 100%">
                <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="章节名称" prop="chapterName">
              <el-input v-model="form.chapterName" placeholder="请输入章节名称" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="章节序号" prop="chapterNo">
              <el-input-number v-model="form.chapterNo" :min="1" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="章节时长" prop="duration">
              <el-input-number v-model="form.duration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="免费试看" prop="isFree">
              <el-radio-group v-model="form.isFree">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="章节描述" prop="description">
              <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入章节描述" />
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
import { listChapter, getChapter, delChapter, addChapter, updateChapter } from '@/api/education/course/chapter'
import { optionCourse } from '@/api/education/course/course'

export default {
  name: 'EduChapter',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      chapterList: [],
      courseOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        courseId: undefined,
        chapterName: undefined,
        isFree: undefined
      },
      form: {},
      rules: {
        courseId: [{ required: true, message: '所属课程不能为空', trigger: 'change' }],
        chapterName: [{ required: true, message: '章节名称不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getCourseOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listChapter(this.queryParams).then(response => {
        this.chapterList = response.rows
        this.total = response.total
        this.loading = false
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
        chapterId: undefined,
        courseId: undefined,
        chapterName: undefined,
        chapterNo: undefined,
        duration: 0,
        isFree: '0',
        description: undefined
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
      this.ids = selection.map(item => item.chapterId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加课程章节'
    },
    handleUpdate(row) {
      this.reset()
      const chapterId = row.chapterId || this.ids
      getChapter(chapterId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改课程章节'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.chapterId != null) {
            updateChapter(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addChapter(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const chapterIds = row.chapterId || this.ids
      this.$modal.confirm('是否确认删除章节编号为"' + chapterIds + '"的数据项？').then(function() {
        return delChapter(chapterIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/chapter/export', {
        ...this.queryParams
      }, `chapter_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
