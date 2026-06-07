import axios from 'axios'

export interface IPageResult<T> {
  totalSize: number
  pageSize: number
  pageNumber: number
  result: T[]
}

export interface ICommonResponse<T> {
  success: boolean
  code: number
  msg: string
  data: T
}

export interface IDepartment {
  id?: number
  deptCode: string
  deptName: string
  deptType?: number
  phone?: string
  location?: string
  description?: string
  status?: number
  sortNum?: number
  createTime?: string
  updateTime?: string
}

export interface IDoctor {
  id?: number
  userId?: number
  departmentId?: number
  doctorCode: string
  gender?: number
  title: string
  specialty?: string
  introduction?: string
  outpatientStatus?: number
  status?: number
  createTime?: string
  updateTime?: string
}

export interface IPatient {
  id?: number
  userId?: number
  patientNo: string
  patientName: string
  gender?: number
  birthDate?: string
  idCard?: string
  phone?: string
  address?: string
  bloodType?: string
  emergencyContact?: string
  emergencyPhone?: string
  allergyHistory?: string
  status?: number
  createTime?: string
  updateTime?: string
}

export interface IDoctorSchedule {
  id?: number
  doctorId?: number
  departmentId?: number
  scheduleDate?: string
  timeSlot?: number
  startTime?: string
  endTime?: string
  sourceTotal?: number
  sourceUsed?: number
  registrationFee?: number
  status?: number
  remark?: string
  createTime?: string
  updateTime?: string
}

export interface IAppointment {
  id?: number
  appointmentNo?: string
  patientId?: number
  scheduleId?: number
  doctorId?: number
  departmentId?: number
  appointmentDate?: string
  timeSlot?: number
  queueNo?: number
  registrationFee?: number
  status?: number
  symptomDesc?: string
  cancelReason?: string
  orderTime?: string
  payTime?: string
  visitTime?: string
  finishTime?: string
  remark?: string
}

export interface IMedicalRecord {
  id?: number
  recordNo?: string
  appointmentId?: number
  patientId?: number
  doctorId?: number
  departmentId?: number
  chiefComplaint?: string
  presentIllness?: string
  pastHistory?: string
  allergyHistory?: string
  physicalExam?: string
  preliminaryDiagnosis?: string
  treatmentAdvice?: string
  visitTime?: string
  status?: number
}

export interface IDailyAppointmentStat {
  statDate: string
  totalAppointmentCount: number
  pendingPaymentCount: number
  waitingVisitCount: number
  completedCount: number
  cancelledCount: number
}

export interface IDepartmentRevenueStat {
  statDate: string
  departmentId: number
  deptName: string
  paidOrderCount: number
  totalPaidAmount: number
}

export interface IDoctorVisitStat {
  statDate: string
  doctorId: number
  doctorName: string
  deptName: string
  visitCount: number
}

const BASE = '/hospital/api'

