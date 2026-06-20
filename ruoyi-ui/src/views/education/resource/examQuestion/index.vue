<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="考试" prop="examId">
        <el-select v-model="queryParams.examId" placeholder="请选择考试" clearable filterable>
          <el-option v-for="exam in examOptions" :key="exam.examId" :label="exam.examName" :value="exam.examId" />
        </el-select>
      </el-form-item>
      <el-form-item label="题型" prop="questionType">
        <el-select v-model="queryParams.questionType" placeholder="请选择题型" clearable>
          <el-option label="单选" value="single" />
          <el-option label="多选" value="multiple" />
          <el-option label="判断" value="judge" />
          <el-option label="简答" value="short" />
        </el-select>
      </el-form-item>
      <el-form-item label="题干" prop="questionTitle">
        <el-input v-model="queryParams.questionTitle" placeholder="请输入题干关键词" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable>
          <el-option label="正常" value="0" />
          <el-option label="停用" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['education:examQuestion:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['education:examQuestion:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['education:examQuestion:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['education:examQuestion:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="questionList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="考试" align="center" prop="examName" min-width="170" show-overflow-tooltip />
      <el-table-column label="题型" align="center" prop="questionType" width="90">
        <template slot-scope="scope">{{ questionTypeText(scope.row.questionType) }}</template>
      </el-table-column>
      <el-table-column label="题干" align="center" prop="questionTitle" min-width="260" show-overflow-tooltip />
      <el-table-column label="分值" align="center" prop="score" width="80" />
      <el-table-column label="排序" align="center" prop="sortOrder" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.status === '0' ? 'success' : 'info'">{{ scope.row.status === '0' ? '正常' : '停用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['education:examQuestion:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['education:examQuestion:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="820px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="考试" prop="examId">
              <el-select v-model="form.examId" placeholder="请选择考试" filterable style="width: 100%">
                <el-option v-for="exam in examOptions" :key="exam.examId" :label="exam.examName" :value="exam.examId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="题型" prop="questionType">
              <el-select v-model="form.questionType" placeholder="请选择题型" style="width: 100%">
                <el-option label="单选" value="single" />
                <el-option label="多选" value="multiple" />
                <el-option label="判断" value="judge" />
                <el-option label="简答" value="short" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="题干" prop="questionTitle">
              <el-input v-model="form.questionTitle" type="textarea" :rows="3" placeholder="请输入题干" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="选项" prop="options">
              <el-input v-model="form.options" type="textarea" :rows="4" placeholder="请输入选项内容，建议按 A/B/C/D 分行" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="答案" prop="answer">
              <el-input v-model="form.answer" type="textarea" :rows="2" placeholder="请输入标准答案" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="解析" prop="analysis">
              <el-input v-model="form.analysis" type="textarea" :rows="2" placeholder="请输入答案解析" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="分值" prop="score">
              <el-input-number v-model="form.score" :min="0" :precision="2" :step="1" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="排序" prop="sortOrder">
              <el-input-number v-model="form.sortOrder" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio label="0">正常</el-radio>
                <el-radio label="1">停用</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listExamQuestion, getExamQuestion, delExamQuestion, addExamQuestion, updateExamQuestion } from '@/api/education/resource/examQuestion'
import { optionExam } from '@/api/education/resource/exam'
import { educationText } from '@/utils/educationDict'

export default {
  name: 'EduExamQuestion',
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      questionList: [],
      examOptions: [],
      title: '',
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        examId: undefined,
        questionType: undefined,
        questionTitle: undefined,
        status: undefined
      },
      form: {},
      rules: {
        examId: [{ required: true, message: '考试不能为空', trigger: 'change' }],
        questionType: [{ required: true, message: '题型不能为空', trigger: 'change' }],
        questionTitle: [{ required: true, message: '题干不能为空', trigger: 'blur' }],
        score: [{ required: true, message: '分值不能为空', trigger: 'blur' }]
      }
    }
  },
  created() {
    this.getOptions()
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listExamQuestion(this.queryParams).then(response => {
        this.questionList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getOptions() {
      optionExam().then(response => { this.examOptions = response.data || [] })
    },
    questionTypeText(value) {
      return educationText('questionType', value)
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = { questionId: undefined, examId: undefined, questionType: 'single', questionTitle: undefined, options: undefined, answer: undefined, analysis: undefined, score: 5, sortOrder: 1, status: '0', remark: undefined }
      this.resetForm('form')
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm('queryForm')
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.questionId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = '添加试题'
    },
    handleUpdate(row) {
      this.reset()
      const questionId = row.questionId || this.ids
      getExamQuestion(questionId).then(response => {
        this.form = response.data
        this.open = true
        this.title = '修改试题'
      })
    },
    submitForm() {
      this.$refs.form.validate(valid => {
        if (valid) {
          if (this.form.questionId != null) {
            updateExamQuestion(this.form).then(() => {
              this.$modal.msgSuccess('修改成功')
              this.open = false
              this.getList()
            })
          } else {
            addExamQuestion(this.form).then(() => {
              this.$modal.msgSuccess('新增成功')
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const questionIds = row.questionId || this.ids
      this.$modal.confirm('是否确认删除试题编号为"' + questionIds + '"的数据项？').then(function() {
        return delExamQuestion(questionIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess('删除成功')
      }).catch(() => {})
    },
    handleExport() {
      this.download('education/examQuestion/export', { ...this.queryParams }, `exam_question_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
