<template>
  <div class="pet-list-page">
    <div class="page-header animate-in">
      <div class="page-header-text">
        <h1>🐾 找到你的伙伴</h1>
        <p>浏览所有待领养的宠物，使用筛选条件找到最适合你的那一只</p>
      </div>
    </div>

    <!-- Filters -->
    <div class="filter-bar animate-in animate-delay-1">
      <div class="filter-row">
        <el-input
          v-model="filters.keyword"
          placeholder="搜索宠物名称、品种..."
          :prefix-icon="Search"
          clearable
          class="filter-search"
          @clear="handleSearch"
          @keyup.enter="handleSearch"
        />
        <el-select v-model="filters.breed" placeholder="全部品种" clearable @change="handleSearch">
          <el-option v-for="b in breeds" :key="b" :label="b" :value="b" />
        </el-select>
        <el-select v-model="filters.gender" placeholder="全部性别" clearable @change="handleSearch">
          <el-option label="公" value="male" />
          <el-option label="母" value="female" />
        </el-select>
        <el-select v-model="ageRange" placeholder="全部年龄" clearable @change="handleAgeChange">
          <el-option label="幼年（0-6月）" value="0-6" />
          <el-option label="青年（6-24月）" value="6-24" />
          <el-option label="成年（2-5岁）" value="24-60" />
          <el-option label="老年（5岁+）" value="60-999" />
        </el-select>
        <el-button type="primary" round @click="handleSearch" class="search-btn">
          <el-icon><Search /></el-icon> 搜索
        </el-button>
      </div>
    </div>

    <!-- Results -->
    <div class="results-bar animate-in animate-delay-2">
      <span>共找到 <em>{{ total }}</em> 只宠物</span>
    </div>

    <div class="pet-grid" v-loading="loading" element-loading-text="正在加载宠物数据...">
      <div
        v-for="(pet, idx) in pets"
        :key="pet.id"
        class="pet-card animate-in"
        :class="`animate-delay-${(idx % 8) + 1}`"
        @click="$router.push(`/pet/${pet.id}`)"
      >
        <div class="pet-card-img">
          <img :src="pet.imageUrl" :alt="pet.name" @error="onImgError" />
          <div class="pet-card-hover">
            <span>查看详情 →</span>
          </div>
          <div class="gender-badge" :class="pet.gender">
            {{ pet.gender === 'male' ? '♂' : '♀' }}
          </div>
        </div>
        <div class="pet-card-body">
          <div class="card-top">
            <h3>{{ pet.name }}</h3>
            <span class="breed-chip">{{ pet.breed }}</span>
          </div>
          <div class="card-tags">
            <span class="tag-item">{{ formatAge(pet.age) }}</span>
            <span class="tag-item green">{{ sizeLabel(pet.size) }}</span>
          </div>
          <p class="card-desc">{{ pet.personality }}</p>
        </div>
      </div>
    </div>

    <el-empty v-if="!loading && pets.length === 0" description="暂无符合条件的宠物，换个条件试试吧" />

    <div class="pagination-wrap" v-if="total > filters.size">
      <el-pagination
        v-model:current-page="filters.page"
        :page-size="filters.size"
        :total="total"
        layout="prev, pager, next, total"
        background
        @current-change="fetchPets"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Search } from '@element-plus/icons-vue'
import { getPetList, getBreeds } from '../api/pet'

const pets = ref([])
const breeds = ref([])
const total = ref(0)
const loading = ref(false)
const ageRange = ref('')

const filters = ref({ keyword: '', breed: '', gender: '', minAge: null, maxAge: null, page: 1, size: 12 })

const formatAge = (m) => {
  if (m < 12) return `${m}个月`
  const y = Math.floor(m / 12), r = m % 12
  return r > 0 ? `${y}岁${r}月` : `${y}岁`
}

const sizeLabel = (s) => ({ small: '小型', medium: '中型', large: '大型' }[s] || s)

import placeholderImg from '../assets/pet-placeholder.svg'

const onImgError = (e) => {
  e.target.src = placeholderImg
}

