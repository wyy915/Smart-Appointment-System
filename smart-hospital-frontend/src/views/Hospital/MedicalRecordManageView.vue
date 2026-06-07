<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Medical Record Center</p>
                <h2>病历管理</h2>
            </div>
            <el-button type="primary" @click="openCreateDialog">新增病历</el-button>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-row record-filter">
                <el-select v-model="query.patientId" placeholder="患者" clearable>
                    <el-option v-for="item in patientOptions" :key="item.id" :label="patientLabel(item)" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.departmentId" placeholder="科室" clearable>
                    <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.doctorId" placeholder="医生" clearable>
                    <el-option v-for="item in doctorOptions" :key="item.id" :label="doctorLabel(item)" :value="item.id ?? 0" />
                </el-select>
                <el-input v-model="query.keywords" placeholder="搜索病历号 / 主诉 / 初步诊断" clearable />
                <el-button type="primary" @click="fetchRecords">查询</el-button>
            </div>
        </el-card>

        <el-card shadow="never">
            <el-table :data="records">
                <el-table-column prop="recordNo" label="病历编号" min-width="180" />
                <el-table-column label="患者" min-width="150">
                    <template #default="{ row }">{{ patientName(row.patientId) }}</template>
                </el-table-column>
                <el-table-column label="科室" min-width="140">
                    <template #default="{ row }">{{ departmentName(row.departmentId) }}</template>
                </el-table-column>
                <el-table-column label="医生" min-width="150">
                    <template #default="{ row }">{{ doctorName(row.doctorId) }}</template>
                </el-table-column>
                <el-table-column prop="chiefComplaint" label="主诉" min-width="220" show-overflow-tooltip />
                <el-table-column prop="preliminaryDiagnosis" label="初步诊断" min-width="220" show-overflow-tooltip />
                <el-table-column prop="visitTime" label="就诊时间" min-width="180" />
                <el-table-column label="操作" min-width="140" fixed="right">
                    <template #default="{ row }">
                        <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
                    </template>
                </el-table-column>
            </el-table>
        </el-card>

        <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑病历' : '新增病历'" width="760px">
            <el-form :model="form" label-width="100px">
                <el-form-item label="预约单">
                    <el-select v-model="form.appointmentId" style="width: 100%">
                        <el-option v-for="item in appointmentOptions" :key="item.id" :label="appointmentLabel(item)" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="主诉">
                    <el-input v-model="form.chiefComplaint" type="textarea" :rows="2" />
                </el-form-item>
                <el-form-item label="现病史">
                    <el-input v-model="form.presentIllness" type="textarea" :rows="2" />
                </el-form-item>
                <el-form-item label="既往史">
                    <el-input v-model="form.pastHistory" type="textarea" :rows="2" />
                </el-form-item>
                <el-form-item label="过敏史">
                    <el-input v-model="form.allergyHistory" />
                </el-form-item>
                <el-form-item label="体格检查">
                    <el-input v-model="form.physicalExam" type="textarea" :rows="2" />
                </el-form-item>
                <el-form-item label="初步诊断">
                    <el-input v-model="form.preliminaryDiagnosis" />
                </el-form-item>
                <el-form-item label="处理建议">
                    <el-input v-model="form.treatmentAdvice" type="textarea" :rows="3" />
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" @click="submit">保存</el-button>
            </template>
        </el-dialog>
    </section>
</template>

