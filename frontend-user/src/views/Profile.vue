<template>
  <div class="profile-page">
    <div class="page-header animate-in">
      <h1>👤 个人中心</h1>
      <p>管理你的个人资料</p>
    </div>

    <div class="profile-card animate-in animate-delay-1" v-loading="loading" element-loading-text="加载中...">
      <div class="profile-top">
        <div class="profile-avatar-wrap">
          <el-avatar :size="72" :src="userStore.user?.avatar" class="profile-avatar">
            {{ userStore.user?.nickname?.charAt(0) }}
          </el-avatar>
        </div>
        <div class="profile-meta">
          <h2>{{ userStore.user?.nickname }}</h2>
          <span class="profile-username">@{{ userStore.user?.username }}</span>
          <span class="profile-joined">加入于 {{ formatDate(userStore.user?.createTime) }}</span>
        </div>
      </div>

      <el-divider />

      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-position="top"
        class="profile-form"
      >
        <div class="form-grid">
          <el-form-item label="昵称" prop="nickname">
            <el-input v-model="form.nickname" placeholder="请输入昵称" />
          </el-form-item>
          <el-form-item label="手机号" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入手机号" />
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="form.email" placeholder="请输入邮箱" />
          </el-form-item>
          <el-form-item label="头像URL" prop="avatar">
            <el-input v-model="form.avatar" placeholder="请输入头像图片地址" />
          </el-form-item>
        </div>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" type="textarea" :rows="2" placeholder="请输入地址" />
        </el-form-item>
        <div class="form-actions">
          <el-button type="primary" round :loading="saving" @click="handleSave">
            {{ saving ? '保存中...' : '保存修改' }}
          </el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getUserInfo, updateUser } from '../api/user'
import { useUserStore } from '../store/user'

const userStore = useUserStore()
const formRef = ref(null)
const loading = ref(false)
const saving = ref(false)

const form = ref({ nickname: '', phone: '', email: '', address: '', avatar: '' })
const rules = {
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }]
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}年${d.getMonth() + 1}月${d.getDate()}日`
}

const handleSave = async () => {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  saving.value = true
  try {
    const res = await updateUser(form.value)
    userStore.setUser(res.data)
    ElMessage({ type: 'success', message: '资料更新成功', duration: 2000 })
  } finally {
    saving.value = false
  }
}

onMounted(async () => {
  loading.value = true
  try {
    const res = await getUserInfo()
    const u = res.data
    form.value = {
      nickname: u.nickname || '',
      phone: u.phone || '',
      email: u.email || '',
      address: u.address || '',
      avatar: u.avatar || ''
    }
    userStore.setUser(u)
  } finally {
    loading.value = false
  }
})
</script>

<style lang="scss" scoped>
.page-header {
  margin-bottom: 24px;
  h1 { font-size: 28px; font-weight: 800; margin-bottom: 6px; }
  p { color: var(--text-muted); font-size: 15px; }
}

.profile-card {
  background: var(--bg-card);
  border-radius: var(--radius-md);
  padding: 32px;
  box-shadow: var(--shadow-xs);
  border: 1px solid var(--border-light);
}

.profile-top {
  display: flex;
  align-items: center;
  gap: 20px;
}

.profile-avatar {
  background: linear-gradient(135deg, var(--primary), var(--primary-light));
  color: white;
  font-size: 26px;
  font-weight: 800;
}

.profile-meta {
  h2 { font-size: 22px; font-weight: 700; margin-bottom: 2px; }
}

.profile-username {
  display: block;
  color: var(--text-muted);
  font-size: 14px;
  font-weight: 600;
}

.profile-joined {
  display: block;
  color: var(--text-light);
  font-size: 12px;
  margin-top: 4px;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 0 24px;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 8px;
}

@media (max-width: 768px) {
  .form-grid { grid-template-columns: 1fr; }
  .profile-card { padding: 24px; }
}
</style>
