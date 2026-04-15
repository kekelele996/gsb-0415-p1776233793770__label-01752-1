<template>
  <div class="pet-detail-page" v-loading="loading" element-loading-text="加载中...">
    <div class="back-nav animate-in">
      <button class="back-btn" @click="$router.back()">
        <el-icon><ArrowLeft /></el-icon> 返回列表
      </button>
    </div>

    <template v-if="pet">
      <div class="detail-layout">
        <!-- Image -->
        <div class="detail-image animate-in animate-delay-1">
          <img :src="pet.imageUrl" :alt="pet.name" @error="onImgError" />
          <div class="status-pill" :class="pet.status">
            {{ statusMap[pet.status] }}
          </div>
        </div>

        <!-- Info -->
        <div class="detail-info">
          <div class="info-top animate-in animate-delay-2">
            <h1>{{ pet.name }}</h1>
            <el-tag :type="pet.gender === 'male' ? '' : 'danger'" size="large" round>
              {{ pet.gender === 'male' ? '♂ 公' : '♀ 母' }}
            </el-tag>
          </div>
          <p class="info-breed animate-in animate-delay-2">{{ pet.breed }}</p>

          <div class="info-metrics animate-in animate-delay-3">
            <div class="metric">
              <div class="metric-icon">🎂</div>
              <div class="metric-text">
                <span class="metric-label">年龄</span>
                <span class="metric-value">{{ formatAge(pet.age) }}</span>
              </div>
            </div>
            <div class="metric">
              <div class="metric-icon">📏</div>
              <div class="metric-text">
                <span class="metric-label">体型</span>
                <span class="metric-value">{{ sizeMap[pet.size] }}</span>
              </div>
            </div>
            <div class="metric">
              <div class="metric-icon">💚</div>
              <div class="metric-text">
                <span class="metric-label">健康</span>
                <span class="metric-value">{{ pet.healthStatus }}</span>
              </div>
            </div>
          </div>

          <div class="info-block animate-in animate-delay-4">
            <h3>🐾 性格特点</h3>
            <p>{{ pet.personality }}</p>
          </div>

          <div class="info-block animate-in animate-delay-5" v-if="pet.description">
            <h3>📝 详细介绍</h3>
            <p>{{ pet.description }}</p>
          </div>

          <div class="detail-cta animate-in animate-delay-6" v-if="pet.status === 'available'">
            <el-button type="primary" size="large" round class="adopt-btn" @click="openApplyDialog">
              ❤️ 我要领养 TA
            </el-button>
          </div>
          <div class="detail-cta animate-in animate-delay-6" v-else>
            <el-tag type="warning" size="large" effect="dark" round>该宠物暂不可领养</el-tag>
          </div>
        </div>
      </div>
    </template>

    <!-- Apply Dialog -->
    <el-dialog
      v-model="showApplyDialog"
      title="提交领养申请"
      width="540px"
      :close-on-click-modal="false"
      destroy-on-close
    >
      <div class="apply-pet-preview" v-if="pet">
        <img :src="pet.imageUrl" :alt="pet.name" @error="onImgError" />
        <div>
          <strong>{{ pet.name }}</strong>
          <span>{{ pet.breed }} · {{ formatAge(pet.age) }}</span>
        </div>
      </div>
      <el-form ref="applyFormRef" :model="applyForm" :rules="applyRules" label-position="top">
        <el-form-item label="领养理由" prop="reason">
          <el-input v-model="applyForm.reason" type="textarea" :rows="4" placeholder="请详细说明你想领养的原因，让我们了解你的诚意..." maxlength="500" show-word-limit />
        </el-form-item>
        <el-form-item label="养宠经验" prop="experience">
          <el-input v-model="applyForm.experience" type="textarea" :rows="3" placeholder="请描述你的养宠经验（选填）" maxlength="300" show-word-limit />
        </el-form-item>
        <el-form-item label="住房类型" prop="housingType">
          <el-select v-model="applyForm.housingType" placeholder="请选择住房类型" style="width: 100%">
            <el-option label="独栋别墅" value="house" />
            <el-option label="公寓" value="apartment" />
            <el-option label="合租" value="shared" />
            <el-option label="其他" value="other" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button round @click="showApplyDialog = false">取消</el-button>
        <el-button type="primary" round :loading="applyLoading" @click="handleApply">
          {{ applyLoading ? '提交中...' : '提交申请' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getPetDetail } from '../api/pet'
import { applyAdoption } from '../api/adoption'
import { useUserStore } from '../store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const pet = ref(null)
const loading = ref(false)
const showApplyDialog = ref(false)
const applyLoading = ref(false)
const applyFormRef = ref(null)

const statusMap = { available: '可领养', pending: '审核中', adopted: '已领养' }
const sizeMap = { small: '小型', medium: '中型', large: '大型' }

const applyForm = ref({ reason: '', experience: '', housingType: '' })
const applyRules = {
  reason: [{ required: true, message: '请填写领养理由', trigger: 'blur' }],
  housingType: [{ required: true, message: '请选择住房类型', trigger: 'change' }]
}

const formatAge = (m) => {
  if (m < 12) return `${m}个月`
  const y = Math.floor(m / 12), r = m % 12
  return r > 0 ? `${y}岁${r}月` : `${y}岁`
}

import placeholderImg from '../assets/pet-placeholder.svg'

const onImgError = (e) => {
  e.target.src = placeholderImg
}

// 监听表单变化，自动保存
watch(applyForm, () => {
  if (showApplyDialog.value) {
    saveApplyForm()
  }
}, { deep: true })

const openApplyDialog = () => {
  if (!userStore.isLoggedIn) {
    ElMessage.warning('请先登录后再提交领养申请')
    router.push({ path: '/login', query: { redirect: route.fullPath } })
    return
  }
  // 打开弹窗时恢复表单数据
  restoreApplyForm()
  showApplyDialog.value = true
}

// 监听弹窗关闭，清除表单数据
watch(showApplyDialog, (newVal) => {
  if (!newVal) {
    // 重置表单
    applyForm.value = { reason: '', experience: '', housingType: '' }
    clearApplyForm()
  }
})

// 保存表单数据到localStorage
const saveApplyForm = () => {
  localStorage.setItem(`apply_form_${route.params.id}`, JSON.stringify(applyForm.value))
}

// 从localStorage恢复表单数据
const restoreApplyForm = () => {
  const saved = localStorage.getItem(`apply_form_${route.params.id}`)
  if (saved) {
    try {
      applyForm.value = JSON.parse(saved)
      return true
    } catch (e) {
      console.error('恢复表单数据失败', e)
    }
  }
  return false
}

// 清除保存的表单数据
const clearApplyForm = () => {
  localStorage.removeItem(`apply_form_${route.params.id}`)
}

const handleApply = async () => {
  const valid = await applyFormRef.value?.validate().catch(() => false)
  if (!valid) return
  applyLoading.value = true
  try {
    await applyAdoption({ petId: pet.value.id, ...applyForm.value })
    ElMessage({ type: 'success', message: '🎉 领养申请提交成功，请耐心等待审核', duration: 3000 })
    showApplyDialog.value = false
    clearApplyForm() // 提交成功后清除表单缓存
    router.push('/applications')
  } finally {
    applyLoading.value = false
  }
}

onMounted(async () => {
  loading.value = true
  try {
    const res = await getPetDetail(route.params.id)
    pet.value = res.data
    // 如果有保存的表单数据，自动打开申请弹窗
    if (restoreApplyForm() && userStore.isLoggedIn) {
      showApplyDialog.value = true
    }
  } finally {
    loading.value = false
  }
})
</script>

<style lang="scss" scoped>
.back-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  background: none;
  border: none;
  font-family: inherit;
  font-size: 14px;
  font-weight: 600;
  color: var(--text-muted);
  cursor: pointer;
  padding: 8px 16px;
  border-radius: var(--radius-full);
  transition: all 0.2s;
  &:hover {
    color: var(--primary);
    background: var(--primary-bg);
  }
}

