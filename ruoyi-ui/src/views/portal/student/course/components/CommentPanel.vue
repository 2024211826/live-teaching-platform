<template>
  <el-card class="detail-card" shadow="never">
    <div slot="header" class="comment-header">
      <span>课程评论</span>
      <el-button size="mini" type="text" icon="el-icon-refresh" @click="$emit('refresh')">刷新</el-button>
    </div>
    <el-form :model="commentForm" size="small" class="comment-form">
      <el-form-item label="评分">
        <el-rate v-model="commentForm.rating" />
      </el-form-item>
      <el-form-item label="评论">
        <el-input v-model="commentForm.content" type="textarea" :rows="3" maxlength="1000" show-word-limit placeholder="写下你的学习感受" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-chat-dot-square" :loading="submitting" @click="handleSubmit">发表评论</el-button>
      </el-form-item>
    </el-form>
    <div v-loading="loading" class="comment-list">
      <div v-for="item in comments" :key="item.commentId" class="comment-item">
        <div class="comment-main">
          <strong>{{ item.studentName || '学生' }}</strong>
          <el-rate :value="item.rating || 0" disabled show-score text-color="#ff9900" score-template="{value}" />
        </div>
        <p>{{ item.content }}</p>
        <div class="comment-time">{{ item.createTime || '-' }}</div>
        <div v-for="child in item.children || []" :key="child.commentId" class="comment-child">
          <strong>{{ child.studentName || '学生' }}</strong>
          <span>{{ child.content }}</span>
        </div>
      </div>
      <el-empty v-if="!loading && comments.length === 0" description="暂无评论" />
    </div>
  </el-card>
</template>

<script>
export default {
  name: 'CommentPanel',
  props: {
    comments: {
      type: Array,
      default: () => []
    },
    loading: {
      type: Boolean,
      default: false
    },
    submitting: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      commentForm: {
        content: '',
        rating: 5
      }
    }
  },
  methods: {
    handleSubmit() {
      if (!this.commentForm.content || !this.commentForm.content.trim()) {
        this.$modal.msgWarning('请输入评论内容')
        return
      }
      this.$emit('submit', {
        content: this.commentForm.content.trim(),
        rating: this.commentForm.rating || 5
      })
    },
    resetForm() {
      this.commentForm.content = ''
      this.commentForm.rating = 5
    }
  }
}
</script>

<style scoped>
.detail-card {
  margin-top: 16px;
}
.comment-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.comment-form {
  border-bottom: 1px solid #edf0f5;
  margin-bottom: 16px;
  padding-bottom: 12px;
}
.comment-item {
  padding: 14px 0;
  border-bottom: 1px solid #edf0f5;
}
.comment-main {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
}
.comment-item p {
  color: #303133;
  line-height: 22px;
  margin: 8px 0;
}
.comment-time {
  color: #909399;
  font-size: 12px;
}
.comment-child {
  background: #f6f8fb;
  border-radius: 4px;
  color: #4b5563;
  margin-top: 8px;
  padding: 8px 10px;
}
.comment-child strong {
  margin-right: 8px;
}
</style>
