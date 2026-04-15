<template>
  <div class="home">
    <!-- Hero -->
    <section class="hero">
      <div class="hero-bg">
        <div class="hero-orb orb-1"></div>
        <div class="hero-orb orb-2"></div>
        <div class="hero-orb orb-3"></div>
        <div class="hero-grid-pattern"></div>
      </div>

      <div class="hero-content animate-in">
        <div class="hero-badge animate-in animate-delay-1">
          <span class="badge-dot"></span> 已有 1500+ 宠物找到温暖的家
        </div>
        <h1 class="hero-title animate-in animate-delay-2">
          给毛孩子一个<br/>
          <span class="highlight">温暖的家</span>
        </h1>
        <p class="hero-desc animate-in animate-delay-3">
          每一只宠物都值得被爱。在这里，找到你的命中注定，开启一段美好的陪伴之旅。
        </p>
        <div class="hero-actions animate-in animate-delay-4">
          <router-link to="/pets">
            <el-button type="primary" size="large" round class="hero-btn-primary">
              <el-icon><Search /></el-icon> 开始寻找
            </el-button>
          </router-link>
          <router-link to="/register" v-if="!userStore.isLoggedIn">
            <el-button size="large" round class="hero-btn-ghost">加入我们</el-button>
          </router-link>
        </div>
        <div class="hero-stats animate-in animate-delay-5">
          <div class="stat" v-for="s in stats" :key="s.label">
            <span class="stat-num">{{ s.num }}</span>
            <span class="stat-label">{{ s.label }}</span>
          </div>
        </div>
      </div>

      <div class="hero-visual animate-in animate-delay-3">
        <div class="hero-image-stack">
          <div class="hero-img-main">
            <img src="/images/pets/dog-golden.jpg" alt="可爱的宠物" @error="onImgError" />
          </div>
          <div class="hero-img-float float-1">
            <img src="/images/pets/cat-orange.jpg" alt="" @error="onImgError" />
          </div>
          <div class="floating-tag tag-1">🐱 猫咪等你来</div>
          <div class="floating-tag tag-2">🐶 狗狗想回家</div>
          <div class="floating-tag tag-3">❤️ 领养代替购买</div>
        </div>
      </div>
    </section>

    <!-- Featured Pets -->
    <section class="featured">
      <div class="section-header animate-in">
        <div>
          <h2 class="section-title">🌟 推荐宠物</h2>
          <p class="section-desc">精选待领养的毛孩子，等待与你相遇</p>
        </div>
        <router-link to="/pets" class="view-all-btn">
          查看全部 <el-icon><ArrowRight /></el-icon>
        </router-link>
      </div>

      <div class="pet-grid" v-loading="loading">
        <div
          v-for="(pet, idx) in featuredPets"
          :key="pet.id"
          class="pet-card animate-in"
          :class="`animate-delay-${idx + 1}`"
          @click="$router.push(`/pet/${pet.id}`)"
        >
          <div class="pet-card-img">
            <img :src="pet.imageUrl" :alt="pet.name" @error="onImgError" />
            <div class="pet-card-overlay">
              <span>查看详情</span>
            </div>
            <div class="pet-gender-dot" :class="pet.gender">
              {{ pet.gender === 'male' ? '♂' : '♀' }}
            </div>
          </div>
          <div class="pet-card-body">
            <div class="pet-card-top">
              <h3>{{ pet.name }}</h3>
              <span class="pet-breed-label">{{ pet.breed }}</span>
            </div>
            <div class="pet-card-tags">
              <span class="mini-tag">{{ formatAge(pet.age) }}</span>
              <span class="mini-tag accent">{{ pet.healthStatus?.split('，')[0] }}</span>
            </div>
            <p class="pet-card-desc">{{ pet.personality }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- How it works -->
    <section class="process-section">
      <div class="section-header animate-in" style="justify-content: center;">
        <div style="text-align: center;">
          <h2 class="section-title">📋 领养流程</h2>
          <p class="section-desc">简单四步，带毛孩子回家</p>
        </div>
      </div>
      <div class="process-steps">
        <div class="process-step animate-in" :class="`animate-delay-${i}`" v-for="(step, i) in steps" :key="i">
          <div class="step-number">{{ String(i + 1).padStart(2, '0') }}</div>
          <div class="step-icon">{{ step.icon }}</div>
          <h3>{{ step.title }}</h3>
          <p>{{ step.desc }}</p>
          <div class="step-connector" v-if="i < steps.length - 1"></div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getPetList } from '../api/pet'
