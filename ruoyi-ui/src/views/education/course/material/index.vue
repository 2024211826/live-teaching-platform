<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable>
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="资料名" prop="materialName">
        <el-input v-model="queryParams.materialName" placeholder="请输入资料名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="类型" prop="materialType">
        <el-select v-model="queryParams.materialType" placeholder="请选择" clearable>
          <el-option label="文档" value="doc" />
          <el-option label="视频" value="video" />
          <el-option label="音频" value="audio" />
          <el-option label="图片" value="image" />
          <el-option label="压缩包" value="zip" />
          <el-option label="链接" value="link" />
          <el-option label="其他" value="other" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择" clearable>
          <el-option label="正常" value="0" />
          <el-option label="下架" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:material:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:material:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:material:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:material:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="materialList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="课程" align="center" prop="courseName" min-width="170" show-overflow-tooltip />
      <el-table-column label="课时" align="center" prop="lessonName" min-width="150" show-overflow-tooltip />
      <el-table-column label="资料名称" align="center" prop="materialName" min-width="180" show-overflow-tooltip />
      <el-table-column label="类型" align="center" prop="materialType" width="90">
        <template slot-scope="scope">{{ materialTypeText(scope.row.materialType) }}</template>
      </el-table-column>
      <el-table-column label="免费" align="center" prop="isFree" width="70">
        <template slot-scope="scope">{{ scope.row.isFree === '1' ? '是' : '否' }}</template>
      </el-table-column>
      <el-table-column label="下载" align="center" prop="downloadCount" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.status === '0' ? 'success' : 'info'">{{ scope.row.status === '0' ? '正常' : '下架' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">{{ parseTime(scope.row.createTime) }}</template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-download" @click="handleDownload(scope.row)" v-hasPermi="['education:material:query']">下载</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:material:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:material:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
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
            <el-form-item label="资料名称" prop="materialName">
              <el-input v-model="form.materialName" placeholder="请输入资料名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="资料类型" prop="materialType">
              <el-select v-model="form.materialType" style="width: 100%">
                <el-option label="文档" value="doc" />
                <el-option label="视频" value="video" />
                <el-option label="音频" value="audio" />
                <el-option label="图片" value="image" />
                <el-option label="压缩包" value="zip" />
                <el-option label="链接" value="link" />
                <el-option label="其他" value="other" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="16">
            <el-form-item label="资料地址" prop="fileUrl">
              <el-input v-model="form.fileUrl" placeholder="请输入资料URL或资源路径" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="文件大小" prop="fileSize">
              <el-input-number v-model="form.fileSize" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="免费" prop="isFree">
              <el-radio-group v-model="form.isFree">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">下架</el-radio>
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
import { listMaterial, getMaterial, delMaterial, addMaterial, updateMaterial, downloadMaterial } from '@/api/education/course/material'
import { optionCourse } from '@/api/education/course/course'
import { optionLesson } from '@/api/education/course/lesson'
import { educationText } from '@/utils/educationDict'

export default {
  name: 'EduCourseMaterial',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      materialList: [],
      courseOptions: [],
      lessonOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        courseId: undefined,
        materialName: undefined,
        materialType: undefined,
        status: undefined
      },
      form: {},
      rules: {
        courseId: [{ required: true, message: '课程不能为空', trigger: 'change' }],
        materialName: [{ required: true, message: '资料名称不能为空', trigger: 'blur' }],
        materialType: [{ required: true, message: '资料类型不能为空', trigger: 'change' }]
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
      listMaterial(this.queryParams).then(response => {
        this.materialList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getCourseOptions() {
      optionCourse().then(response => { this.courseOptions = response.data || [] })
    },
    handleCourseChange(courseId) {
      this.form.lessonId = undefined
      optionLesson({ courseId: courseId }).then(response => { this.lessonOptions = response.data || [] })
    },
    materialTypeText(value) {
      return educationText('materialType', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = { materialId: undefined, courseId: undefined, lessonId: undefined, materialName: undefined, materialType: 'doc', fileUrl: undefined, fileSize: 0, isFree: '0', status: '0', remark: undefined }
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
      this.ids = selection.map(item => item.materialId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加课程资料'
    },
    handleUpdate(row) {
      this.reset()
      const materialId = row.materialId || this.ids
      getMaterial(materialId).then(response => {
        this.form = response.data
        if (this.form.courseId) {
          optionLesson({ courseId: this.form.courseId }).then(res => { this.lessonOptions = res.data || [] })
        }
        this.open = true
        this.title = '修改课程资料'
      })
    },
    handleDownload(row) {
      downloadMaterial(row.materialId).then(() => {
        if (row.fileUrl) {
          window.open(row.fileUrl, '_blank')
        }
        this.getList()
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.materialId != null) {
            updateMaterial(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addMaterial(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const materialIds = row.materialId || this.ids
      this.$modal.confirm('是否确认删除课程资料编号为"' + materialIds + '"的数据项？').then(function() {
        return delMaterial(materialIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/material/export', { ...this.queryParams }, `material_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
