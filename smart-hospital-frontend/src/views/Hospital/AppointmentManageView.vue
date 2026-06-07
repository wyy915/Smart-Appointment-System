<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Appointment Center</p>
                <h2>预约挂号</h2>
            </div>
            <el-button type="primary" @click="openCreateDialog">新增预约</el-button>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-row appointment-filter">
                <el-select v-model="query.patientId" placeholder="患者" clearable>
                    <el-option v-for="item in patientOptions" :key="item.id" :label="patientLabel(item)" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.departmentId" placeholder="科室" clearable>
                    <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.status" placeholder="状态" clearable>
                    <el-option label="待支付" :value="1" />
                    <el-option label="待就诊" :value="2" />
                    <el-option label="已完成" :value="3" />
                    <el-option label="已取消" :value="4" />
                </el-select>
                <el-date-picker v-model="query.beginAppointmentDate" type="date" placeholder="开始日期" value-format="YYYY-MM-DD" />
                <el-date-picker v-model="query.endAppointmentDate" type="date" placeholder="结束日期" value-format="YYYY-MM-DD" />
                <el-button type="primary" @click="fetchAppointments">查询</el-button>
            </div>
        </el-card>

        <el-card shadow="never">
            <el-table :data="tableData">
                <el-table-column prop="appointmentNo" label="预约单号" min-width="180" />
                <el-table-column label="患者" min-width="160">
                    <template #default="{ row }">{{ patientName(row.patientId) }}</template>
                </el-table-column>
                <el-table-column label="科室" min-width="140">
                    <template #default="{ row }">{{ departmentName(row.departmentId) }}</template>
                </el-table-column>
                <el-table-column label="医生" min-width="160">
                    <template #default="{ row }">{{ doctorName(row.doctorId) }}</template>
                </el-table-column>
                <el-table-column prop="appointmentDate" label="预约日期" min-width="120" />
                <el-table-column prop="timeSlot" label="时段" min-width="100">
                    <template #default="{ row }">{{ timeSlotLabel(row.timeSlot) }}</template>
                </el-table-column>
                <el-table-column prop="queueNo" label="排队号" min-width="100" />
                <el-table-column prop="registrationFee" label="挂号费" min-width="100" />
                <el-table-column prop="status" label="状态" min-width="120">
                    <template #default="{ row }">
                        <el-tag :type="statusType(row.status)">{{ statusLabel(row.status) }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" min-width="160" fixed="right">
                    <template #default="{ row }">
                        <el-button v-if="row.status === 1" link type="primary" @click="goToBilling(row)">去收费</el-button>
                        <el-button v-if="row.status === 2" link type="success" @click="goToMedicalRecord(row)">写病历</el-button>
                        <el-button link type="danger" :disabled="![1,2].includes(row.status || 0)" @click="cancelAppointment(row)">取消预约</el-button>
                    </template>
                </el-table-column>
            </el-table>
            <div class="pager">
                <el-pagination
                    v-model:current-page="query.pageNo"
                    v-model:page-size="query.pageSize"
                    layout="total, prev, pager, next"
                    :total="total"
                    @current-change="fetchAppointments"
                />
            </div>
        </el-card>

        <el-dialog v-model="dialogVisible" title="新增预约" width="620px">
            <el-form :model="form" label-width="100px">
                <el-form-item label="患者">
                    <el-select v-model="form.patientId" style="width: 100%">
                        <el-option v-for="item in patientOptions" :key="item.id" :label="patientLabel(item)" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="科室">
                    <el-select v-model="form.departmentId" style="width: 100%" @change="handleDepartmentAndDateChange">
                        <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="预约日期">
                    <el-date-picker v-model="scheduleDate" type="date" style="width: 100%" value-format="YYYY-MM-DD" @change="handleDepartmentAndDateChange" />
                </el-form-item>
                <el-form-item label="可选排班">
                    <el-select v-model="form.scheduleId" style="width: 100%">
                        <el-option v-for="item in availableSchedules" :key="item.id" :label="scheduleLabel(item)" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="症状描述">
                    <el-input v-model="form.symptomDesc" type="textarea" :rows="3" />
                </el-form-item>
                <el-form-item label="备注">
                    <el-input v-model="form.remark" type="textarea" :rows="2" />
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" @click="submit">提交预约</el-button>
            </template>
        </el-dialog>
    </section>
</template>

<script setup lang="ts">
    import { onMounted, reactive, ref } from 'vue';
    import { ElMessage, ElMessageBox } from 'element-plus';
    import router from '@/router';
    import { hospitalAdminApi, type IAppointment, type IDepartment, type IDoctor, type IDoctorSchedule, type IPatient } from '@/api/hospital';

    const query = reactive({
        patientId: undefined as number | undefined,
        departmentId: undefined as number | undefined,
        status: undefined as number | undefined,
        beginAppointmentDate: '',
        endAppointmentDate: '',
        pageNo: 1,
        pageSize: 10
    });

    const tableData = ref<IAppointment[]>([]);
    const total = ref(0);
    const dialogVisible = ref(false);
    const departmentOptions = ref<IDepartment[]>([]);
    const doctorOptions = ref<IDoctor[]>([]);
    const patientOptions = ref<IPatient[]>([]);
    const availableSchedules = ref<IDoctorSchedule[]>([]);
    const scheduleDate = ref('');
    const form = reactive({
        patientId: undefined as number | undefined,
        departmentId: undefined as number | undefined,
        scheduleId: undefined as number | undefined,
        symptomDesc: '',
        remark: ''
    });

    const loadBaseData = async () => {
        const [departmentRes, doctorRes, patientRes] = await Promise.all([
            hospitalAdminApi.getEnabledDepartments(),
            hospitalAdminApi.getDoctors({ pageNo: 1, pageSize: 200 }),
            hospitalAdminApi.getPatients({ pageNo: 1, pageSize: 200 })
        ]);
        if (departmentRes.code === 0) {
            departmentOptions.value = departmentRes.data;
        }
        if (doctorRes.code === 0) {
            doctorOptions.value = doctorRes.data.result;
        }
        if (patientRes.code === 0) {
            patientOptions.value = patientRes.data.result;
        }
    };

    const fetchAppointments = async () => {
        const res = await hospitalAdminApi.getAppointments(query);
        if (res.code === 0) {
            tableData.value = res.data.result;
            total.value = res.data.totalSize;
        }
    };

    const openCreateDialog = () => {
        Object.assign(form, {
            patientId: undefined,
            departmentId: undefined,
            scheduleId: undefined,
            symptomDesc: '',
            remark: ''
        });
        scheduleDate.value = '';
        availableSchedules.value = [];
        dialogVisible.value = true;
    };

    const handleDepartmentAndDateChange = async () => {
        form.scheduleId = undefined;
        if (!form.departmentId || !scheduleDate.value) {
            availableSchedules.value = [];
            return;
        }
        const res = await hospitalAdminApi.getAvailableSchedules(form.departmentId, scheduleDate.value);
        if (res.code === 0) {
            availableSchedules.value = res.data;
        }
    };

    const submit = async () => {
        const res = await hospitalAdminApi.createAppointment({
            patientId: form.patientId,
            scheduleId: form.scheduleId,
            symptomDesc: form.symptomDesc,
            remark: form.remark
        });
        if (res.code === 0) {
            ElMessage.success('预约创建成功');
            dialogVisible.value = false;
            fetchAppointments();
        }
    };

    const cancelAppointment = async (row: IAppointment) => {
        await ElMessageBox.confirm(`确认取消预约单「${row.appointmentNo}」吗？`, '提示', { type: 'warning' });
        const res = await hospitalAdminApi.cancelAppointment(row.id!, '前端取消预约');
        if (res.code === 0) {
            ElMessage.success('预约已取消');
            fetchAppointments();
        }
    };

    const goToBilling = (row: IAppointment) => {
        router.push({
            path: '/billing',
            query: {
                appointmentId: row.id
            }
        });
    };

    const goToMedicalRecord = (row: IAppointment) => {
        router.push({
            path: '/record',
            query: {
                appointmentId: row.id
            }
        });
    };

    const departmentName = (departmentId?: number) => departmentOptions.value.find(item => item.id === departmentId)?.deptName || '-';
    const patientName = (patientId?: number) => patientOptions.value.find(item => item.id === patientId)?.patientName || '-';
    const patientLabel = (patient: IPatient) => `${patient.patientName} / ${patient.patientNo}`;
    const doctorName = (doctorId?: number) => doctorOptions.value.find(item => item.id === doctorId)?.doctorCode || '-';
    const timeSlotLabel = (value?: number) => value === 1 ? '上午' : value === 2 ? '下午' : value === 3 ? '晚上' : '-';
    const scheduleLabel = (schedule: IDoctorSchedule) => `${doctorName(schedule.doctorId)} / ${timeSlotLabel(schedule.timeSlot)} / 余号 ${(schedule.sourceTotal || 0) - (schedule.sourceUsed || 0)}`;
    const statusLabel = (value?: number) => value === 1 ? '待支付' : value === 2 ? '待就诊' : value === 3 ? '已完成' : value === 4 ? '已取消' : '-';
    const statusType = (value?: number) => value === 1 ? 'warning' : value === 2 ? 'success' : value === 3 ? 'info' : value === 4 ? 'danger' : 'info';

    onMounted(async () => {
        await loadBaseData();
        await fetchAppointments();
    });
</script>

<style lang="scss" scoped>
.hospital-manage-page {
    display: flex;
    flex-direction: column;
    gap: 20px;
    .page-head {
        display: flex;
        justify-content: space-between;
        align-items: flex-end;
        .eyebrow {
            margin: 0 0 8px;
            color: #6a7e77;
            letter-spacing: 0.12em;
            text-transform: uppercase;
            font-size: 12px;
        }
        h2 {
            margin: 0;
            font-size: 30px;
            color: #1a342f;
        }
    }
    .filter-row {
        display: grid;
        gap: 16px;
    }
    .appointment-filter {
        grid-template-columns: 1.2fr 1fr 0.8fr 1fr 1fr auto;
    }
    .pager {
        display: flex;
        justify-content: flex-end;
        margin-top: 20px;
    }
}
</style>