.detail-layout {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 36px;
  align-items: start;
  margin-top: 8px;
}

.detail-image {
  position: relative;
  border-radius: var(--radius-lg);
  overflow: hidden;
  box-shadow: var(--shadow-lg);
  img {
    width: 100%;
    height: 500px;
    object-fit: cover;
    display: block;
    transition: transform 6s var(--ease-smooth);
  }
  &:hover img { transform: scale(1.03); }
}

.status-pill {
  position: absolute;
  top: 16px; left: 16px;
  padding: 6px 18px;
  border-radius: var(--radius-full);
  font-size: 13px;
  font-weight: 700;
  backdrop-filter: blur(12px);
  &.available { background: rgba(46, 196, 182, 0.9); color: white; }
  &.pending { background: rgba(245, 158, 11, 0.9); color: white; }
  &.adopted { background: rgba(107, 114, 128, 0.9); color: white; }
}

.info-top {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 4px;
  h1 { font-size: 34px; font-weight: 800; }
}

.info-breed {
  font-size: 16px;
  color: var(--text-muted);
  margin-bottom: 24px;
}

.info-metrics {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 28px;
}

.metric {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  padding: 16px;
  background: var(--bg-section);
  border-radius: var(--radius-sm);
  transition: all 0.25s var(--ease-out);
  &:hover {
    background: var(--bg-hover);
    transform: translateY(-2px);
  }
}

.metric-icon { font-size: 24px; }
.metric-label { display: block; font-size: 11px; color: var(--text-muted); font-weight: 600; text-transform: uppercase; letter-spacing: 0.5px; }
.metric-value { display: block; font-size: 14px; font-weight: 700; color: var(--text-primary); margin-top: 2px; white-space: nowrap; }

.info-block {
  margin-bottom: 20px;
  h3 {
    font-size: 15px;
    font-weight: 700;
    margin-bottom: 8px;
    color: var(--text-primary);
  }
  p {
    font-size: 15px;
    color: var(--text-secondary);
    line-height: 1.8;
  }
}

.detail-cta {
  margin-top: 32px;
}

.adopt-btn {
  padding: 14px 44px !important;
  font-size: 16px !important;
  font-weight: 700 !important;
  box-shadow: 0 4px 20px rgba(255, 107, 53, 0.3) !important;
  transition: all 0.3s var(--ease-out) !important;
  &:hover {
    box-shadow: 0 8px 32px rgba(255, 107, 53, 0.4) !important;
    transform: translateY(-2px);
  }
}

/* Apply Dialog */
.apply-pet-preview {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 14px;
  background: var(--bg-section);
  border-radius: var(--radius-sm);
  margin-bottom: 20px;
  img {
    width: 56px;
    height: 56px;
    border-radius: var(--radius-sm);
    object-fit: cover;
  }
  strong {
    display: block;
    font-size: 15px;
    font-weight: 700;
  }
  span {
    font-size: 13px;
    color: var(--text-muted);
  }
}

@media (max-width: 768px) {
  .detail-layout { grid-template-columns: 1fr; }
  .detail-image img { height: 300px; }
  .info-metrics { grid-template-columns: 1fr; }
}
</style>
