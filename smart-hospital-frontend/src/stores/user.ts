import { defineStore } from 'pinia'
import type { IUserInfo } from './types/user.type'
import router from '@/router'
import { hospitalAuthApi } from '@/api/hospital'

export const useUserStore = defineStore('user', {
  state: () => {
    return {
      userInfo: {} as IUserInfo
    }
  },
  getters: {},
  actions: {
    // 获取用户数据
    async getUserData() {
      try {
        const res = await hospitalAuthApi.getCurrentUser()
        if (res.code === 0) {
          this.userInfo = res.data as IUserInfo
          return true
        }
      } catch (error) {
        this.userInfo = {} as IUserInfo
      }
      return false
    },

    // 退出登录
    async logOut() {
      const res = await hospitalAuthApi.logout()
      if (res.code === 0) {
        this.userInfo = {} as IUserInfo
        router.push({
          path: '/login'
        })
      }
    },

    clearUser() {
      this.userInfo = {} as IUserInfo
    }
  }
})
