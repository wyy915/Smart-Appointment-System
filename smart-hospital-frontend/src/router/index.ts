import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '@/views/LoginView.vue'
import HospitalHomeView from '@/views/HospitalHomeView.vue'
import DepartmentManageView from '@/views/Hospital/DepartmentManageView.vue'
import DoctorManageView from '@/views/Hospital/DoctorManageView.vue'
import PatientManageView from '@/views/Hospital/PatientManageView.vue'
import ScheduleManageView from '@/views/Hospital/ScheduleManageView.vue'
import AppointmentManageView from '@/views/Hospital/AppointmentManageView.vue'
import BillingManageView from '@/views/Hospital/BillingManageView.vue'
import MedicalRecordManageView from '@/views/Hospital/MedicalRecordManageView.vue'
import ReportDashboardView from '@/views/Hospital/ReportDashboardView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'Home',
      redirect: '/hospital-home'
    },
    {
      path: '/hospital-home',
      name: 'HospitalHome',
      component: HospitalHomeView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/department',
      name: 'DepartmentManage',
      component: DepartmentManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/doctor',
      name: 'DoctorManage',
      component: DoctorManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/patient',
      name: 'PatientManage',
      component: PatientManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/schedule',
      name: 'ScheduleManage',
      component: ScheduleManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/appointment',
      name: 'AppointmentManage',
      component: AppointmentManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/billing',
      name: 'BillingManage',
      component: BillingManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/record',
      name: 'MedicalRecordManage',
      component: MedicalRecordManageView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/report',
      name: 'ReportDashboard',
      component: ReportDashboardView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: '/login',
      name: 'Login',
      component: LoginView
    }
  ]
})

export default router
