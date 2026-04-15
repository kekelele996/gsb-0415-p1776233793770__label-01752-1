<template>
  <div class="applications-page">
    <div class="page-header animate-in">
      <h1>📋 我的申请</h1>
      <p>查看和管理你的领养申请记录</p>
    </div>

    <!-- Stats -->
    <div class="app-stats animate-in animate-delay-1" v-if="applications.length > 0">
      <div class="stat-chip">
        <span class="stat-dot pending"></span>
        待审核 <em>{{ countByStatus('pending') }}</em>
      </div>
      <div class="stat-chip">
        <span class="stat-dot approved"></span>
        已通过 <em>{{ countByStatus('approved') }}</em>
      </div>
      <div class="stat-chip">
        <span class="stat-dot rejected"></span>
        已拒绝 <em>{{ countByStatus('rejected') }}</em>
      </div>
    </div>

    <div class="app-list" v-loading="loading" element-loading-text="正在加载申请记录...">
      <div
        v-for="(app, idx) in applications"
        :key="app.id"
        class="app-card animate-in"
        :class="`animate-delay-${(idx % 6) + 1}`"
      >
        <div class="app-card-img">
          <img :src="app.petImageUrl" :alt="app.petName" @error="onImgError" />
          <div class="app-status-badge" :class="app.status">
            {{ statusMap[app.status] }}
          </div>
        </div>
        <div class="app-card-body">
          <div class="app-card-header">
            <div>
              <h3>{{ app.petName }}</h3>
              <span class="app-breed">{{ app.petBreed }}</span>
            </div>
          </div>
          <div class="app-card-details">
            <div class="detail-row">
              <span class="detail-label">领养理由</span>
              <span class="detail-value">{{ app.reason }}</span>
            </div>
            <div class="detail-row">
              <span class="detail-label">住房类型</span>
              <span class="detail-value">{{ housingMap[app.housingType] || app.housingType }}</span>
            </div>
            <div class="detail-row">
              <span class="detail-label">申请时间</span>
              <span class="detail-value">{{ formatDateTime(app.createTime) }}</span>
            </div>
            <div class="detail-row reject" v-if="app.rejectReason">
              <span class="detail-label">拒绝原因</span>
              <span class="detail-value reject-text">{{ app.rejectReason }}</span>
            </div>
          </div>
          <div class="app-card-footer" v-if="app.status === 'pending'">
            <button class="text-action danger" @click="handleCancel(app)">取消申请</button>
          </div>
        </div>
      </div>

      <el-empty v-if="!loading && applications.length === 0" description="暂无申请记录，去看看可爱的宠物吧">
        <router-link to="/pets">
          <el-button type="primary" round>浏览宠物</el-button>
        </router-link>
      </el-empty>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMyApplications, cancelApplication } from '../api/adoption'

const applications = ref([])
const loading = ref(false)

const statusMap = { pending: '待审核', approved: '已通过', rejected: '已拒绝', cancelled: '已取消' }
const housingMap = { house: '独栋别墅', apartment: '公寓', shared: '合租', other: '其他' }

import placeholderImg from '../assets/pet-placeholder.svg'

const onImgError = (e) => {
  e.target.src = placeholderImg
}

const formatDateTime = (dateStr) => {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  const year = d.getFullYear()
  const month = d.getMonth() + 1
  const day = d.getDate()
  const hour = String(d.getHours()).padStart(2, '0')
  const minute = String(d.getMinutes()).padStart(2, '0')
  return `${year}年${month}月${day}日 ${hour}:${minute}`
}

const countByStatus = (status) => {
  return applications.value.filter(a => a.status === status).length
}

const handleCancel = (app) => {
  ElMessageBox.confirm(
    `确定要取消对「${app.petName}」的领养申请吗？取消后该宠物将重新开放领养。`,
    '取消申请确认',
    {
      confirmButtonText: '确定取消',
      cancelButtonText: '再想想',
      type: 'warning',
      customClass: 'custom-msgbox'
    }
  ).then(async () => {
    try {
      await cancelApplication(app.id)
      ElMessage({ type: 'success', message: '申请已取消', duration: 2000 })
      fetchApplications()
    } catch {}
  }).catch(() => {})
}

