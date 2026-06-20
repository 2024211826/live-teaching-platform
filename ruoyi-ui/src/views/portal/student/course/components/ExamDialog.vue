<template>
  <el-dialog :title="examDetail.exam ? examDetail.exam.examName : '考试答题'" :visible.sync="dialogVisible" width="760px" append-to-body>
    <div v-if="examDetail.exam" class="resource-desc">
      <span>总分 {{ examDetail.exam.totalScore || 0 }}</span>
      <span>及格 {{ examDetail.exam.passScore || 0 }}</span>
      <span>时长 {{ examDetail.exam.duration || 0 }} 分钟</span>
      <span v-if="examDetail.submit">已提交：{{ examDetail.submit.submitTime || '-' }}</span>
    </div>
    <div class="question-list">
      <div v-for="(question, index) in examDetail.questions || []" :key="question.questionId" class="question-item">
        <div class="question-title">{{ index + 1 }}. {{ question.questionTitle }}</div>
        <pre v-if="question.options" class="question-options">{{ question.options }}</pre>
      </div>
    </div>
    <el-form :model="examForm" label-width="80px">
      <el-form-item label="答题内容">
        <el-input v-model="examForm.answerContent" type="textarea" :rows="6" maxlength="5000" show-word-limit />
      </el-form-item>
      <el-form-item label="用时">
        <el-input-number v-model="examForm.duration" :min="0" :step="5" />
        <span class="unit-text">分钟</span>
      </el-form-item>
    </el-form>
    <div slot="footer">
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="submitting" @click="handleSubmit">提交</el-button>
    </div>
  </el-dialog>
</template>

<script>
export default {
  name: 'ExamDialog',
  props: {
    visible: {
      type: Boolean,
      default: false
    },
    examDetail: {
      type: Object,
      default: () => ({
        exam: null,
        questions: [],
        submit: null
      })
    },
    submitting: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      examForm: {
        answerContent: '',
        duration: 0
      }
    }
  },
  computed: {
    dialogVisible: {
      get() {
        return this.visible
      },
      set(value) {
        this.$emit('update:visible', value)
      }
    }
  },
  watch: {
    visible(value) {
      if (value) {
        this.fillForm()
      }
    },
    examDetail() {
      if (this.visible) {
        this.fillForm()
      }
    }
  },
  methods: {
    fillForm() {
      const submit = this.examDetail.submit
      this.examForm = {
        answerContent: submit ? submit.answerContent || '' : '',
        duration: submit ? submit.duration || 0 : 0
      }
    },
    handleSubmit() {
      if (!this.examForm.answerContent || !this.examForm.answerContent.trim()) {
        this.$modal.msgWarning('请输入考试答题内容')
        return
      }
      this.$emit('submit', {
        answerContent: this.examForm.answerContent.trim(),
        duration: this.examForm.duration
      })
    }
  }
}
</script>

<style scoped>
.resource-desc {
  color: #606266;
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  line-height: 22px;
  margin-bottom: 14px;
}
.question-list {
  border: 1px solid #edf0f5;
  border-radius: 4px;
  margin-bottom: 16px;
  max-height: 260px;
  overflow-y: auto;
}
.question-item {
  border-bottom: 1px solid #edf0f5;
  padding: 12px;
}
.question-item:last-child {
  border-bottom: 0;
}
.question-title {
  color: #303133;
  font-weight: 600;
  line-height: 22px;
}
.question-options {
  background: #f6f8fb;
  border-radius: 4px;
  color: #4b5563;
  line-height: 20px;
  margin: 8px 0 0;
  padding: 8px;
  white-space: pre-wrap;
}
.unit-text {
  color: #606266;
  margin-left: 8px;
}
</style>
