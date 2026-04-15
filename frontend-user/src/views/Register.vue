<template>
  <div class="auth-page">
    <div class="auth-visual">
      <div class="auth-visual-bg teal"></div>
      <div class="auth-visual-content">
        <router-link to="/" class="auth-brand">🐾 爪印</router-link>
        <div class="auth-visual-text">
          <h2>加入我们</h2>
          <p>注册成为会员，开启你的领养之旅</p>
        </div>
        <div class="auth-visual-image">
          <img src="/images/pets/dog-teddy.jpg" alt="可爱的宠物" />
        </div>
      </div>
    </div>

    <div class="auth-form-side">
      <div class="auth-form-inner">
        <div class="auth-form-header animate-in">
          <h1>注册</h1>
          <p>创建你的爪印账号</p>
        </div>

        <el-form
          ref="formRef"
          :model="form"
          :rules="rules"
          size="large"
          class="auth-form animate-in animate-delay-2"
          @keyup.enter="handleRegister"
        >
          <div class="form-row">
            <el-form-item prop="username">
              <el-input v-model="form.username" :prefix-icon="User" placeholder="设置用户名" />
            </el-form-item>
            <el-form-item prop="nickname">
              <el-input v-model="form.nickname" :prefix-icon="UserFilled" placeholder="设置昵称" />
            </el-form-item>
          </div>
          <el-form-item prop="password">
            <el-input v-model="form.password" type="password" :prefix-icon="Lock" placeholder="设置密码（至少6位）" show-password />
          </el-form-item>
          <el-form-item prop="confirmPassword">
            <el-input v-model="form.confirmPassword" type="password" :prefix-icon="Lock" placeholder="确认密码" show-password />
          </el-form-item>
          <div class="form-row">
            <el-form-item prop="phone">
              <el-input v-model="form.phone" :prefix-icon="Phone" placeholder="手机号（选填）" />
            </el-form-item>
            <el-form-item prop="email">
              <el-input v-model="form.email" :prefix-icon="Message" placeholder="邮箱（选填）" />
            </el-form-item>
          </div>
          <el-form-item>
            <el-button type="primary" round class="auth-submit" :loading="loading" @click="handleRegister">
              {{ loading ? '注册中...' : '注 册' }}
            </el-button>
          </el-form-item>
        </el-form>

        <div class="auth-footer animate-in animate-delay-3">
          已有账号？
          <router-link to="/login" class="auth-link">立即登录</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, UserFilled, Lock, Phone, Message } from '@element-plus/icons-vue'
import { register } from '../api/user'

const router = useRouter()
const formRef = ref(null)
const loading = ref(false)

const form = ref({ username: '', nickname: '', password: '', confirmPassword: '', phone: '', email: '' })

const validateConfirm = (rule, value, callback) => {
  if (value !== form.value.password) callback(new Error('两次密码不一致'))
  else callback()
}

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '长度3-20位', trigger: 'blur' }
  ],
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 32, message: '长度6-32位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validateConfirm, trigger: 'blur' }
  ]
}

const handleRegister = async () => {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  loading.value = true
  try {
    await register({
      username: form.value.username,
      password: form.value.password,
      nickname: form.value.nickname,
      phone: form.value.phone,
      email: form.value.email
    })
    ElMessage({ type: 'success', message: '注册成功，请登录', duration: 2500 })
    router.push('/login')
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.auth-page {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1fr 1fr;
}

.auth-visual {
  position: relative;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
}

.auth-visual-bg {
  position: absolute;
  inset: 0;
  background: linear-gradient(135deg, var(--accent) 0%, #5DD9CE 50%, #8BE8DE 100%);
  background-size: 200% 200%;
  animation: gradientShift 8s ease infinite;
  &::after {
    content: '';
    position: absolute;
    inset: 0;
    background: radial-gradient(circle at 70% 30%, rgba(255,255,255,0.1) 0%, transparent 60%);
  }
}

.auth-visual-content {
  position: relative;
  z-index: 1;
  text-align: center;
  padding: 40px;
  color: white;
}

.auth-brand {
  display: inline-block;
  font-size: 24px;
  font-weight: 800;
  color: white;
  margin-bottom: 40px;
  opacity: 0.9;
}

.auth-visual-text {
  margin-bottom: 36px;
  h2 { font-size: 34px; font-weight: 800; margin-bottom: 10px; }
  p { font-size: 16px; opacity: 0.8; }
}

.auth-visual-image {
  width: 300px;
  height: 300px;
  margin: 0 auto;
  border-radius: var(--radius-lg);
  overflow: hidden;
  box-shadow: 0 24px 64px rgba(0, 0, 0, 0.2);
  border: 4px solid rgba(255,255,255,0.2);
  img { width: 100%; height: 100%; object-fit: cover; }
}

.auth-form-side {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
  background: var(--bg-warm);
}

.auth-form-inner {
  width: 100%;
  max-width: 440px;
}

.auth-form-header {
  margin-bottom: 32px;
  h1 { font-size: 30px; font-weight: 800; margin-bottom: 8px; }
  p { color: var(--text-muted); font-size: 15px; }
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}

.auth-form .el-form-item {
  margin-bottom: 18px;
}

.auth-submit {
  width: 100%;
  height: 50px !important;
  font-size: 16px !important;
  font-weight: 700 !important;
  box-shadow: 0 4px 16px rgba(255, 107, 53, 0.25);
}

.auth-footer {
  text-align: center;
  margin-top: 24px;
  color: var(--text-secondary);
  font-size: 14px;
}

.auth-link {
  color: var(--primary);
  font-weight: 700;
  &:hover { text-decoration: underline; }
}

@media (max-width: 768px) {
  .auth-page { grid-template-columns: 1fr; }
  .auth-visual { display: none; }
  .form-row { grid-template-columns: 1fr; }
}
</style>
