<template>
  <div class="auth-page">
    <div class="auth-visual">
      <div class="auth-visual-bg"></div>
      <div class="auth-visual-content">
        <router-link to="/" class="auth-brand">🐾 爪印</router-link>
        <div class="auth-visual-text">
          <h2>欢迎回来</h2>
          <p>登录后即可浏览宠物、提交领养申请</p>
        </div>
        <div class="auth-visual-image">
          <img src="/images/pets/cat-ragdoll.jpg" alt="可爱的宠物" />
        </div>
        <div class="auth-visual-dots">
          <span class="dot active"></span>
          <span class="dot"></span>
          <span class="dot"></span>
        </div>
      </div>
    </div>

    <div class="auth-form-side">
      <div class="auth-form-inner">
        <div class="auth-form-header animate-in">
          <h1>登录</h1>
          <p>使用你的账号登录平台</p>
        </div>

        <el-form
          ref="formRef"
          :model="form"
          :rules="rules"
          size="large"
          class="auth-form animate-in animate-delay-2"
          @keyup.enter="handleLogin"
        >
          <el-form-item prop="username">
            <el-input v-model="form.username" :prefix-icon="User" placeholder="请输入用户名" />
          </el-form-item>
          <el-form-item prop="password">
            <el-input v-model="form.password" type="password" :prefix-icon="Lock" placeholder="请输入密码" show-password />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" round class="auth-submit" :loading="loading" @click="handleLogin">
              {{ loading ? '登录中...' : '登 录' }}
            </el-button>
          </el-form-item>
        </el-form>

        <div class="auth-footer animate-in animate-delay-3">
          还没有账号？
          <router-link to="/register" class="auth-link">立即注册</router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import { login } from '../api/user'
import { useUserStore } from '../store/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()
const formRef = ref(null)
const loading = ref(false)

const form = ref({ username: '', password: '' })
const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const handleLogin = async () => {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  loading.value = true
  try {
    const res = await login(form.value)
    userStore.setUser(res.data)
    ElMessage({ type: 'success', message: `欢迎回来，${res.data.nickname}`, duration: 2500 })
    // 优先使用查询参数中的redirect，其次使用localStorage中保存的redirect
    const redirect = route.query.redirect || localStorage.getItem('login_redirect') || '/'
    // 清除localStorage中的redirect
    localStorage.removeItem('login_redirect')
    router.push(redirect)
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
  background: linear-gradient(135deg, var(--primary) 0%, #FF8F65 50%, #FFB088 100%);
  background-size: 200% 200%;
  animation: gradientShift 8s ease infinite;
  &::after {
    content: '';
    position: absolute;
    inset: 0;
    background: radial-gradient(circle at 30% 70%, rgba(255,255,255,0.1) 0%, transparent 60%);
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
  transition: opacity 0.2s;
  &:hover { opacity: 1; }
}

.auth-visual-text {
  margin-bottom: 36px;
  h2 {
    font-size: 34px;
    font-weight: 800;
    margin-bottom: 10px;
    text-shadow: 0 2px 12px rgba(0,0,0,0.1);
  }
  p {
    font-size: 16px;
    opacity: 0.8;
  }
}

.auth-visual-image {
  width: 300px;
  height: 300px;
  margin: 0 auto;
  border-radius: var(--radius-lg);
  overflow: hidden;
  box-shadow: 0 24px 64px rgba(0, 0, 0, 0.2);
  border: 4px solid rgba(255,255,255,0.2);
  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform 4s var(--ease-smooth);
  }
  &:hover img { transform: scale(1.05); }
}

.auth-visual-dots {
  display: flex;
  justify-content: center;
  gap: 8px;
  margin-top: 28px;
  .dot {
    width: 8px;
    height: 8px;
    border-radius: 50%;
    background: rgba(255,255,255,0.3);
    transition: all 0.3s;
    &.active {
      background: white;
      width: 24px;
      border-radius: 4px;
    }
  }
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
  max-width: 380px;
}

.auth-form-header {
  margin-bottom: 36px;
  h1 {
    font-size: 30px;
    font-weight: 800;
    margin-bottom: 8px;
  }
  p {
    color: var(--text-muted);
    font-size: 15px;
  }
}

.auth-form {
  .el-form-item {
    margin-bottom: 20px;
  }
}

.auth-submit {
  width: 100%;
  height: 50px !important;
  font-size: 16px !important;
  font-weight: 700 !important;
  box-shadow: 0 4px 16px rgba(255, 107, 53, 0.25);
  transition: all 0.3s var(--ease-out) !important;
  &:hover {
    box-shadow: 0 8px 28px rgba(255, 107, 53, 0.35);
    transform: translateY(-1px);
  }
}

.auth-footer {
  text-align: center;
  margin-top: 28px;
  color: var(--text-secondary);
  font-size: 14px;
}

.auth-link {
  color: var(--primary);
  font-weight: 700;
  transition: all 0.2s;
  &:hover { text-decoration: underline; }
}

@media (max-width: 768px) {
  .auth-page { grid-template-columns: 1fr; }
  .auth-visual { display: none; }
}
</style>
