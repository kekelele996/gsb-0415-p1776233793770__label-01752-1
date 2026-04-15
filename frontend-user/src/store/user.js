import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getUserInfo, logout as logoutApi } from '../api/user'

export const useUserStore = defineStore('user', () => {
  const user = ref(JSON.parse(localStorage.getItem('user') || 'null'))
  const isLoggedIn = ref(!!user.value)

  const setUser = (userData) => {
    user.value = userData
    isLoggedIn.value = !!userData
    if (userData) {
      localStorage.setItem('user', JSON.stringify(userData))
    } else {
      localStorage.removeItem('user')
    }
  }

  const fetchUser = async () => {
    try {
      const res = await getUserInfo()
      setUser(res.data)
    } catch {
      setUser(null)
    }
  }

  const logout = async () => {
    try {
      await logoutApi()
    } finally {
      setUser(null)
    }
  }

  return { user, isLoggedIn, setUser, fetchUser, logout }
})