import { useUserStore } from '../store/user'

const userStore = useUserStore()
const featuredPets = ref([])
const loading = ref(false)

const stats = [
  { num: '200+', label: '待领养宠物' },
  { num: '1500+', label: '成功领养' },
  { num: '98%', label: '好评率' }
]

const steps = [
  { icon: '🔍', title: '浏览宠物', desc: '在平台上浏览待领养的宠物，找到心仪的毛孩子' },
  { icon: '📝', title: '提交申请', desc: '填写领养申请表，告诉我们你的情况和领养意愿' },
  { icon: '✅', title: '审核通过', desc: '工作人员审核申请，确保宠物能得到良好的照顾' },
  { icon: '🏠', title: '接回家', desc: '审核通过后，带上你的爱心，接毛孩子回家' }
]

const formatAge = (months) => {
  if (months < 12) return `${months}个月`
  const y = Math.floor(months / 12)
  const m = months % 12
  return m > 0 ? `${y}岁${m}月` : `${y}岁`
}

import placeholderImg from '../assets/pet-placeholder.svg'

const onImgError = (e) => {
  e.target.src = placeholderImg
}

onMounted(async () => {
  loading.value = true
  try {
    const res = await getPetList({ page: 1, size: 8 })
    featuredPets.value = res.data.records
  } finally {
    loading.value = false
  }
})
</script>

<style lang="scss" scoped>
/* ===== Hero ===== */
.hero {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 48px;
  align-items: center;
  padding: 48px 0 72px;
  position: relative;
  overflow: hidden;
}

.hero-bg {
  position: absolute;
  inset: -100px;
  pointer-events: none;
  z-index: 0;
}

.hero-orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  opacity: 0.12;
}
.orb-1 { width: 500px; height: 500px; background: var(--primary); top: -150px; right: -100px; }
.orb-2 { width: 300px; height: 300px; background: var(--accent); bottom: -80px; left: 5%; }
.orb-3 { width: 200px; height: 200px; background: #FFD93D; top: 40%; left: 35%; opacity: 0.08; }

.hero-grid-pattern {
  position: absolute;
  inset: 0;
  background-image: radial-gradient(circle, var(--border) 1px, transparent 1px);
  background-size: 32px 32px;
  opacity: 0.3;
}

.hero-content {
  position: relative;
  z-index: 1;
}

.hero-badge {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 6px 16px;
  background: var(--bg-card);
  border: 1px solid var(--border);
  border-radius: var(--radius-full);
  font-size: 13px;
  font-weight: 600;
  color: var(--text-secondary);
  margin-bottom: 20px;
  box-shadow: var(--shadow-xs);
}

.badge-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: var(--accent);
  animation: pulse 2s ease-in-out infinite;
}

.hero-title {
  font-size: 46px;
  font-weight: 800;
  line-height: 1.15;
  margin-bottom: 18px;
  letter-spacing: -0.5px;
  .highlight {
    color: var(--primary);
    position: relative;
    display: inline-block;
    &::after {
      content: '';
      position: absolute;
      bottom: 4px;
      left: -4px;
      right: -4px;
      height: 14px;
      background: linear-gradient(90deg, rgba(255, 107, 53, 0.18), rgba(255, 107, 53, 0.06));
      border-radius: 4px;
      z-index: -1;
    }
  }
}

