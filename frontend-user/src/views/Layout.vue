<template>
  <div class="app-layout">
    <header class="app-header" :class="{ scrolled: isScrolled }">
      <div class="header-inner">
        <router-link to="/" class="logo">
          <span class="logo-icon">🐾</span>
          <span class="logo-text">爪印</span>
        </router-link>
        <nav class="nav-links">
          <router-link to="/" class="nav-item" exact-active-class="active">
            <el-icon><HomeFilled /></el-icon> 首页
          </router-link>
          <router-link to="/pets" class="nav-item" active-class="active">
            <el-icon><Search /></el-icon> 找宠物
          </router-link>
          <template v-if="userStore.isLoggedIn">
            <router-link to="/applications" class="nav-item" active-class="active">
              <el-icon><Document /></el-icon> 我的申请
            </router-link>
            <router-link to="/profile" class="nav-item" active-class="active">
              <el-icon><UserFilled /></el-icon> 个人中心
            </router-link>
          </template>
        </nav>
        <div class="header-actions">
          <template v-if="userStore.isLoggedIn">
            <div class="user-chip" @click="$router.push('/profile')">
              <el-avatar :size="30" :src="userStore.user?.avatar" class="user-avatar">
                {{ userStore.user?.nickname?.charAt(0) }}
              </el-avatar>
              <span class="user-name">{{ userStore.user?.nickname }}</span>
            </div>
            <button class="logout-btn" @click="handleLogout">退出</button>
          </template>
          <template v-else>
            <router-link to="/login">
              <el-button type="primary" round class="login-btn">登录 / 注册</el-button>
            </router-link>
          </template>
        </div>
      </div>
    </header>

    <main class="app-main">
      <router-view v-slot="{ Component }">
        <transition name="slide" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>

    <footer class="app-footer">
      <div class="footer-inner">
        <div class="footer-top">
          <div class="footer-brand">
            <span class="footer-logo">🐾 爪印</span>
            <p>让每一个生命都被温柔以待</p>
          </div>
          <div class="footer-nav">
            <div class="footer-col">
              <h4>平台</h4>
              <router-link to="/pets">浏览宠物</router-link>
              <router-link to="/register">注册账号</router-link>
            </div>
            <div class="footer-col">
              <h4>帮助</h4>
              <router-link to="/guide">领养须知</router-link>
              <router-link to="/faq">常见问题</router-link>
            </div>
            <div class="footer-col">
              <h4>联系</h4>
              <router-link to="/about">关于我们</router-link>
              <router-link to="/feedback">意见反馈</router-link>
            </div>
          </div>
        </div>
        <div class="footer-bottom">
          <p>&copy; 2025 爪印宠物领养平台 · 用爱连接每一个家</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useUserStore } from '../store/user'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'

const userStore = useUserStore()
const router = useRouter()
const isScrolled = ref(false)

const onScroll = () => {
  isScrolled.value = window.scrollY > 10
}

onMounted(() => window.addEventListener('scroll', onScroll, { passive: true }))
onUnmounted(() => window.removeEventListener('scroll', onScroll))

const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定退出',
    cancelButtonText: '取消',
    type: 'warning',
    customClass: 'custom-msgbox',
    buttonSize: 'default'
  }).then(async () => {
    await userStore.logout()
    ElMessage({ type: 'success', message: '已安全退出', duration: 2000 })
    router.push('/')
  }).catch(() => {})
}
</script>

<style lang="scss" scoped>
.app-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.app-header {
  position: sticky;
  top: 0;
  z-index: 100;
  background: rgba(255, 255, 255, 0.72);
  backdrop-filter: blur(24px) saturate(180%);
  -webkit-backdrop-filter: blur(24px) saturate(180%);
  border-bottom: 1px solid transparent;
  transition: all 0.35s var(--ease-out);

  &.scrolled {
    background: rgba(255, 255, 255, 0.92);
    border-bottom-color: var(--border);
    box-shadow: var(--shadow-sm);
  }
}

.header-inner {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
  height: 68px;
  display: flex;
  align-items: center;
  gap: 32px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 800;
  font-size: 22px;
  color: var(--primary);
  transition: transform 0.2s var(--ease-spring);
  &:hover { transform: scale(1.03); }
  .logo-icon {
    font-size: 26px;
    animation: floatSlow 4s ease-in-out infinite;
  }
}

.nav-links {
  display: flex;
  gap: 4px;
  flex: 1;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  border-radius: var(--radius-full);
  font-weight: 600;
  font-size: 14px;
  color: var(--text-secondary);
  transition: all 0.25s var(--ease-out);
  position: relative;

  .el-icon { font-size: 15px; }

  &:hover {
    color: var(--primary);
    background: var(--primary-bg);
  }
  &.active {
    color: var(--primary);
    background: var(--primary-bg);
  }
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-chip {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 4px 14px 4px 4px;
  border-radius: var(--radius-full);
  background: var(--bg-section);
  cursor: pointer;
  transition: all 0.25s var(--ease-out);
  &:hover {
    background: var(--bg-hover);
    box-shadow: var(--shadow-sm);
  }
}

.user-avatar {
  background: linear-gradient(135deg, var(--primary), var(--primary-light));
  color: white;
  font-weight: 700;
  font-size: 13px;
}

.user-name {
  font-weight: 700;
  font-size: 13px;
  color: var(--text-primary);
  max-width: 80px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.logout-btn {
  background: none;
  border: none;
  color: var(--text-muted);
  font-size: 13px;
  font-weight: 600;
  cursor: pointer;
  padding: 6px 12px;
  border-radius: var(--radius-sm);
  transition: all 0.2s;
  font-family: inherit;
  &:hover {
    color: var(--primary);
    background: var(--primary-bg);
  }
}

.login-btn {
  font-weight: 700 !important;
  padding: 8px 24px !important;
}

.app-main {
  flex: 1;
  max-width: 1200px;
  width: 100%;
  margin: 0 auto;
  padding: 28px 24px;
}

/* Footer */
.app-footer {
  background: linear-gradient(180deg, #2D2A26 0%, #1a1816 100%);
  color: rgba(255, 255, 255, 0.6);
  margin-top: 80px;
}

.footer-inner {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 24px;
}

.footer-top {
  display: flex;
  justify-content: space-between;
  padding: 48px 0 32px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}

.footer-brand {
  .footer-logo {
    font-size: 22px;
    font-weight: 800;
    color: white;
    display: block;
    margin-bottom: 8px;
  }
  p {
    font-size: 14px;
    color: rgba(255, 255, 255, 0.4);
  }
}

.footer-nav {
  display: flex;
  gap: 64px;
}

.footer-col {
  display: flex;
  flex-direction: column;
  gap: 8px;
  h4 {
    color: rgba(255, 255, 255, 0.85);
    font-size: 14px;
    font-weight: 700;
    margin-bottom: 4px;
  }
  a {
    font-size: 13px;
    color: rgba(255, 255, 255, 0.4);
    transition: color 0.2s;
    &:hover { color: rgba(255, 255, 255, 0.8); }
  }
}

.footer-bottom {
  padding: 20px 0;
  text-align: center;
  p {
    font-size: 13px;
    color: rgba(255, 255, 255, 0.2);
  }
}

@media (max-width: 768px) {
  .header-inner { gap: 16px; }
  .nav-links { gap: 2px; }
  .nav-item { padding: 6px 10px; font-size: 13px; }
  .footer-top { flex-direction: column; gap: 32px; }
  .footer-nav { gap: 32px; }
}
</style>
