<template>
  <div class="app-container portal-page">
    <el-page-header content="课程详情" @back="$router.back()" />

    <CourseHeader
      :loading="loading"
      :course="course"
      :favorite-info="favoriteInfo"
      @enroll="handleEnroll"
      @toggle-favorite="toggleFavorite"
      @refresh-access="loadContent"
    />

    <ChapterList
      :content="content"
      :records="records"
      :has-access="hasAccess"
      :active-chapters.sync="activeChapters"
      @mark-progress="markProgress"
    />

    <ResourceTabs
      :has-access="hasAccess"
      :resource-tab.sync="resourceTab"
      :loading="resourceLoading"
      :materials="materials"
      :homeworks="homeworks"
      :exams="exams"
      @refresh="loadTeachingResources"
      @download-material="downloadMaterial"
      @open-homework="openHomeworkSubmit"
      @open-exam="openExam"
    />

    <CommentPanel
      ref="commentPanel"
      :comments="comments"
      :loading="commentLoading"
      :submitting="commentSubmitting"
      @refresh="loadComments"
      @submit="submitComment"
    />

    <HomeworkDialog
      :visible.sync="homeworkDialog"
      :homework="selectedHomework"
      :submitting="homeworkSubmitting"
      @submit="submitHomework"
    />

    <ExamDialog
      :visible.sync="examDialog"
      :exam-detail="examDetail"
      :submitting="examSubmitting"
      @submit="submitExam"
    />
  </div>
</template>

<script>
import {
  getPortalCourse,
  getPortalCourseChapters,
  getPortalCourseContent,
  enrollPortalCourse,
  checkPortalCourseAccess,
  getPortalCourseFavorite,
  favoritePortalCourse,
  unfavoritePortalCourse,
  listPortalCourseComments,
  addPortalCourseComment,
  listPortalCourseMaterials,
  downloadPortalCourseMaterial,
  listPortalCourseHomeworks,
  submitPortalHomework,
  listPortalCourseExams,
  getPortalCourseExam,
  submitPortalExam
} from '@/api/portal/course'
import { savePortalStudyProgress, getPortalStudyReport } from '@/api/portal/study'
import CourseHeader from './components/CourseHeader'
import ChapterList from './components/ChapterList'
import ResourceTabs from './components/ResourceTabs'
import CommentPanel from './components/CommentPanel'
import HomeworkDialog from './components/HomeworkDialog'
import ExamDialog from './components/ExamDialog'

