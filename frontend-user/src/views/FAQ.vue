<template>
  <div class="info-page">
    <div class="info-header">
      <h1>❓ 常见问题</h1>
      <p>以下是用户最常问到的问题，希望能帮到你</p>
    </div>

    <div class="faq-list">
      <el-collapse v-model="activeNames" accordion>
        <el-collapse-item v-for="(item, i) in faqs" :key="i" :name="i" :title="item.q">
          <p>{{ item.a }}</p>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const activeNames = ref(0)

const faqs = [
  { q: '领养宠物需要付费吗？', a: '不需要。本平台所有领养服务完全免费，我们不会向领养人收取任何费用。但领养后宠物的日常饲养、医疗等费用需要您自行承担。' },
  { q: '领养申请需要多久才能审核？', a: '一般情况下，我们会在 3-5 个工作日内完成审核。审核期间工作人员可能会通过电话与您联系，了解更多信息，请保持手机畅通。' },
  { q: '我可以同时申请领养多只宠物吗？', a: '可以提交多份申请，但我们建议您一次只领养一只，先适应后再考虑增加。如果您已有待审核的申请，新申请可能会受到影响。' },
  { q: '领养申请被拒绝了怎么办？', a: '申请被拒绝时会附带原因说明。您可以根据反馈改善条件后重新申请。常见拒绝原因包括：居住条件不适合、缺乏养宠经验等。' },
  { q: '领养后可以退还宠物吗？', a: '我们不鼓励退还行为，但如果确实因不可抗力无法继续饲养，请联系平台协助安排转领养，切勿随意遗弃。' },
  { q: '领养后需要做什么？', a: '领养后请按时为宠物接种疫苗、定期体检、科学喂养。平台会进行定期回访，了解宠物的生活状况。' },
  { q: '如何取消已提交的领养申请？', a: '登录后进入"我的申请"页面，找到待审核的申请，点击"取消申请"按钮即可。已通过或已拒绝的申请无法取消。' },
  { q: '我没有养宠经验，可以领养吗？', a: '当然可以！每个人都是从零开始的。我们建议您先了解目标宠物的品种特点和饲养要求，做好充分准备。在申请时如实填写即可。' },
  { q: '平台上的宠物来源是什么？', a: '平台上的宠物主要来自救助站、流浪动物收容所以及爱心人士的转交。所有宠物在上架前都经过健康检查和必要的医疗处理。' },
  { q: '如何修改个人信息？', a: '登录后点击右上角用户名进入个人中心，即可修改昵称、手机号、邮箱和地址等信息。' }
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
.faq-list {
  background: white;
  border-radius: var(--radius-lg);
  padding: 24px 32px;
  box-shadow: var(--shadow-sm);
  :deep(.el-collapse-item__header) {
    font-weight: 700;
    font-size: 15px;
    line-height: 1.5;
    padding: 16px 0;
  }
  :deep(.el-collapse-item__content) {
    color: var(--text-secondary);
    line-height: 1.7;
    font-size: 14px;
    padding-bottom: 16px;
  }
}
</style>
