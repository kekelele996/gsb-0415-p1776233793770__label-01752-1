import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '../store/user'

const routes = [
  {
    path: '/',
    component: () => import('../views/Layout.vue'),
    children: [
      { path: '', name: 'Home', component: () => import('../views/Home.vue') },
      { path: 'pets', name: 'PetList', component: () => import('../views/PetList.vue') },
      { path: 'pet/:id', name: 'PetDetail', component: () => import('../views/PetDetail.vue') },
      { path: 'profile', name: 'Profile', component: () => import('../views/Profile.vue'), meta: { auth: true } },
      { path: 'applications', name: 'Applications', component: () => import('../views/Applications.vue'), meta: { auth: true } },
      { path: 'guide', name: 'AdoptionGuide', component: () => import('../views/AdoptionGuide.vue') },
      { path: 'faq', name: 'FAQ', component: () => import('../views/FAQ.vue') },
      { path: 'about', name: 'About', component: () => import('../views/About.vue') },
      { path: 'feedback', name: 'Feedback', component: () => import('../views/Feedback.vue') }
    ]
  },
  { path: '/login', name: 'Login', component: () => import('../views/Login.vue') },
  { path: '/register', name: 'Register', component: () => import('../views/Register.vue') }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

router.beforeEach((to) => {
  if (to.meta.auth) {
    const store = useUserStore()
    if (!store.isLoggedIn) {
      return { path: '/login', query: { redirect: to.fullPath } }
    }
  }
})

export default router