export default {
  name: 'PortalStudentCourseDetail',
  components: {
    CourseHeader,
    ChapterList,
    ResourceTabs,
    CommentPanel,
    HomeworkDialog,
    ExamDialog
  },
  data() {
    return {
      loading: true,
      courseId: undefined,
      course: {},
      content: [],
      records: [],
      hasAccess: false,
      activeChapters: [],
      favoriteInfo: {
        favorited: false,
        favoriteCount: 0
      },
      comments: [],
      commentLoading: false,
      commentSubmitting: false,
      resourceTab: 'materials',
      resourceLoading: false,
      materials: [],
      homeworks: [],
      exams: [],
      homeworkDialog: false,
      homeworkSubmitting: false,
      selectedHomework: null,
      examDialog: false,
      examSubmitting: false,
      selectedExam: null,
      examDetail: {
        exam: null,
        questions: [],
        submit: null
      }
    }
  },
  created() {
    this.courseId = this.$route.query.courseId
    this.loadPage()
  },
  methods: {
    loadPage() {
      this.loading = true
      Promise.all([
        getPortalCourse(this.courseId),
        getPortalStudyReport(),
        getPortalCourseFavorite(this.courseId),
        listPortalCourseComments(this.courseId)
      ]).then(([courseRes, reportRes, favoriteRes, commentRes]) => {
        this.course = courseRes.data || {}
        this.records = (reportRes.data && reportRes.data.records) || []
        this.favoriteInfo = favoriteRes.data || { favorited: false, favoriteCount: 0 }
        this.comments = commentRes.data || []
        return this.loadContent()
      }).finally(() => {
        this.loading = false
      })
    },
    loadContent() {
      return checkPortalCourseAccess(this.courseId).then(accessRes => {
        const access = accessRes.data || {}
        this.hasAccess = access.hasAccess === true
        return this.hasAccess ? getPortalCourseContent(this.courseId) : getPortalCourseChapters(this.courseId)
      }).then(contentRes => {
        this.content = contentRes.data || []
        this.activeChapters = this.content.map(item => item.chapter.chapterId)
        if (this.hasAccess) {
          this.loadTeachingResources()
        } else {
          this.clearTeachingResources()
        }
      })
    },
    handleEnroll() {
      enrollPortalCourse(this.courseId).then(() => {
        this.$modal.msgSuccess('报名成功')
        this.loadContent()
      })
    },
    toggleFavorite() {
      const request = this.favoriteInfo.favorited ? unfavoritePortalCourse : favoritePortalCourse
      request(this.courseId).then(response => {
        this.favoriteInfo = response.data || { favorited: false, favoriteCount: 0 }
        this.$modal.msgSuccess(this.favoriteInfo.favorited ? '已收藏' : '已取消收藏')
      })
    },
    loadComments() {
      this.commentLoading = true
      return listPortalCourseComments(this.courseId).then(response => {
        this.comments = response.data || []
        this.commentLoading = false
      }).catch(() => {
        this.commentLoading = false
      })
    },
    submitComment(payload) {
      this.commentSubmitting = true
      addPortalCourseComment(this.courseId, payload).then(() => {
        this.$modal.msgSuccess('评论已发布')
        if (this.$refs.commentPanel) {
          this.$refs.commentPanel.resetForm()
        }
        return this.loadComments()
      }).finally(() => {
        this.commentSubmitting = false
      })
    },
    markProgress(lesson, minutes) {
      savePortalStudyProgress({
        courseId: Number(this.courseId),
        lessonId: lesson.lessonId,
        studyDuration: minutes * 60,
        progress: 100,
        lastPosition: lesson.videoDuration || minutes * 60,
        isCompleted: '1'
      }).then(() => {
        this.$modal.msgSuccess('学习进度已保存')
        return getPortalStudyReport()
      }).then(response => {
        this.records = (response.data && response.data.records) || []
      })
    },
    loadTeachingResources() {
      if (!this.hasAccess) {
        this.clearTeachingResources()
        return Promise.resolve()
      }
      this.resourceLoading = true
      return Promise.all([
        listPortalCourseMaterials(this.courseId, { pageNum: 1, pageSize: 50 }),
        listPortalCourseHomeworks(this.courseId, { pageNum: 1, pageSize: 50 }),
        listPortalCourseExams(this.courseId, { pageNum: 1, pageSize: 50 })
      ]).then(([materialRes, homeworkRes, examRes]) => {
        this.materials = materialRes.rows || []
        this.homeworks = homeworkRes.rows || []
        this.exams = examRes.rows || []
        this.resourceLoading = false
      }).catch(() => {
        this.resourceLoading = false
      })
    },
    clearTeachingResources() {
      this.materials = []
      this.homeworks = []
      this.exams = []
    },
    downloadMaterial(material) {
      downloadPortalCourseMaterial(this.courseId, material.materialId).then(response => {
        const data = response.data || {}
        if (data.fileUrl) {
          window.open(data.fileUrl, '_blank')
        } else {
          this.$modal.msgWarning('资料暂未配置地址')
        }
        this.loadTeachingResources()
      })
    },
    openHomeworkSubmit(homework) {
      this.selectedHomework = homework
      this.homeworkDialog = true
    },
    submitHomework(payload) {
      if (!this.selectedHomework) {
        return
      }
      this.homeworkSubmitting = true
      submitPortalHomework(this.courseId, this.selectedHomework.homeworkId, payload).then(() => {
        this.$modal.msgSuccess('作业已提交')
        this.homeworkDialog = false
        return this.loadTeachingResources()
      }).finally(() => {
        this.homeworkSubmitting = false
      })
    },
    openExam(exam) {
      this.selectedExam = exam
      getPortalCourseExam(this.courseId, exam.examId).then(response => {
        this.examDetail = response.data || { exam: exam, questions: [], submit: null }
        this.examDialog = true
      })
    },
    submitExam(payload) {
      if (!this.selectedExam) {
        return
      }
      this.examSubmitting = true
      submitPortalExam(this.courseId, this.selectedExam.examId, payload).then(() => {
        this.$modal.msgSuccess('考试已提交')
        this.examDialog = false
        return this.loadTeachingResources()
      }).finally(() => {
        this.examSubmitting = false
      })
    }
  }
}
</script>

<style scoped>
.portal-page {
  background: #f6f8fb;
  min-height: calc(100vh - 84px);
}
</style>