.hero-desc {
  font-size: 17px;
  color: var(--text-secondary);
  margin-bottom: 32px;
  max-width: 420px;
  line-height: 1.8;
}

.hero-actions {
  display: flex;
  gap: 12px;
  margin-bottom: 48px;
}

.hero-btn-primary {
  padding: 14px 36px !important;
  font-size: 16px !important;
  font-weight: 700 !important;
  box-shadow: 0 4px 16px rgba(255, 107, 53, 0.3) !important;
  transition: all 0.3s var(--ease-out) !important;
  &:hover {
    box-shadow: 0 8px 28px rgba(255, 107, 53, 0.4) !important;
    transform: translateY(-2px);
  }
}

.hero-btn-ghost {
  padding: 14px 36px !important;
  font-size: 16px !important;
  font-weight: 700 !important;
  border: 2px solid var(--border) !important;
  color: var(--text-primary) !important;
  background: transparent !important;
  transition: all 0.3s var(--ease-out) !important;
  &:hover {
    border-color: var(--primary) !important;
    color: var(--primary) !important;
    background: var(--primary-bg) !important;
  }
}

.hero-stats {
  display: flex;
  gap: 48px;
}

.stat {
  display: flex;
  flex-direction: column;
}

.stat-num {
  font-size: 30px;
  font-weight: 800;
  background: linear-gradient(135deg, var(--primary), var(--primary-light));
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  line-height: 1.2;
}

.stat-label {
  font-size: 13px;
  color: var(--text-muted);
  font-weight: 600;
}

/* Hero Visual */
.hero-visual {
  position: relative;
  z-index: 1;
  overflow: hidden;
}

.hero-image-stack {
  position: relative;
}

.hero-img-main {
  border-radius: var(--radius-lg);
  overflow: hidden;
  box-shadow: var(--shadow-xl);
  img {
    width: 100%;
    height: 440px;
    object-fit: cover;
    transition: transform 6s var(--ease-smooth);
  }
  &:hover img {
    transform: scale(1.04);
  }
}

.hero-img-float {
  position: absolute;
  border-radius: var(--radius-md);
  overflow: hidden;
  box-shadow: var(--shadow-lg);
  border: 3px solid white;
  animation: floatSlow 5s ease-in-out infinite;
  &.float-1 {
    width: 140px;
    height: 140px;
    bottom: -20px;
    left: 8px;
    animation-delay: 1s;
    img { width: 100%; height: 100%; object-fit: cover; }
  }
}

.floating-tag {
  position: absolute;
  background: white;
  padding: 10px 18px;
  border-radius: var(--radius-full);
  box-shadow: var(--shadow-md);
  font-weight: 700;
  font-size: 13px;
  color: var(--text-primary);
  white-space: nowrap;
  animation: float 3.5s ease-in-out infinite;
  &.tag-1 { top: 16px; left: 8px; animation-delay: 0s; }
  &.tag-2 { bottom: 60px; right: 8px; animation-delay: 1.2s; }
  &.tag-3 { top: 50%; right: 8px; animation-delay: 2.4s; font-size: 12px; }
}

/* ===== Featured ===== */
.featured {
  padding: 48px 0;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  margin-bottom: 28px;
}

.section-title {
  font-size: 26px;
  font-weight: 800;
  margin-bottom: 4px;
}

.section-desc {
  font-size: 14px;
  color: var(--text-muted);
}

.view-all-btn {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  color: var(--primary);
  font-weight: 700;
  font-size: 14px;
  padding: 8px 16px;
  border-radius: var(--radius-full);
  transition: all 0.25s var(--ease-out);
  &:hover {
    background: var(--primary-bg);
    gap: 8px;
  }
}

.pet-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  min-height: 200px;
}

