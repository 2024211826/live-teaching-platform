<template>
  <el-card shadow="never" class="chat-card">
    <div slot="header" class="chat-header">
      <span>互动聊天</span>
      <span class="chat-status">
        <el-tag size="mini" type="success">{{ onlineCount }} 在线</el-tag>
        <el-tag size="mini" :type="connected ? 'success' : 'info'">{{ connected ? '已连接' : '未连接' }}</el-tag>
      </span>
    </div>
    <div ref="chatList" class="chat-list">
      <div v-for="item in messages" :key="item.messageId || item.localId" class="chat-item">
        <div class="chat-meta">
          <span>{{ item.senderName || item.studentName || senderTypeText(item.senderType) }}</span>
          <span>{{ parseTime(item.createTime) }}</span>
        </div>
        <div class="chat-content">{{ item.content }}</div>
      </div>
      <el-empty v-if="messages.length === 0" description="暂无聊天消息" :image-size="80" />
    </div>
    <div class="chat-input">
      <el-input v-model="innerChatText" type="textarea" :rows="3" maxlength="500" show-word-limit :disabled="!canChat" placeholder="进入直播后可以发送消息" />
      <el-button type="primary" icon="el-icon-position" :disabled="!canChat || !innerChatText.trim()" @click="$emit('send')">发送</el-button>
    </div>
  </el-card>
</template>

<script>
import { educationText } from '@/utils/educationDict'

export default {
  name: 'LiveChatCard',
  props: {
    messages: {
      type: Array,
      default: () => []
    },
    onlineCount: {
      type: Number,
      default: 0
    },
    connected: {
      type: Boolean,
      default: false
    },
    canChat: {
      type: Boolean,
      default: false
    },
    chatText: {
      type: String,
      default: ''
    }
  },
  computed: {
    innerChatText: {
      get() {
        return this.chatText
      },
      set(value) {
        this.$emit('update:chatText', value)
      }
    }
  },
  methods: {
    scrollBottom() {
      this.$nextTick(() => {
        const el = this.$refs.chatList
        if (el) {
          el.scrollTop = el.scrollHeight
        }
      })
    },
    senderTypeText(value) {
      return educationText('senderType', value, '用户')
    }
  }
}
</script>

<style scoped>
.chat-card {
  margin-top: 16px;
}
.chat-header,
.chat-status {
  display: flex;
  align-items: center;
}
.chat-header {
  justify-content: space-between;
}
.chat-status {
  gap: 6px;
}
.chat-list {
  height: 320px;
  overflow-y: auto;
  padding-right: 4px;
}
.chat-item {
  margin-bottom: 12px;
}
.chat-meta {
  display: flex;
  justify-content: space-between;
  gap: 10px;
  color: #909399;
  font-size: 12px;
  line-height: 20px;
}
.chat-content {
  display: inline-block;
  max-width: 100%;
  margin-top: 3px;
  padding: 8px 10px;
  border-radius: 4px;
  background: #f3f6fa;
  color: #303133;
  line-height: 20px;
  word-break: break-word;
}
.chat-input {
  display: grid;
  gap: 10px;
  margin-top: 12px;
}
</style>