export const hospitalAdminApi = {
  getDepartments(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IDepartment>>>(`${BASE}/department/list`, { params }).then(res => res.data)
  },
  getEnabledDepartments() {
    return axios.get<ICommonResponse<IDepartment[]>>(`${BASE}/department/enabled`).then(res => res.data)
  },
  createDepartment(payload: IDepartment) {
    return axios.post<ICommonResponse<IDepartment>>(`${BASE}/department/create`, payload).then(res => res.data)
  },
  updateDepartment(payload: IDepartment) {
    return axios.post<ICommonResponse<IDepartment>>(`${BASE}/department/update`, payload).then(res => res.data)
  },
  disableDepartment(id: number) {
    return axios.post<ICommonResponse<boolean>>(`${BASE}/department/disable`, null, { params: { id } }).then(res => res.data)
  },

  getDoctors(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IDoctor>>>(`${BASE}/doctor/list`, { params }).then(res => res.data)
  },
  getDoctorsByDepartment(departmentId: number) {
    return axios.get<ICommonResponse<IDoctor[]>>(`${BASE}/doctor/by-department`, { params: { departmentId } }).then(res => res.data)
  },
  createDoctor(payload: IDoctor) {
    return axios.post<ICommonResponse<IDoctor>>(`${BASE}/doctor/create`, payload).then(res => res.data)
  },
  updateDoctor(payload: IDoctor) {
    return axios.post<ICommonResponse<IDoctor>>(`${BASE}/doctor/update`, payload).then(res => res.data)
  },
  disableDoctor(id: number) {
    return axios.post<ICommonResponse<boolean>>(`${BASE}/doctor/disable`, null, { params: { id } }).then(res => res.data)
  },

  getPatients(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IPatient>>>(`${BASE}/patient/list`, { params }).then(res => res.data)
  },
  createPatient(payload: IPatient) {
    return axios.post<ICommonResponse<IPatient>>(`${BASE}/patient/create`, payload).then(res => res.data)
  },
  updatePatient(payload: IPatient) {
    return axios.post<ICommonResponse<IPatient>>(`${BASE}/patient/update`, payload).then(res => res.data)
  },

  getSchedules(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IDoctorSchedule>>>(`${BASE}/schedule/list`, { params }).then(res => res.data)
  },
  getAvailableSchedules(departmentId: number, scheduleDate: string) {
    return axios.get<ICommonResponse<IDoctorSchedule[]>>(`${BASE}/schedule/available`, {
      params: { departmentId, scheduleDate }
    }).then(res => res.data)
  },
  createSchedule(payload: IDoctorSchedule) {
    return axios.post<ICommonResponse<IDoctorSchedule>>(`${BASE}/schedule/create`, payload).then(res => res.data)
  },
  updateSchedule(payload: IDoctorSchedule) {
    return axios.post<ICommonResponse<IDoctorSchedule>>(`${BASE}/schedule/update`, payload).then(res => res.data)
  },
  closeSchedule(id: number) {
    return axios.post<ICommonResponse<boolean>>(`${BASE}/schedule/close`, null, { params: { id } }).then(res => res.data)
  },

  getAppointments(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IAppointment>>>(`${BASE}/appointment/list`, { params }).then(res => res.data)
  },
  createAppointment(payload: Pick<IAppointment, 'patientId' | 'scheduleId' | 'symptomDesc' | 'remark'>) {
    return axios.post<ICommonResponse<IAppointment>>(`${BASE}/appointment/create`, payload).then(res => res.data)
  },
  cancelAppointment(appointmentId: number, cancelReason: string) {
    return axios.post<ICommonResponse<boolean>>(`${BASE}/appointment/cancel`, {
      appointmentId,
      cancelReason
    }).then(res => res.data)
  },

  createRegistrationOrder(appointmentId: number) {
    return axios.post<ICommonResponse<IChargeOrder>>(`${BASE}/billing/create-registration-order`, null, {
      params: { appointmentId }
    }).then(res => res.data)
  },
  getChargeOrders(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IChargeOrder>>>(`${BASE}/billing/order-list`, { params }).then(res => res.data)
  },
  payChargeOrder(payload: IPaymentReq) {
    return axios.post<ICommonResponse<IPaymentRecord>>(`${BASE}/billing/pay`, payload).then(res => res.data)
  },
  getPaymentRecords(params: Record<string, any>) {
    return axios.get<ICommonResponse<IPageResult<IPaymentRecord>>>(`${BASE}/billing/payment-list`, { params }).then(res => res.data)
  },

  createMedicalRecord(payload: IMedicalRecord) {
    return axios.post<ICommonResponse<IMedicalRecord>>(`${BASE}/record/create`, payload).then(res => res.data)
  },
  updateMedicalRecord(payload: IMedicalRecord) {
    return axios.post<ICommonResponse<IMedicalRecord>>(`${BASE}/record/update`, payload).then(res => res.data)
  },
  getMedicalRecords(params: Record<string, any>) {
    return axios.get<ICommonResponse<IMedicalRecord[]>>(`${BASE}/record/search`, { params }).then(res => res.data)
  },

  getDailyAppointmentStats(params: Record<string, any>) {
    return axios.get<ICommonResponse<IDailyAppointmentStat[]>>(`${BASE}/report/daily-appointment`, { params }).then(res => res.data)
  },
  getDepartmentRevenueStats(params: Record<string, any>) {
    return axios.get<ICommonResponse<IDepartmentRevenueStat[]>>(`${BASE}/report/department-revenue`, { params }).then(res => res.data)
  },
  getDoctorVisitStats(params: Record<string, any>) {
    return axios.get<ICommonResponse<IDoctorVisitStat[]>>(`${BASE}/report/doctor-visit`, { params }).then(res => res.data)
  }
}

export interface IChargeOrder {
  id?: number
  orderNo?: string
  appointmentId?: number
  patientId?: number
  doctorId?: number
  departmentId?: number
  chargeType?: number
  orderAmount?: number
  discountAmount?: number
  payableAmount?: number
  paidAmount?: number
  status?: number
  cashierUserId?: number
  payTime?: string
  remark?: string
}

export interface IPaymentReq {
  chargeOrderId: number
  payMethod: number
  cashierUserId?: number
  transactionNo?: string
  remark?: string
}

export interface IPaymentRecord {
  id?: number
  paymentNo?: string
  chargeOrderId?: number
  appointmentId?: number
  patientId?: number
  payMethod?: number
  payAmount?: number
  paymentStatus?: number
  transactionNo?: string
  cashierUserId?: number
  payTime?: string
  remark?: string
}
