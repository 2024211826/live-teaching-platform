<template>
  <el-card class="detail-card" shadow="never">
    <div slot="header" class="resource-header">
      <span>教学资源</span>
      <el-button size="mini" type="text" icon="el-icon-refresh" :disabled="!hasAccess" @click="$emit('refresh')">刷新</el-button>
    </div>
    <el-alert v-if="!hasAccess" title="报名或授权后可查看课程资料、作业和考试" type="info" show-icon :closable="false" />
    <el-tabs v-else v-model="currentResourceTab" v-loading="loading">
      <el-tab-pane label="课程资料" name="materials">
        <el-table :data="materials" size="small" border>
          <el-table-column label="资料名称" prop="materialName" min-width="180" show-overflow-tooltip />
          <el-table-column label="类型" prop="materialType" width="90">
            <template slot-scope="scope">{{ materialTypeText(scope.row.materialType) }}</template>
          </el-table-column>
          <el-table-column label="课时" prop="lessonName" min-width="120" show-overflow-tooltip />
          <el-table-column label="下载" prop="downloadCount" width="80" />
          <el-table-column label="操作" width="90" align="center">
            <template slot-scope="scope">
              <el-button size="mini" type="text" icon="el-icon-download" @click="$emit('download-material', scope.row)">打开</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-empty v-if="!loading && materials.length === 0" description="暂无资料" />
      </el-tab-pane>
      <el-tab-pane label="作业" name="homeworks">
        <el-table :data="homeworks" size="small" border>
          <el-table-column label="作业标题" prop="title" min-width="180" show-overflow-tooltip />
          <el-table-column label="截止时间" prop="deadline" width="160" />
          <el-table-column label="总分" prop="totalScore" width="80" />
          <el-table-column label="提交数" prop="submitCount" width="80" />
          <el-table-column label="操作" width="100" align="center">
            <template slot-scope="scope">
              <el-button size="mini" type="text" icon="el-icon-edit-outline" @click="$emit('open-homework', scope.row)">提交</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-empty v-if="!loading && homeworks.length === 0" description="暂无作业" />
      </el-tab-pane>
      <el-tab-pane label="考试" name="exams">
        <el-table :data="exams" size="small" border>
          <el-table-column label="考试名称" prop="examName" min-width="180" show-overflow-tooltip />
          <el-table-column label="类型" prop="examType" width="90">
            <template slot-scope="scope">{{ examTypeText(scope.row.examType) }}</template>
          </el-table-column>
          <el-table-column label="开始时间" prop="startTime" width="160" />
          <el-table-column label="结束时间" prop="endTime" width="160" />
          <el-table-column label="时长" prop="duration" width="80" />
          <el-table-column label="操作" width="100" align="center">
            <template slot-scope="scope">
              <el-button size="mini" type="text" icon="el-icon-document" @click="$emit('open-exam', scope.row)">答题</el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-empty v-if="!loading && exams.length === 0" description="暂无考试" />
      </el-tab-pane>
    </el-tabs>
  </el-card>
</template>

<script>
import { educationText } from '@/utils/educationDict'

export default {
  name: 'ResourceTabs',
  props: {
    hasAccess: {
      type: Boolean,
      default: false
    },
    resourceTab: {
      type: String,
      default: 'materials'
    },
    loading: {
      type: Boolean,
      default: false
    },
    materials: {
      type: Array,
      default: () => []
    },
    homeworks: {
      type: Array,
      default: () => []
    },
    exams: {
      type: Array,
      default: () => []
    }
  },
  computed: {
    currentResourceTab: {
      get() {
        return this.resourceTab
      },
      set(value) {
        this.$emit('update:resourceTab', value)
      }
    }
  },
  methods: {
    materialTypeText(value) {
      return educationText('materialType', value)
    },
    examTypeText(value) {
      return educationText('examType', value)
    }
  }
}
</script>

<style scoped>
.detail-card {
  margin-top: 16px;
}
.resource-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}
</style>
