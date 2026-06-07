import axios from 'axios'

export interface ICommonResponse<T> {
  success: boolean
  code: number
  msg: string
  data: T
}

export interface IHospitalCurrentUser {
  id: number
  username: string
  realName: string
  phone?: string
  email?: string
  userType: number
  status: number
  lastLoginTime?: string
  roleCodes?: string[]
}

export interface ILoginReq {
  username: string
  password: string
}

export interface IChangePasswordReq {
  oldPassword: string
  newPassword: string
}

const hospitalAuthClient = axios.create({
  baseURL: '/hospital/api',
  withCredentials: true
})

export const hospitalAuthApi = {
  login(payload: ILoginReq) {
    return hospitalAuthClient.post<ICommonResponse<IHospitalCurrentUser>>('/auth/login', payload).then(res => res.data)
  },
  logout() {
    return hospitalAuthClient.post<ICommonResponse<boolean>>('/auth/logout').then(res => res.data)
  },
  getCurrentUser() {
    return hospitalAuthClient.get<ICommonResponse<IHospitalCurrentUser>>('/auth/current-user').then(res => res.data)
  },
  changePassword(payload: IChangePasswordReq) {
    return hospitalAuthClient.post<ICommonResponse<boolean>>('/auth/change-password', payload).then(res => res.data)
  }
}