const handleAgeChange = (val) => {
  if (val) {
    const [min, max] = val.split('-').map(Number)
    filters.value.minAge = min
    filters.value.maxAge = max
  } else {
    filters.value.minAge = null
    filters.value.maxAge = null
  }
  handleSearch()
}

const handleSearch = () => {
  filters.value.page = 1
  fetchPets()
}

const fetchPets = async () => {
  loading.value = true
  try {
    const res = await getPetList(filters.value)
    pets.value = res.data.records
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

onMounted(async () => {
  const [, breedsRes] = await Promise.all([fetchPets(), getBreeds()])
  breeds.value = breedsRes.data
})
</script>

<style lang="scss" scoped>
.page-header {
  margin-bottom: 24px;
  h1 { font-size: 28px; font-weight: 800; margin-bottom: 6px; }
  p { color: var(--text-muted); font-size: 15px; }
}

.filter-bar {
  padding: 20px 24px;
  background: var(--bg-card);
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-xs);
  border: 1px solid var(--border-light);
  margin-bottom: 20px;
}

.filter-row {
  display: flex;
  gap: 12px;
  align-items: center;
  flex-wrap: wrap;
  .filter-search { width: 280px; }
  .el-select { width: 150px; }
}

.search-btn {
  font-weight: 700 !important;
  padding: 10px 24px !important;
}

.results-bar {
  margin-bottom: 16px;
  font-size: 14px;
  color: var(--text-muted);
  em {
    color: var(--primary);
    font-weight: 800;
    font-style: normal;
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
  border: 1px solid var(--border-light);
  cursor: pointer;
  transition: all 0.35s var(--ease-out);
  &:hover {
    transform: translateY(-6px);
    box-shadow: var(--shadow-lg);
    border-color: transparent;
    .pet-card-hover { opacity: 1; }
    .pet-card-img img { transform: scale(1.08); }
  }
}

.pet-card-img {
  position: relative;
  height: 200px;
  overflow: hidden;
  img {
    width: 100%; height: 100%; object-fit: cover;
    transition: transform 0.5s var(--ease-out);
  }
}

.pet-card-hover {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, transparent 50%, rgba(0,0,0,0.45) 100%);
  display: flex;
  align-items: flex-end;
  justify-content: center;
  padding-bottom: 14px;
  opacity: 0;
  transition: opacity 0.3s;
  span {
    color: white;
    font-size: 13px;
    font-weight: 700;
    padding: 5px 14px;
    background: rgba(255,255,255,0.18);
    backdrop-filter: blur(8px);
    border-radius: var(--radius-full);
  }
}

.gender-badge {
  position: absolute;
  top: 10px; right: 10px;
  width: 28px; height: 28px;
  border-radius: 50%;
  display: flex; align-items: center; justify-content: center;
  font-size: 13px; font-weight: 700;
  backdrop-filter: blur(8px);
  &.male { background: rgba(59, 130, 246, 0.85); color: white; }
  &.female { background: rgba(236, 72, 153, 0.85); color: white; }
}

.pet-card-body {
  padding: 14px 16px 16px;
}

.card-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
  h3 { font-size: 16px; font-weight: 700; }
}

.breed-chip {
  font-size: 11px;
  font-weight: 600;
  color: var(--text-muted);
  background: var(--bg-section);
  padding: 2px 8px;
  border-radius: var(--radius-full);
}

.card-tags {
  display: flex;
  gap: 6px;
  margin-bottom: 8px;
}

.tag-item {
  font-size: 11px;
  font-weight: 600;
  padding: 2px 8px;
  border-radius: var(--radius-full);
  background: var(--bg-section);
  color: var(--text-secondary);
  &.green { background: var(--accent-bg); color: #1a9e92; }
}

.card-desc {
  font-size: 13px;
  color: var(--text-muted);
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  line-height: 1.5;
}

.pagination-wrap {
  display: flex;
  justify-content: center;
  margin-top: 36px;
}

@media (max-width: 1024px) {
  .pet-grid { grid-template-columns: repeat(3, 1fr); }
}
@media (max-width: 768px) {
  .pet-grid { grid-template-columns: repeat(2, 1fr); }
  .filter-search { width: 100% !important; }
}
</style>
