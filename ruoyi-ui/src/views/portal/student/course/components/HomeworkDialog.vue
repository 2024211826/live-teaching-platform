<template>
  <el-dialog :title="homework ? homework.title : '提交作业'" :visible.sync="dialogVisible" width="640px" append-to-body>
    <div v-if="homework" class="resource-desc">{{ homework.content || '暂无作业说明' }}</div>
    <el-form :model="homeworkForm" label-width="80px">
      <el-form-item label="提交内容">
        <el-input v-model="homeworkForm.answerContent" type="textarea" :rows="5" maxlength="2000" show-word-limit />
      </el-form-item>
      <el-form-item label="附件地址">
        <el-input v-model="homeworkForm.attachmentUrl" placeholder="可填写附件URL或资源路径" />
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
  name: 'HomeworkDialog',
  props: {
    visible: {
      type: Boolean,
      default: false
    },
    homework: {
      type: Object,
      default: null
    },
    submitting: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      homeworkForm: {
        answerContent: '',
        attachmentUrl: ''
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
        this.resetForm()
      }
    }
  },
  methods: {
    resetForm() {
      this.homeworkForm = {
        answerContent: '',
        attachmentUrl: ''
      }
    },
    handleSubmit() {
      if (!this.homeworkForm.answerContent || !this.homeworkForm.answerContent.trim()) {
        this.$modal.msgWarning('请输入作业提交内容')
        return
      }
      this.$emit('submit', {
        answerContent: this.homeworkForm.answerContent.trim(),
        attachmentUrl: this.homeworkForm.attachmentUrl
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
</style>
