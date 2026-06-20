<template>
  <el-card shadow="never" class="control-card">
    <div slot="header">观看控制</div>
    <el-form label-width="76px" size="small">
      <el-form-item label="直播密码" v-if="room.liveType === 'password'">
        <el-input v-model="innerPassword" show-password placeholder="请输入直播密码" />
      </el-form-item>
      <el-form-item label="观看记录" v-if="record.recordId">
        <el-tag size="mini">#{{ record.recordId }}</el-tag>
      </el-form-item>
    </el-form>
    <div class="side-actions">
      <el-button type="primary" icon="el-icon-video-play" @click="$emit('enter')">进入直播</el-button>
      <el-button icon="el-icon-switch-button" :disabled="!record.recordId" @click="$emit('leave')">离开直播</el-button>
      <el-button plain icon="el-icon-refresh" @click="$emit('refresh')">刷新信息</el-button>
    </div>
    <el-divider />
    <el-descriptions :column="1" size="small" border>
      <el-descriptions-item label="开播时间">{{ parseTime(room.startTime) }}</el-descriptions-item>
      <el-descriptions-item label="直播类型">{{ liveTypeText(room.liveType) }}</el-descriptions-item>
      <el-descriptions-item label="播放地址">{{ playInfo.playUrl || '-' }}</el-descriptions-item>
      <el-descriptions-item label="回放地址">{{ playInfo.recordUrl || room.recordUrl || '-' }}</el-descriptions-item>
    </el-descriptions>
  </el-card>
</template>

<script>
import { educationText } from '@/utils/educationDict'

export default {
  name: 'LiveControlCard',
  props: {
    room: {
      type: Object,
      default: () => ({})
    },
    playInfo: {
      type: Object,
      default: () => ({})
    },
    record: {
      type: Object,
      default: () => ({})
    },
    password: {
      type: String,
      default: undefined
    }
  },
  computed: {
    innerPassword: {
      get() {
        return this.password
      },
      set(value) {
        this.$emit('update:password', value)
      }
    }
  },
  methods: {
    liveTypeText(value) {
      return educationText('liveType', value)
    }
  }
}
</script>

<style scoped>
.side-actions {
  display: grid;
  gap: 10px;
}
</style>
