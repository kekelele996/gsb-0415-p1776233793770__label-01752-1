<template>
  <div class="info-page">
    <div class="info-header">
      <h1>💬 意见反馈</h1>
      <p>您的每一条建议都是我们进步的动力</p>
    </div>

    <div class="feedback-card">
      <el-form ref="formRef" :model="form" :rules="rules" label-position="top" size="large">
        <el-form-item label="反馈类型" prop="type">
          <el-select v-model="form.type" placeholder="请选择反馈类型" style="width: 100%">
            <el-option label="功能建议" value="suggestion" />
            <el-option label="Bug 反馈" value="bug" />
            <el-option label="体验优化" value="experience" />
            <el-option label="其他" value="other" />
          </el-select>
        </el-form-item>
        <el-form-item label="反馈内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="6" placeholder="请详细描述您的建议或遇到的问题..." maxlength="500" show-word-limit />
        </el-form-item>
        <el-form-item label="联系方式（选填）">
          <el-input v-model="form.contact" placeholder="手机号或邮箱，方便我们回复您" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" round class="submit-btn" :loading="loading" @click="handleSubmit">
            提交反馈
          </el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="feedback-tips">
      <h3>💡 温馨提示</h3>
      <ul>
        <li>反馈内容请尽量详细，方便我们快速定位和处理</li>
        <li>如遇紧急问题，请直接拨打客服电话：400-888-7297</li>
        <li>我们会在 1-3 个工作日内处理您的反馈</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const formRef = ref(null)
const loading = ref(false)
const form = ref({ type: '', content: '', contact: '' })
const rules = {
  type: [{ required: true, message: '请选择反馈类型', trigger: 'change' }],
  content: [{ required: true, message: '请输入反馈内容', trigger: 'blur' }, { min: 10, message: '反馈内容至少 10 个字', trigger: 'blur' }]
}

const handleSubmit = async () => {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  loading.value = true
  setTimeout(() => {
    loading.value = false
    ElMessage.success('感谢您的反馈，我们会尽快处理！')
    form.value = { type: '', content: '', contact: '' }
    formRef.value?.resetFields()
  }, 800)
}
</script>

<style lang="scss" scoped>
.info-page {
  max-width: 640px;
  margin: 0 auto;
  padding: 20px 0 60px;
}
.info-header {
  text-align: center;
  margin-bottom: 40px;
  h1 { font-size: 32px; font-weight: 800; margin-bottom: 12px; }
  p { color: var(--text-secondary); font-size: 15px; }
}
.feedback-card {
  background: white;
  border-radius: var(--radius-lg);
  padding: 32px;
  box-shadow: var(--shadow-sm);
}
.submit-btn {
  width: 100%;
  height: 48px !important;
  font-size: 16px !important;
  font-weight: 700 !important;
}
.feedback-tips {
  margin-top: 24px;
  padding: 24px;
  background: var(--bg-section);
  border-radius: var(--radius-lg);
  h3 { font-size: 15px; font-weight: 700; margin-bottom: 12px; }
  ul {
    list-style: none;
    padding: 0;
    li {
      padding: 4px 0;
      color: var(--text-muted);
      font-size: 13px;
      &::before { content: '• '; color: var(--primary); }
    }
  }
}
</style>
