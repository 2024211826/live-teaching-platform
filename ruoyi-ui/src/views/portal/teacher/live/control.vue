<template>
  <div class="app-container portal-page">
    <el-page-header content="直播控制台" @back="$router.back()" />

    <el-row :gutter="16" class="mt16">
      <el-col :xs="24" :lg="16">
        <el-card shadow="never" v-loading="loading">
          <div slot="header">
            <span>{{ room.roomName || '直播间' }}</span>
            <el-tag class="ml8" size="mini" :type="statusTag(room.status)">{{ statusText(room.status) }}</el-tag>
          </div>
          <el-descriptions :column="2" border>
            <el-descriptions-item label="直播编码">{{ room.roomCode }}</el-descriptions-item>
            <el-descriptions-item label="关联课程">{{ room.courseName || '-' }}</el-descriptions-item>
            <el-descriptions-item label="开播时间">{{ parseTime(room.startTime) }}</el-descriptions-item>
            <el-descriptions-item label="当前观看">{{ room.currentViewers || 0 }}</el-descriptions-item>
            <el-descriptions-item label="最高观看">{{ room.maxViewers || 0 }}</el-descriptions-item>
            <el-descriptions-item label="总观看">{{ room.totalViewers || 0 }}</el-descriptions-item>
          </el-descriptions>
          <el-divider />
          <el-form label-width="86px" size="small">
            <el-form-item label="推流地址">
              <el-input v-model="room.pushUrl" readonly>
                <el-button slot="append" icon="el-icon-document-copy" @click="copyText(room.pushUrl)" />
              </el-input>
            </el-form-item>
            <el-form-item label="播放地址">
              <el-input v-model="room.playUrl" readonly>
                <el-button slot="append" icon="el-icon-document-copy" @click="copyText(room.playUrl)" />
              </el-input>
            </el-form-item>
            <el-form-item label="录制地址">
              <el-input v-model="room.recordUrl" readonly />
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
      <el-col :xs="24" :lg="8">
        <el-card shadow="never">
          <div slot="header">状态控制</div>
          <div class="srs-status-box">
            <div class="srs-status-header">
              <span class="srs-status-label">SRS 服务</span>
              <el-tag v-if="srsChecking" type="info" size="mini">
                <i class="el-icon-loading"></i> 检查中
              </el-tag>
              <el-tag v-else :type="srsConnected ? 'success' : 'danger'" size="mini">
                {{ srsConnected ? '已连接' : '未连接' }}
              </el-tag>
            </div>
            <div class="srs-status-info">{{ srsConfig.host }}:{{ srsConfig.apiPort }}</div>
            <el-button
              v-if="!srsConnected"
              size="mini"
              type="primary"
              plain
              icon="el-icon-refresh"
              :loading="srsChecking"
              @click="checkSRSConnection"
            >重新检查</el-button>
          </div>
          <el-divider />
          <div class="control-actions">
            <el-button type="info" icon="el-icon-link" @click="handleGenerateStream">生成签名地址</el-button>
            <el-button type="success" icon="el-icon-video-play" :disabled="room.status !== 'pending'" @click="handleStart">开始直播</el-button>
            <el-button type="warning" icon="el-icon-video-pause" :disabled="room.status !== 'living'" @click="handlePause">暂停直播</el-button>
            <el-button type="primary" icon="el-icon-refresh-right" :disabled="room.status !== 'paused'" @click="handleResume">恢复直播</el-button>
            <el-button type="danger" icon="el-icon-switch-button" :disabled="!canEnd(room.status)" @click="handleEnd">结束直播</el-button>
          </div>
          <el-divider />
          <div v-if="room.status === 'living'" class="push-status-box">
            <div class="push-status-header">
              <span class="push-status-label">屏幕推流</span>
              <el-tag :type="isPushing ? 'success' : 'info'" size="mini">
                {{ isPushing ? '推流中' : '未推流' }}
              </el-tag>
            </div>
            <div class="push-actions">
              <el-switch
                v-model="microphoneEnabled"
                class="microphone-switch"
                active-text="开启麦克风"
                inactive-text="关闭麦克风"
                :disabled="isPushing"
              />
              <el-button
                v-if="!isPushing"
                type="success"
                size="small"
                icon="el-icon-monitor"
                :disabled="!canStartPush"
                @click="startScreenPush"
              >开始屏幕推流</el-button>
              <el-button
                v-else
                type="danger"
                size="small"
                icon="el-icon-turn-off"
                @click="stopScreenPush"
              >停止推流</el-button>
            </div>
            <el-alert
              v-if="microphoneEnabled && !isPushing"
              class="mt8"
              title="开始推流时浏览器会请求麦克风权限，请选择允许。"
              type="info"
              show-icon
              :closable="false"
            />
            <el-alert
              v-if="pushError"
              class="mt8"
              :title="pushError"
              type="error"
              show-icon
              :closable="true"
            />
          </div>
          <el-alert title="直播平台回调可自动更新直播状态，SRS 推流后学生端可通过播放地址观看。" type="info" :closable="false" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import {
  getTeacherPortalLive,
  startTeacherPortalLive,
  pauseTeacherPortalLive,
  resumeTeacherPortalLive,
  endTeacherPortalLive,
  generateTeacherPortalLiveStream
} from '@/api/portal/teacher'
import { educationText, educationTag } from '@/utils/educationDict'
import { ScreenPusher, checkScreenShareSupport, testSRSConnection } from '@/utils/screenPusher'