const fetchApplications = async () => {
  loading.value = true
  try {
    const res = await getMyApplications()
    applications.value = res.data
  } finally {
    loading.value = false
  }
}

onMounted(fetchApplications)
</script>

<style lang="scss" scoped>
.page-header {
  margin-bottom: 20px;
  h1 { font-size: 28px; font-weight: 800; margin-bottom: 6px; }
  p { color: var(--text-muted); font-size: 15px; }
}

.app-stats {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}

.stat-chip {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 16px;
  background: var(--bg-card);
  border: 1px solid var(--border-light);
  border-radius: var(--radius-full);
  font-size: 13px;
  font-weight: 600;
  color: var(--text-secondary);
  em {
    font-style: normal;
    font-weight: 800;
    color: var(--text-primary);
  }
}

.stat-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  &.pending { background: #F59E0B; }
  &.approved { background: var(--accent); }
  &.rejected { background: #EF4444; }
}

.app-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
  min-height: 200px;
}

.app-card {
  display: flex;
  background: var(--bg-card);
  border-radius: var(--radius-md);
  overflow: hidden;
  border: 1px solid var(--border-light);
  transition: all 0.3s var(--ease-out);
  &:hover {
    box-shadow: var(--shadow-md);
    border-color: transparent;
  }
}

.app-card-img {
  width: 200px;
  min-height: 180px;
  flex-shrink: 0;
  position: relative;
  overflow: hidden;
  img {
    width: 100%; height: 100%; object-fit: cover;
    transition: transform 0.5s var(--ease-out);
  }
  .app-card:hover & img { transform: scale(1.05); }
}

.app-status-badge {
  position: absolute;
  top: 10px; left: 10px;
  padding: 4px 12px;
  border-radius: var(--radius-full);
  font-size: 12px;
  font-weight: 700;
  backdrop-filter: blur(8px);
  &.pending { background: rgba(245, 158, 11, 0.9); color: white; }
  &.approved { background: rgba(46, 196, 182, 0.9); color: white; }
  &.rejected { background: rgba(239, 68, 68, 0.9); color: white; }
  &.cancelled { background: rgba(107, 114, 128, 0.9); color: white; }
}

.app-card-body {
  flex: 1;
  padding: 20px 24px;
  display: flex;
  flex-direction: column;
}

.app-card-header {
  margin-bottom: 14px;
  h3 { font-size: 18px; font-weight: 700; margin-bottom: 2px; }
  .app-breed { font-size: 13px; color: var(--text-muted); }
}

.app-card-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
  flex: 1;
}

.detail-row {
  display: flex;
  gap: 12px;
  font-size: 14px;
  line-height: 1.5;
}

.detail-label {
  flex-shrink: 0;
  width: 70px;
  color: var(--text-muted);
  font-weight: 600;
  font-size: 13px;
}

.detail-value {
  color: var(--text-secondary);
  font-size: 13px;
}

.reject-text {
  color: #EF4444;
  font-weight: 600;
}

.app-card-footer {
  margin-top: 14px;
  display: flex;
  justify-content: flex-end;
  border-top: 1px solid var(--border-light);
  padding-top: 12px;
}

/* 纯文字操作按钮 - 无任何特效 */
.text-action {
  background: none;
  border: none;
  font-family: inherit;
  font-size: 13px;
  font-weight: 600;
  cursor: pointer;
  padding: 0;
  color: var(--text-muted);
  &.danger { color: #EF4444; }
}

@media (max-width: 768px) {
  .app-card { flex-direction: column; }
  .app-card-img { width: 100%; height: 180px; }
  .app-stats { flex-wrap: wrap; }
}
</style>
