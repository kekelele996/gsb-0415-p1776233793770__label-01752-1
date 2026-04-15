<template>
  <div class="info-page">
    <div class="info-header">
      <h1>🐾 领养须知</h1>
      <p>在领养之前，请仔细阅读以下内容，确保您已做好准备迎接一位新的家庭成员</p>
    </div>

    <div class="info-sections">
      <section class="info-card">
        <h2>📋 领养条件</h2>
        <ul>
          <li>年满 18 周岁，具有完全民事行为能力</li>
          <li>有稳定的居住环境，允许饲养宠物</li>
          <li>有稳定的经济收入，能承担宠物日常开销</li>
          <li>家庭成员同意领养，无人对宠物毛发过敏</li>
          <li>承诺为宠物提供科学喂养、定期体检和疫苗接种</li>
        </ul>
      </section>

      <section class="info-card">
        <h2>📝 领养流程</h2>
        <div class="steps">
          <div class="step" v-for="(step, i) in steps" :key="i">
            <div class="step-num">{{ i + 1 }}</div>
            <div class="step-content">
              <h3>{{ step.title }}</h3>
              <p>{{ step.desc }}</p>
            </div>
          </div>
        </div>
      </section>

      <section class="info-card">
        <h2>⚠️ 注意事项</h2>
        <ul>
          <li>领养是一份长期承诺，宠物的平均寿命为 10-20 年</li>
          <li>请勿因一时冲动领养，弃养行为将被记录并影响后续领养资格</li>
          <li>领养后需配合平台进行定期回访</li>
          <li>如因特殊原因无法继续饲养，请联系平台协助转领养，切勿随意遗弃</li>
          <li>建议为宠物办理绝育手术，减少流浪动物数量</li>
        </ul>
      </section>

      <section class="info-card">
        <h2>💰 费用说明</h2>
        <p class="highlight-text">本平台领养完全免费，不收取任何费用。</p>
        <p>但领养后您需要承担以下日常费用：</p>
        <ul>
          <li>食物与饮水：优质猫粮/狗粮每月约 200-500 元</li>
          <li>医疗保健：年度体检、疫苗接种约 500-1000 元/年</li>
          <li>日用品：猫砂、玩具、牵引绳等约 100-300 元/月</li>
          <li>突发医疗：建议预留 2000-5000 元应急资金</li>
        </ul>
      </section>
    </div>
  </div>
</template>

<script setup>
const steps = [
  { title: '浏览宠物', desc: '在平台上浏览待领养宠物，了解它们的品种、性格和健康状况' },
  { title: '提交申请', desc: '选择心仪的宠物，填写领养申请表，包括领养理由、养宠经验和居住条件' },
  { title: '审核评估', desc: '工作人员将在 3-5 个工作日内审核您的申请，必要时会进行电话回访' },
  { title: '签署协议', desc: '审核通过后，签署领养协议，承诺善待宠物并配合后续回访' },
  { title: '接回家', desc: '完成所有手续后，您就可以将新的家庭成员接回家啦' }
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
  p { color: var(--text-secondary); font-size: 15px; line-height: 1.6; }
}
.info-card {
  background: white;
  border-radius: var(--radius-lg);
  padding: 32px;
  margin-bottom: 20px;
  box-shadow: var(--shadow-sm);
  h2 { font-size: 20px; font-weight: 700; margin-bottom: 20px; }
  ul {
    list-style: none;
    padding: 0;
    li {
      position: relative;
      padding: 8px 0 8px 24px;
      color: var(--text-secondary);
      line-height: 1.6;
      &::before {
        content: '✓';
        position: absolute;
        left: 0;
        color: var(--primary);
        font-weight: 700;
      }
    }
  }
  p { color: var(--text-secondary); line-height: 1.6; margin-bottom: 8px; }
}
.highlight-text {
  color: var(--primary) !important;
  font-weight: 700;
  font-size: 16px;
}
.steps {
  display: flex;
  flex-direction: column;
  gap: 16px;
}
.step {
  display: flex;
  gap: 16px;
  align-items: flex-start;
}
.step-num {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  background: var(--primary);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 800;
  font-size: 16px;
  flex-shrink: 0;
}
.step-content {
  h3 { font-size: 16px; font-weight: 700; margin-bottom: 4px; }
  p { color: var(--text-secondary); font-size: 14px; line-height: 1.5; }
}
</style>