.pet-card {
  background: var(--bg-card);
  border-radius: var(--radius-md);
  overflow: hidden;
  box-shadow: var(--shadow-xs);
  border: 1px solid var(--border-light);
  cursor: pointer;
  transition: all 0.35s var(--ease-out);
  &:hover {
    transform: translateY(-6px);
    box-shadow: var(--shadow-lg);
    border-color: transparent;
    .pet-card-overlay { opacity: 1; }
    .pet-card-img img { transform: scale(1.08); }
  }
}

.pet-card-img {
  position: relative;
  height: 200px;
  overflow: hidden;
  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform 0.5s var(--ease-out);
  }
}

.pet-card-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, transparent 40%, rgba(0,0,0,0.5) 100%);
  display: flex;
  align-items: flex-end;
  justify-content: center;
  padding-bottom: 16px;
  opacity: 0;
  transition: opacity 0.35s var(--ease-out);
  span {
    color: white;
    font-size: 13px;
    font-weight: 700;
    padding: 6px 16px;
    background: rgba(255,255,255,0.2);
    backdrop-filter: blur(8px);
    border-radius: var(--radius-full);
  }
}

.pet-gender-dot {
  position: absolute;
  top: 10px;
  right: 10px;
  width: 30px;
  height: 30px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: 700;
  backdrop-filter: blur(8px);
  box-shadow: var(--shadow-sm);
  &.male { background: rgba(59, 130, 246, 0.85); color: white; }
  &.female { background: rgba(236, 72, 153, 0.85); color: white; }
}

.pet-card-body {
  padding: 14px 16px 16px;
}

.pet-card-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  h3 { font-size: 16px; font-weight: 700; }
}

.pet-breed-label {
  font-size: 11px;
  font-weight: 600;
  color: var(--text-muted);
  background: var(--bg-section);
  padding: 2px 8px;
  border-radius: var(--radius-full);
}

.pet-card-tags {
  display: flex;
  gap: 6px;
  margin-bottom: 8px;
}

.mini-tag {
  font-size: 11px;
  font-weight: 600;
  padding: 2px 8px;
  border-radius: var(--radius-full);
  background: var(--bg-section);
  color: var(--text-secondary);
  &.accent {
    background: var(--accent-bg);
    color: #1a9e92;
  }
}

.pet-card-desc {
  font-size: 13px;
  color: var(--text-muted);
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  line-height: 1.5;
}

/* ===== Process ===== */
.process-section {
  padding: 60px 0 40px;
}

.process-steps {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-top: 32px;
}

.process-step {
  text-align: center;
  padding: 32px 20px 28px;
  background: var(--bg-card);
  border-radius: var(--radius-md);
  border: 1px solid var(--border-light);
  position: relative;
  transition: all 0.35s var(--ease-out);
  &:hover {
    transform: translateY(-4px);
    box-shadow: var(--shadow-md);
    border-color: transparent;
    .step-number { color: var(--primary); }
  }
}

.step-number {
  font-size: 12px;
  font-weight: 800;
  color: var(--text-light);
  letter-spacing: 1px;
  margin-bottom: 12px;
  transition: color 0.3s;
}

.step-icon {
  font-size: 40px;
  margin-bottom: 14px;
}

.process-step h3 {
  font-size: 16px;
  font-weight: 700;
  margin-bottom: 8px;
}

.process-step p {
  font-size: 13px;
  color: var(--text-muted);
  line-height: 1.6;
}

@media (max-width: 1024px) {
  .pet-grid { grid-template-columns: repeat(3, 1fr); }
}

@media (max-width: 768px) {
  .hero { grid-template-columns: 1fr; text-align: center; padding: 24px 0 48px; }
  .hero-desc { margin: 0 auto 32px; }
  .hero-actions { justify-content: center; }
  .hero-stats { justify-content: center; }
  .hero-title { font-size: 32px; }
  .pet-grid { grid-template-columns: repeat(2, 1fr); }
  .process-steps { grid-template-columns: repeat(2, 1fr); }
}
</style>
