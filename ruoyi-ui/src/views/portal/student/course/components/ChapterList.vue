<template>
  <el-card class="detail-card" shadow="never">
    <div slot="header">
      <span>课程目录</span>
      <el-tag class="ml8" size="mini" :type="hasAccess ? 'success' : 'info'">{{ hasAccess ? '已授权' : '试看目录' }}</el-tag>
    </div>
    <el-collapse v-model="currentActiveChapters">
      <el-collapse-item v-for="item in content" :key="item.chapter.chapterId" :name="item.chapter.chapterId">
        <template slot="title">
          <span class="chapter-title">{{ item.chapter.chapterName }}</span>
          <span class="chapter-duration">{{ item.chapter.duration || 0 }} 分钟</span>
        </template>
        <el-table :data="item.lessons || []" size="small" border>
          <el-table-column label="课时" prop="lessonName" min-width="180" show-overflow-tooltip />
          <el-table-column label="类型" prop="lessonType" width="90">
            <template slot-scope="scope">{{ lessonTypeText(scope.row.lessonType) }}</template>
          </el-table-column>
          <el-table-column label="试看" prop="isFree" width="80">
            <template slot-scope="scope">
              <el-tag size="mini" :type="scope.row.isFree === '1' ? 'success' : 'info'">{{ scope.row.isFree === '1' ? '是' : '否' }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="进度" width="180">
            <template slot-scope="scope">
              <el-progress :percentage="lessonProgress(scope.row.lessonId)" :stroke-width="8" />
            </template>
          </el-table-column>
          <el-table-column label="操作" width="170">
            <template slot-scope="scope">
              <el-button size="mini" type="text" icon="el-icon-video-play" :disabled="!scope.row.videoUrl" @click="$emit('mark-progress', scope.row, 30)">学习30分钟</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-collapse-item>
    </el-collapse>
  </el-card>
</template>

<script>
import { educationText } from '@/utils/educationDict'

export default {
  name: 'ChapterList',
  props: {
    content: {
      type: Array,
      default: () => []
    },
    records: {
      type: Array,
      default: () => []
    },
    hasAccess: {
      type: Boolean,
      default: false
    },
    activeChapters: {
      type: Array,
      default: () => []
    }
  },
  computed: {
    currentActiveChapters: {
      get() {
        return this.activeChapters
      },
      set(value) {
        this.$emit('update:activeChapters', value)
      }
    }
  },
  methods: {
    lessonProgress(lessonId) {
      const record = this.records.find(item => item.lessonId === lessonId)
      return record ? Number(record.progress || 0) : 0
    },
    lessonTypeText(value) {
      return educationText('lessonType', value)
    }
  }
}
</script>

<style scoped>
.detail-card {
  margin-top: 16px;
}
.ml8 {
  margin-left: 8px;
}
.chapter-title {
  font-weight: 600;
}
.chapter-duration {
  margin-left: 12px;
  color: #909399;
  font-size: 12px;
}
</style>