export default {
  name: 'PortalTeacherLiveControl',
  data() {
    return {
      loading: true,
      roomId: undefined,
      room: {},
      pusher: null,
      pushState: 'idle',
      pushError: null,
      microphoneEnabled: false,
      srsConfig: {
        host: process.env.VUE_APP_SRS_HOST || window.location.hostname,
        apiPort: process.env.VUE_APP_SRS_API_PORT || process.env.VUE_APP_SRS_WEBRTC_PORT || 1985
      },
      srsConnected: false,
      srsChecking: false
    }
  },
  computed: {
    isPushing() {
      return this.pushState === 'pushing'
    },
    canStartPush() {
      return this.room.status === 'living' && this.srsConnected && !this.isPushing
    }
  },
  created() {
    this.roomId = this.$route.query.roomId
    this.loadRoom()
    this.checkBrowserSupport()
    this.checkSRSConnection()
  },
  beforeDestroy() {
    if (this.pusher) {
      this.pusher.stop()
    }
  },
  methods: {
    loadRoom() {
      this.loading = true
      return getTeacherPortalLive(this.roomId).then(response => {
        this.room = response.data || {}
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    checkBrowserSupport() {
      const result = checkScreenShareSupport()
      if (!result.supported) {
        this.$modal.msgWarning(result.message)
      }
    },
    async checkSRSConnection() {
      this.srsChecking = true
      const result = await testSRSConnection(this.srsConfig.host, this.srsConfig.apiPort)
      this.srsChecking = false
      this.srsConnected = result.success
      if (!result.success) {
        this.$message.warning(result.message)
      }
    },
    async handleStart() {
      try {
        await this.$modal.confirm('确认开始直播吗？')
        await startTeacherPortalLive(this.roomId)
        this.$modal.msgSuccess('直播已开始')
        await this.loadRoom()
        if (this.srsConnected) {
          await this.startScreenPush()
        }
      } catch (error) {
        if (error !== 'cancel') {
          this.$modal.msgError(error.message || '开始直播失败')
        }
      }
    },
    async handlePause() {
      try {
        await this.$modal.confirm('确认暂停直播吗？')
        await pauseTeacherPortalLive(this.roomId)
        await this.stopScreenPush(false)
        this.$modal.msgSuccess('直播已暂停')
        this.loadRoom()
      } catch (error) {
        if (error !== 'cancel') {
          this.$modal.msgError(error.message || '暂停直播失败')
        }
      }
    },
    async handleResume() {
      try {
        await this.$modal.confirm('确认恢复直播吗？')
        await resumeTeacherPortalLive(this.roomId)
        this.$modal.msgSuccess('直播已恢复')
        await this.loadRoom()
        if (this.srsConnected) {
          await this.$modal.confirm('是否重新开始屏幕推流？')
          await this.startScreenPush()
        }
      } catch (error) {
        if (error !== 'cancel') {
          this.$modal.msgError(error.message || '恢复直播失败')
        }
      }
    },
    async handleEnd() {
      try {
        await this.$modal.confirm('确认结束直播吗？')
        await this.stopScreenPush(false)
        await endTeacherPortalLive(this.roomId)
        this.$modal.msgSuccess('直播已结束')
        this.loadRoom()
      } catch (error) {
        if (error !== 'cancel') {
          this.$modal.msgError(error.message || '结束直播失败')
        }
      }
    },
    async startScreenPush() {
      this.pushError = null
      if (this.pusher) {
        await this.stopScreenPush(false)
      }
      if (!this.srsConnected) {
        this.$modal.msgWarning('SRS 服务未连接，暂时不能推流')
        return
      }
      if (!this.room.roomCode) {
        this.$modal.msgError('直播间编码不存在，无法推流')
        return
      }
      this.pusher = new ScreenPusher({
        srsHost: this.srsConfig.host,
        srsApiPort: this.srsConfig.apiPort,
        roomCode: this.room.roomCode,
        microphoneEnabled: this.microphoneEnabled,
        onStateChange: newState => {
          this.pushState = newState
          if (newState === 'pushing') {
            this.$modal.msgSuccess(this.microphoneEnabled ? '屏幕和麦克风推流已开始' : '屏幕推流已开始')
          }
        },
        onError: message => {
          this.pushError = message
        }
      })
      const success = await this.pusher.start()
      if (!success) {
        this.pusher = null
      }
    },
    async stopScreenPush(showMessage = true) {
      if (!this.pusher) {
        this.pushState = 'idle'
        return
      }
      await this.pusher.stop()
      this.pusher = null
      this.pushState = 'idle'
      if (showMessage) {
        this.$message.success('已停止屏幕推流')
      }
    },
    handleGenerateStream() {
      generateTeacherPortalLiveStream(this.roomId, { expireMinutes: 120, persist: true }).then(response => {
        const data = response.data || {}
        this.$modal.msgSuccess('签名地址已生成，有效期' + data.expireMinutes + '分钟')
        this.loadRoom()
      })
    },
    changeStatus(message, action) {
      this.$modal.confirm(message).then(() => action(this.roomId)).then(() => {
        this.$modal.msgSuccess('操作成功')
        this.loadRoom()
      }).catch(() => {})
    },
    canEnd(status) {
      return ['living', 'paused'].includes(status)
    },
    copyText(text) {
      if (!text) {
        return
      }
      navigator.clipboard.writeText(text).then(() => {
        this.$modal.msgSuccess('已复制')
      }).catch(() => {
        this.$modal.msgWarning('浏览器不支持自动复制')
      })
    },
    statusText(value) {
      return educationText('liveStatus', value)
    },
    statusTag(value) {
      return educationTag('liveStatusTag', value, 'info')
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
.mt8 {
  margin-top: 8px;
}
.ml8 {
  margin-left: 8px;
}
.control-actions {
  display: grid;
  gap: 10px;
}
.srs-status-box,
.push-status-box {
  padding: 12px;
  background: #f5f7fa;
  border-radius: 4px;
}
.srs-status-header,
.push-status-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}
.srs-status-label,
.push-status-label {
  font-weight: 500;
  color: #303133;
}
.srs-status-info {
  margin-bottom: 8px;
  color: #909399;
  font-size: 12px;
}
.push-actions {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  align-items: center;
}
.microphone-switch {
  margin-right: 4px;
}
</style>
