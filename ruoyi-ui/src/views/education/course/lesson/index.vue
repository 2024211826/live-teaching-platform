<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="课程" prop="courseId">
        <el-select v-model="queryParams.courseId" placeholder="请选择课程" clearable filterable @change="getChapterOptions">
          <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="章节" prop="chapterId">
        <el-select v-model="queryParams.chapterId" placeholder="请选择章节" clearable filterable>
          <el-option v-for="chapter in chapterOptions" :key="chapter.chapterId" :label="chapter.chapterName" :value="chapter.chapterId" />
        </el-select>
      </el-form-item>
      <el-form-item label="课时名" prop="lessonName">
        <el-input v-model="queryParams.lessonName" placeholder="请输入课时名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="类型" prop="lessonType">
        <el-select v-model="queryParams.lessonType" placeholder="请选择" clearable>
          <el-option label="视频" value="video" />
          <el-option label="音频" value="audio" />
          <el-option label="直播" value="live" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:lesson:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:lesson:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:lesson:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:lesson:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="lessonList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="课程" align="center" prop="courseName" min-width="180" show-overflow-tooltip />
      <el-table-column label="章节" align="center" prop="chapterName" min-width="160" show-overflow-tooltip />
      <el-table-column label="序号" align="center" prop="lessonNo" width="80" />
      <el-table-column label="课时名称" align="center" prop="lessonName" min-width="180" show-overflow-tooltip />
      <el-table-column label="视频资源" align="center" prop="videoName" min-width="160" show-overflow-tooltip />
      <el-table-column label="类型" align="center" prop="lessonType" width="90">
        <template slot-scope="scope">{{ lessonTypeText(scope.row.lessonType) }}</template>
      </el-table-column>
      <el-table-column label="时长" align="center" prop="videoDuration" width="90" />
      <el-table-column label="观看" align="center" prop="viewCount" width="90" />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.status === '0' ? 'success' : 'danger'">{{ scope.row.status === '0' ? '正常' : '禁用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:lesson:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:lesson:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="820px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="所属课程" prop="courseId">
              <el-select v-model="form.courseId" placeholder="请选择课程" filterable style="width: 100%" @change="handleFormCourseChange">
                <el-option v-for="course in courseOptions" :key="course.courseId" :label="course.courseName" :value="course.courseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属章节" prop="chapterId">
              <el-select v-model="form.chapterId" placeholder="请选择章节" filterable style="width: 100%">
                <el-option v-for="chapter in formChapterOptions" :key="chapter.chapterId" :label="chapter.chapterName" :value="chapter.chapterId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="课时名称" prop="lessonName">
              <el-input v-model="form.lessonName" placeholder="请输入课时名称" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="课时序号" prop="lessonNo">
              <el-input-number v-model="form.lessonNo" :min="1" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-form-item label="课时类型" prop="lessonType">
              <el-select v-model="form.lessonType" style="width: 100%">
                <el-option label="视频" value="video" />
                <el-option label="音频" value="audio" />
                <el-option label="直播" value="live" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="视频时长" prop="videoDuration">
              <el-input-number v-model="form.videoDuration" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="16">
            <el-form-item label="关联视频" prop="videoId">
              <el-select v-model="form.videoId" placeholder="请选择已审核视频" clearable filterable style="width: 100%" @change="handleVideoChange">
                <el-option v-for="video in videoOptions" :key="video.videoId" :label="video.videoName" :value="video.videoId" />
              </el-select>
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
          <el-col :span="8">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">禁用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="视频地址" prop="videoUrl">
              <el-input v-model="form.videoUrl" placeholder="可填写视频、音频或直播回放地址" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="课时描述" prop="description">
              <el-input v-model="form.description" type="textarea" :rows="3" placeholder="请输入课时描述" />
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
import { listLesson, getLesson, delLesson, addLesson, updateLesson } from '@/api/education/course/lesson'
import { optionCourse } from '@/api/education/course/course'
import { optionChapter } from '@/api/education/course/chapter'
import { optionVideo } from '@/api/education/course/video'
import { educationText } from '@/utils/educationDict'

export default {
  name: 'EduLesson',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      lessonList: [],
      courseOptions: [],
      chapterOptions: [],
      formChapterOptions: [],
      videoOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        courseId: undefined,
        chapterId: undefined,
        lessonName: undefined,
        lessonType: undefined
      },
      form: {},
      rules: {
        courseId: [{ required: true, message: '所属课程不能为空', trigger: 'change' }],
        chapterId: [{ required: true, message: '所属章节不能为空', trigger: 'change' }],
        lessonName: [{ required: true, message: '课时名称不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getCourseOptions()
    this.getChapterOptions()
    this.getVideoOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listLesson(this.queryParams).then(response => {
        this.lessonList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getCourseOptions() {
      optionCourse().then(response => {
        this.courseOptions = response.data || []
      })
    },
    getChapterOptions() {
      optionChapter({ courseId: this.queryParams.courseId }).then(response => {
        this.chapterOptions = response.data || []
      })
    },
    getVideoOptions() {
      optionVideo({ status: '1' }).then(response => {
        this.videoOptions = response.data || []
      })
    },
    handleFormCourseChange(courseId) {
      this.form.chapterId = undefined
      this.getFormChapterOptions(courseId)
    },
    getFormChapterOptions(courseId) {
      optionChapter({ courseId: courseId }).then(response => {
        this.formChapterOptions = response.data || []
      })
    },
    handleVideoChange(videoId) {
      const video = this.videoOptions.find(item => item.videoId === videoId)
      if (video) {
        this.form.videoUrl = video.videoUrl
        this.form.videoDuration = video.duration || 0
        this.form.coverImage = video.coverImage
      }
    },
    lessonTypeText(value) {
      return educationText('lessonType', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        lessonId: undefined,
        courseId: undefined,
        chapterId: undefined,
        lessonName: undefined,
        lessonNo: undefined,
        lessonType: 'video',
        videoId: undefined,
        videoDuration: 0,
        videoUrl: undefined,
        coverImage: undefined,
        isFree: '0',
        status: '0',
        description: undefined
      }
      this.formChapterOptions = []
      this.resetForm('form')
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.getChapterOptions()
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.lessonId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加课程课时'
    },
    handleUpdate(row) {
      this.reset()
      const lessonId = row.lessonId || this.ids
      getLesson(lessonId).then(response => {
        this.form = response.data
        this.getFormChapterOptions(this.form.courseId)
        this.open = true
        this.title = '修改课程课时'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.lessonId != null) {
            updateLesson(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addLesson(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const lessonIds = row.lessonId || this.ids
      this.$modal.confirm('是否确认删除课时编号为"' + lessonIds + '"的数据项？').then(function() {
        return delLesson(lessonIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/lesson/export', {
        ...this.queryParams
      }, `lesson_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