<script setup lang="ts">
    import { onMounted, reactive, ref, watch } from 'vue';
    import { ElMessage } from 'element-plus';
    import { useRoute, useRouter } from 'vue-router';
    import { hospitalAdminApi, type IAppointment, type IDepartment, type IDoctor, type IMedicalRecord, type IPatient } from '@/api/hospital';

    const route = useRoute();
    const router = useRouter();
    const query = reactive({
        patientId: undefined as number | undefined,
        doctorId: undefined as number | undefined,
        departmentId: undefined as number | undefined,
        status: undefined as number | undefined,
        keywords: ''
    });

    const records = ref<IMedicalRecord[]>([]);
    const dialogVisible = ref(false);
    const isEdit = ref(false);
    const departmentOptions = ref<IDepartment[]>([]);
    const doctorOptions = ref<IDoctor[]>([]);
    const patientOptions = ref<IPatient[]>([]);
    const appointmentOptions = ref<IAppointment[]>([]);
    const form = reactive<IMedicalRecord>({
        appointmentId: undefined,
        chiefComplaint: '',
        presentIllness: '',
        pastHistory: '',
        allergyHistory: '',
        physicalExam: '',
        preliminaryDiagnosis: '',
        treatmentAdvice: '',
        status: 1
    });

    const resetForm = () => {
        Object.assign(form, {
            id: undefined,
            appointmentId: undefined,
            chiefComplaint: '',
            presentIllness: '',
            pastHistory: '',
            allergyHistory: '',
            physicalExam: '',
            preliminaryDiagnosis: '',
            treatmentAdvice: '',
            status: 1
        });
    };

    const loadBaseData = async () => {
        const [departmentRes, doctorRes, patientRes, appointmentRes] = await Promise.all([
            hospitalAdminApi.getEnabledDepartments(),
            hospitalAdminApi.getDoctors({ pageNo: 1, pageSize: 200 }),
            hospitalAdminApi.getPatients({ pageNo: 1, pageSize: 200 }),
            hospitalAdminApi.getAppointments({ pageNo: 1, pageSize: 200, status: 2 })
        ]);
        if (departmentRes.code === 0) departmentOptions.value = departmentRes.data;
        if (doctorRes.code === 0) doctorOptions.value = doctorRes.data.result;
        if (patientRes.code === 0) patientOptions.value = patientRes.data.result;
        if (appointmentRes.code === 0) appointmentOptions.value = appointmentRes.data.result;
    };

    const fetchRecords = async () => {
        const res = await hospitalAdminApi.getMedicalRecords(query);
        if (res.code === 0) {
            records.value = res.data;
        }
    };

    const openCreateDialog = () => {
        isEdit.value = false;
        resetForm();
        dialogVisible.value = true;
    };

    const openCreateDialogWithAppointment = (appointmentId?: number) => {
        isEdit.value = false;
        resetForm();
        form.appointmentId = appointmentId;
        dialogVisible.value = true;
    };

    const openEditDialog = (row: IMedicalRecord) => {
        isEdit.value = true;
        Object.assign(form, row);
        dialogVisible.value = true;
    };

    const submit = async () => {
        const api = isEdit.value ? hospitalAdminApi.updateMedicalRecord : hospitalAdminApi.createMedicalRecord;
        const res = await api({ ...form });
        if (res.code === 0) {
            ElMessage.success(isEdit.value ? '病历更新成功' : '病历创建成功');
            dialogVisible.value = false;
            await fetchRecords();
            await loadBaseData();
            router.replace({ path: '/record' });
        }
    };

    const syncRouteAppointment = () => {
        const appointmentId = Number(route.query.appointmentId);
        if (!appointmentId) return;
        openCreateDialogWithAppointment(appointmentId);
    };

    const patientName = (patientId?: number) => patientOptions.value.find(item => item.id === patientId)?.patientName || '-';
    const patientLabel = (patient: IPatient) => `${patient.patientName} / ${patient.patientNo}`;
    const doctorName = (doctorId?: number) => doctorOptions.value.find(item => item.id === doctorId)?.doctorCode || '-';
    const doctorLabel = (doctor: IDoctor) => `${doctor.doctorCode} / ${doctor.title}`;
    const departmentName = (departmentId?: number) => departmentOptions.value.find(item => item.id === departmentId)?.deptName || '-';
    const appointmentLabel = (appointment: IAppointment) => `${appointment.appointmentNo} / ${patientName(appointment.patientId)} / ${doctorName(appointment.doctorId)}`;

    onMounted(async () => {
        await loadBaseData();
        await fetchRecords();
        syncRouteAppointment();
    });

    watch(() => route.query.appointmentId, syncRouteAppointment);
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
    .record-filter {
        display: grid;
        grid-template-columns: 1.1fr 1fr 1fr 1.4fr auto;
        gap: 16px;
    }
}
</style>
