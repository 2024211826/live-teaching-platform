<template>
  <el-card shadow="never" v-loading="loading">
    <div class="player-box">
      <video
        v-if="playInfo.playUrl"
        ref="videoPlayer"
        class="player"
        controls
        autoplay
        muted
      />
      <div v-else class="player-empty">
        <i class="el-icon-video-camera" />
        <span>{{ room.status === 'living' ? '进入直播后显示播放地址' : '直播未开始或不可观看' }}</span>
      </div>
    </div>
    <div v-if="playerError" class="player-error">
      <el-alert :title="playerError" type="error" :closable="false" />
    </div>
    <h2>{{ room.roomName }}</h2>
    <p class="summary">{{ room.description || '暂无直播简介' }}</p>
    <div class="meta-line">
      <el-tag size="mini" :type="statusTag(room.status)">{{ statusText(room.status) }}</el-tag>
      <span>课程：{{ room.courseName || '-' }}</span>
      <span>教师：{{ room.teacherName || '-' }}</span>
      <span>当前观看：{{ playInfo.currentViewers || room.currentViewers || 0 }}</span>
    </div>
  </el-card>
</template>

<script>
import { educationText, educationTag } from '@/utils/educationDict'
import Hls from 'hls.js'

export default {
  name: 'LivePlayerCard',
  props: {
    loading: {
      type: Boolean,
      default: false
    },
    room: {
      type: Object,
      default: () => ({})
    },
    playInfo: {
      type: Object,
      default: () => ({})
    }
  },
  data() {
    return {
      hls: null,
      playerError: null,
      mediaRecoverCount: 0
    }
  },
  watch: {
    'playInfo.playUrl': {
      handler(newUrl, oldUrl) {
        if (newUrl && newUrl !== oldUrl) {
          this.$nextTick(() => {
            this.initPlayer(newUrl)
          })
        }
      },
      immediate: true
    }
  },
  beforeDestroy() {
    this.destroyPlayer()
  },
  methods: {
    statusText(value) {
      return educationText('liveStatus', value)
    },
    statusTag(value) {
      return educationTag('liveStatusTag', value, 'info')
    },
    initPlayer(url) {
      this.destroyPlayer()
      this.playerError = null
      this.mediaRecoverCount = 0

      const video = this.$refs.videoPlayer
      if (!video || !url) {
        return
      }
      video.addEventListener('playing', () => {
        this.playerError = null
      }, { once: true })

      if (this.isHlsUrl(url)) {
        if (video.canPlayType('application/vnd.apple.mpegurl')) {
          video.src = url
          video.addEventListener('loadedmetadata', () => {
            this.playerError = null
            video.play().catch(() => {})
          }, { once: true })
          video.addEventListener('error', () => {
            this.playerError = '视频加载失败，请检查直播推流和播放地址'
          }, { once: true })
        } else if (Hls.isSupported()) {
          this.hls = new Hls({
            debug: false,
            enableWorker: true,
            lowLatencyMode: false,
            liveSyncDurationCount: 3,
            backBufferLength: 30
          })
          this.hls.loadSource(url)
          this.hls.attachMedia(video)
          this.hls.on(Hls.Events.MANIFEST_PARSED, () => {
            this.playerError = null
            video.play().catch(() => {})
          })
          this.hls.on(Hls.Events.FRAG_LOADED, () => {
            this.playerError = null
            this.mediaRecoverCount = 0
          })
          this.hls.on(Hls.Events.ERROR, (event, data) => {
            if (!data.fatal) {
              return
            }
            if (data.type === Hls.ErrorTypes.NETWORK_ERROR) {
              this.playerError = '网络错误，正在尝试重连...'
              this.hls.startLoad()
            } else if (data.type === Hls.ErrorTypes.MEDIA_ERROR) {
              this.mediaRecoverCount += 1
              if (this.mediaRecoverCount > 3) {
                this.playerError = '媒体恢复失败，请刷新页面或重新进入直播'
                this.destroyPlayer()
                return
              }
              this.playerError = '媒体错误，正在尝试恢复...'
              this.hls.recoverMediaError()
            } else {
              this.playerError = '无法播放视频流，请刷新页面重试'
              this.destroyPlayer()
            }
          })
        } else {
          this.playerError = '当前浏览器不支持 HLS 播放，请使用 Chrome、Firefox 或 Safari'
        }
      } else {
        video.src = url
        video.play().catch(() => {})
      }
    },
    destroyPlayer() {
      if (this.hls) {
        this.hls.destroy()
        this.hls = null
      }
    },
    isHlsUrl(url) {
      return url.split('?')[0].split('#')[0].toLowerCase().endsWith('.m3u8')
    }
  }
}
</script>

<style scoped>
.player-box {
  background: #111827;
  border-radius: 4px;
  aspect-ratio: 16 / 9;
  overflow: hidden;
}
.player,
.player-empty {
  width: 100%;
  height: 100%;
}
.player {
  object-fit: contain;
  background: #000;
}
.player-empty {
  display: flex;
  flex-direction: column;
  gap: 10px;
  align-items: center;
  justify-content: center;
  color: #d1d5db;
  font-size: 15px;
}
.player-empty i {
  font-size: 44px;
}
.player-error {
  margin: 10px 0;
}
.summary {
  color: #4b5563;
  line-height: 24px;
}
.meta-line {
  display: flex;
  gap: 12px;
  flex-wrap: wrap;
  align-items: center;
  color: #606266;
}
</style>
