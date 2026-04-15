<template>
  <div class="info-page">
    <div class="info-header">
      <h1>🏠 关于我们</h1>
      <p>爪印 · 让每一个生命都被温柔以待</p>
    </div>

    <div class="info-sections">
      <section class="info-card">
        <h2>我们的使命</h2>
        <p>爪印宠物领养平台致力于为流浪动物寻找温暖的家。我们相信，每一个小生命都值得被爱护，每一次领养都是一次生命的救赎。</p>
        <p>我们搭建这个平台，希望能够连接有爱心的领养人和需要家的毛孩子，让"领养代替购买"成为更多人的选择。</p>
      </section>

      <section class="info-card">
        <h2>我们的愿景</h2>
        <div class="vision-grid">
          <div class="vision-item" v-for="item in visions" :key="item.icon">
            <span class="vision-icon">{{ item.icon }}</span>
            <h3>{{ item.title }}</h3>
            <p>{{ item.desc }}</p>
          </div>
        </div>
      </section>

      <section class="info-card">
        <h2>平台数据</h2>
        <div class="stats-grid">
          <div class="stat-item" v-for="stat in stats" :key="stat.label">
            <div class="stat-num">{{ stat.value }}</div>
            <div class="stat-label">{{ stat.label }}</div>
          </div>
        </div>
      </section>

      <section class="info-card">
        <h2>联系方式</h2>
        <div class="contact-list">
          <p>📧 邮箱：contact@pawprint.example.com</p>
          <p>📞 电话：400-888-PAWS (7297)</p>
          <p>📍 地址：北京市朝阳区宠物友好大厦 12 层</p>
          <p>🕐 工作时间：周一至周五 9:00 - 18:00</p>
        </div>
      </section>
    </div>
  </div>
</template>

<script setup>
const visions = [
  { icon: '❤️', title: '领养代替购买', desc: '倡导负责任的宠物领养文化，减少商业繁殖' },
  { icon: '🏡', title: '每只都有家', desc: '让每一只流浪动物都能找到温暖的归宿' },
  { icon: '🤝', title: '社区互助', desc: '建立宠物爱好者社区，分享养宠经验与快乐' },
  { icon: '🌱', title: '科学养宠', desc: '推广科学饲养知识，提升宠物生活质量' }
]

const stats = [
  { value: '500+', label: '成功领养' },
  { value: '1200+', label: '注册用户' },
  { value: '50+', label: '合作救助站' },
  { value: '98%', label: '好评率' }
]
</script>

<style lang="scss" scoped>
.info-page {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px 0 60px;
}
.info-header {
  text-align: center;
  margin-bottom: 40px;
  h1 { font-size: 32px; font-weight: 800; margin-bottom: 12px; }
  p { color: var(--text-secondary); font-size: 15px; }
}
.info-card {
  background: white;
  border-radius: var(--radius-lg);
  padding: 32px;
  margin-bottom: 20px;
  box-shadow: var(--shadow-sm);
  h2 { font-size: 20px; font-weight: 700; margin-bottom: 20px; }
  p { color: var(--text-secondary); line-height: 1.7; margin-bottom: 8px; }
}
.vision-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}
.vision-item {
  padding: 20px;
  background: var(--bg-section);
  border-radius: var(--radius-md);
  .vision-icon { font-size: 28px; display: block; margin-bottom: 10px; }
  h3 { font-size: 15px; font-weight: 700; margin-bottom: 6px; }
  p { font-size: 13px; color: var(--text-muted); margin: 0; }
}
.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
  text-align: center;
}
.stat-item {
  padding: 20px;
  background: var(--bg-section);
  border-radius: var(--radius-md);
}
.stat-num {
  font-size: 28px;
  font-weight: 800;
  color: var(--primary);
  margin-bottom: 4px;
}
.stat-label {
  font-size: 13px;
  color: var(--text-muted);
}
.contact-list p {
  padding: 8px 0;
  font-size: 15px;
}
@media (max-width: 768px) {
  .vision-grid { grid-template-columns: 1fr; }
  .stats-grid { grid-template-columns: 1fr 1fr; }
}
</style>
