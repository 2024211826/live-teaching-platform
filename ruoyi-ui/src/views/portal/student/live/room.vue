<template>
  <div class="app-container portal-page">
    <el-page-header content="直播观看" @back="$router.back()" />

    <el-row :gutter="16" class="mt16">
      <el-col :xs="24" :lg="16">
        <LivePlayerCard :loading="loading" :room="room" :play-info="playInfo" />
      </el-col>
      <el-col :xs="24" :lg="8">
        <LiveControlCard
          :room="room"
          :play-info="playInfo"
          :record="record"
          :password="password"
          @update:password="password = $event"
          @enter="handleEnter"
          @leave="handleLeave"
          @refresh="loadRoom"
        />

        <LiveChatCard
          ref="chatCard"
          :messages="messages"
          :online-count="onlineCount"
          :connected="wsConnected"
          :can-chat="!!record.recordId"
          :chat-text="chatText"
          @update:chatText="chatText = $event"
          @send="sendChat"
        />
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getPortalLive, getPortalLivePlay, listPortalLiveMessages, getPortalLiveOnline, enterPortalLive, leavePortalLive } from '@/api/portal/live'
import LivePlayerCard from './components/LivePlayerCard'
import LiveControlCard from './components/LiveControlCard'
import LiveChatCard from './components/LiveChatCard'
import { createLiveRoomSocket } from './utils/liveSocket'

export default {
  name: 'PortalStudentLiveRoom',
  components: {
    LivePlayerCard,
    LiveControlCard,
    LiveChatCard
  },
  data() {
    return {
      loading: true,
      roomId: undefined,
      password: undefined,
      room: {},
      playInfo: {},
      record: {},
      messages: [],
      chatText: '',
      onlineCount: 0,
      liveSocket: null,
      wsConnected: false
    }
  },
  created() {
    this.roomId = this.$route.query.roomId
    this.loadRoom()
    this.loadMessages()
    this.loadOnline()
  },
  beforeDestroy() {
    this.closeWebSocket()
    if (this.record.recordId) {
      leavePortalLive(this.roomId, { recordId: this.record.recordId, auto: true })
    }
  },
  methods: {
    loadRoom() {
      this.loading = true
      getPortalLive(this.roomId).then(response => {
        this.room = response.data || {}
        this.onlineCount = this.onlineCount || this.room.currentViewers || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    loadMessages() {
      return listPortalLiveMessages(this.roomId, { limit: 80 }).then(response => {
        this.messages = response.data || []
        this.scrollChatBottom()
      })
    },
    loadOnline() {
      return getPortalLiveOnline(this.roomId).then(response => {
        const data = response.data || {}
        this.onlineCount = data.onlineCount || 0
      })
    },
    handleEnter() {
      const params = { password: this.password, deviceType: 'pc' }
      enterPortalLive(this.roomId, params).then(response => {
        this.record = response.data || {}
        return getPortalLivePlay(this.roomId, { password: this.password })
      }).then(response => {
        this.playInfo = response.data || {}
        this.$modal.msgSuccess('已进入直播')
        this.loadMessages()
        this.loadOnline()
        this.connectWebSocket()
        this.loadRoom()
      })
    },
    handleLeave() {
      leavePortalLive(this.roomId, { recordId: this.record.recordId }).then(() => {
        this.record = {}
        this.playInfo = {}
        this.closeWebSocket()
        this.$modal.msgSuccess('已离开直播')
        this.loadOnline()
        this.loadRoom()
      })
    },
    connectWebSocket() {
      this.closeWebSocket()
      this.liveSocket = createLiveRoomSocket({
        roomId: this.roomId,
        onUnsupported: () => this.$modal.msgWarning('当前浏览器不支持WebSocket'),
        onOpen: () => {
          this.wsConnected = true
        },
        onClose: () => {
          this.wsConnected = false
          this.liveSocket = null
        },
        onError: () => {
          this.wsConnected = false
        },
        onMessage: event => this.handleSocketMessage(event)
      })
      this.liveSocket.connect()
    },
    closeWebSocket() {
      if (this.liveSocket) {
        const socket = this.liveSocket
        this.liveSocket = null
        socket.close()
      }
      this.wsConnected = false
    },
    handleSocketMessage(event) {
      let payload = {}
      try {
        payload = JSON.parse(event.data)
      } catch (e) {
        return
      }
      if (payload.onlineCount !== undefined) {
        this.onlineCount = payload.onlineCount || 0
      }
      if (payload.type === 'message' && payload.message) {
        const exists = payload.message.messageId && this.messages.some(item => item.messageId === payload.message.messageId)
        if (!exists && payload.message.status !== '1') {
          this.messages.push(payload.message)
          this.scrollChatBottom()
        }
      } else if (payload.type === 'error') {
        this.$modal.msgWarning(payload.message || '消息发送失败')
      }
    },
    sendChat() {
      const content = this.chatText.trim()
      if (!content) {
        return
      }
      if (!this.record.recordId) {
        this.$modal.msgWarning('请先进入直播')
        return
      }
      if (!this.liveSocket || !this.liveSocket.isOpen()) {
        this.connectWebSocket()
        this.$modal.msgWarning('聊天连接未就绪，请稍后再发送')
        return
      }
      const sent = this.liveSocket.send({
        content
      })
      if (sent) {
        this.chatText = ''
      }
    },
    scrollChatBottom() {
      this.$nextTick(() => {
        if (this.$refs.chatCard) {
          this.$refs.chatCard.scrollBottom()
        }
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
.mt16 {
  margin-top: 16px;
}
</style>
