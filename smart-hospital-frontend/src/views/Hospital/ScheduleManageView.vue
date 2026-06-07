<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Schedule Center</p>
                <h2>排班管理</h2>
            </div>
            <el-button type="primary" @click="openCreateDialog">新增排班</el-button>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-row filter-row-wide">
                <el-select v-model="query.departmentId" placeholder="科室" clearable>
                    <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.doctorId" placeholder="医生" clearable>
                    <el-option v-for="item in doctorOptions" :key="item.id" :label="doctorLabel(item)" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.status" placeholder="状态" clearable>
                    <el-option label="开放" :value="1" />
                    <el-option label="关闭" :value="0" />
                </el-select>
                <el-date-picker v-model="query.beginScheduleDate" type="date" placeholder="开始日期" value-format="YYYY-MM-DD" />
                <el-date-picker v-model="query.endScheduleDate" type="date" placeholder="结束日期" value-format="YYYY-MM-DD" />
                <el-button type="primary" @click="fetchSchedules">查询</el-button>
            </div>
        </el-card>

        <el-card shadow="never">
            <el-table :data="tableData">
                <el-table-column label="科室" min-width="140">
                    <template #default="{ row }">{{ departmentName(row.departmentId) }}</template>
                </el-table-column>
                <el-table-column label="医生" min-width="180">
                    <template #default="{ row }">{{ doctorName(row.doctorId) }}</template>
                </el-table-column>
                <el-table-column prop="scheduleDate" label="排班日期" min-width="130" />
                <el-table-column prop="timeSlot" label="时段" min-width="100">
                    <template #default="{ row }">{{ timeSlotLabel(row.timeSlot) }}</template>
                </el-table-column>
                <el-table-column prop="startTime" label="开始时间" min-width="110" />
                <el-table-column prop="endTime" label="结束时间" min-width="110" />
                <el-table-column label="号源" min-width="120">
                    <template #default="{ row }">{{ row.sourceUsed || 0 }} / {{ row.sourceTotal || 0 }}</template>
                </el-table-column>
                <el-table-column prop="registrationFee" label="挂号费" min-width="100" />
                <el-table-column label="状态" min-width="100">
                    <template #default="{ row }">
                        <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '开放' : '关闭' }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" min-width="180" fixed="right">
                    <template #default="{ row }">
                        <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
                        <el-button link type="danger" :disabled="row.status === 0" @click="closeSchedule(row)">关闭</el-button>
                    </template>
                </el-table-column>
            </el-table>
            <div class="pager">
                <el-pagination
                    v-model:current-page="query.pageNo"
                    v-model:page-size="query.pageSize"
                    layout="total, prev, pager, next"
                    :total="total"
                    @current-change="fetchSchedules"
                />
            </div>
        </el-card>

        <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑排班' : '新增排班'" width="620px">
            <el-form :model="form" label-width="100px">
                <el-form-item label="所属科室">
                    <el-select v-model="form.departmentId" style="width: 100%" @change="loadDoctorsByDepartment">
                        <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="医生">
                    <el-select v-model="form.doctorId" style="width: 100%">
                        <el-option v-for="item in doctorOptions" :key="item.id" :label="doctorLabel(item)" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="排班日期">
                    <el-date-picker v-model="form.scheduleDate" type="date" style="width: 100%" value-format="YYYY-MM-DD" />
                </el-form-item>
                <el-form-item label="时段">
                    <el-select v-model="form.timeSlot" style="width: 100%">
                        <el-option label="上午" :value="1" />
                        <el-option label="下午" :value="2" />
                        <el-option label="晚上" :value="3" />
                    </el-select>
                </el-form-item>
                <el-form-item label="开始时间">
                    <el-input v-model="form.startTime" placeholder="08:00:00" />
                </el-form-item>
                <el-form-item label="结束时间">
                    <el-input v-model="form.endTime" placeholder="12:00:00" />
                </el-form-item>
                <el-form-item label="总号源">
                    <el-input-number v-model="form.sourceTotal" :min="0" style="width: 100%" />
                </el-form-item>
                <el-form-item label="挂号费">
                    <el-input-number v-model="form.registrationFee" :min="0" :precision="2" style="width: 100%" />
                </el-form-item>
                <el-form-item label="备注">
                    <el-input v-model="form.remark" type="textarea" :rows="3" />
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
    import { ElMessage, ElMessageBox } from 'element-plus';
    import { hospitalAdminApi, type IDepartment, type IDoctor, type IDoctorSchedule } from '@/api/hospital';

    const query = reactive({
        departmentId: undefined as number | undefined,
        doctorId: undefined as number | undefined,
        status: undefined as number | undefined,
        beginScheduleDate: '',
        endScheduleDate: '',
        pageNo: 1,
        pageSize: 10
    });

    const tableData = ref<IDoctorSchedule[]>([]);
    const total = ref(0);
    const dialogVisible = ref(false);
    const isEdit = ref(false);
    const departmentOptions = ref<IDepartment[]>([]);
    const doctorOptions = ref<IDoctor[]>([]);
    const allDoctors = ref<IDoctor[]>([]);
    const form = reactive<IDoctorSchedule>({
        departmentId: undefined,
        doctorId: undefined,
        scheduleDate: '',
        timeSlot: 1,
        startTime: '08:00:00',
        endTime: '12:00:00',
        sourceTotal: 20,
        registrationFee: 18,
        status: 1,
        remark: ''
    });

    const resetForm = () => {
        Object.assign(form, {
            id: undefined,
            departmentId: undefined,
            doctorId: undefined,
            scheduleDate: '',
            timeSlot: 1,
            startTime: '08:00:00',
            endTime: '12:00:00',
            sourceTotal: 20,
            sourceUsed: 0,
            registrationFee: 18,
            status: 1,
            remark: ''
        });
    };

    const loadDepartments = async () => {
        const res = await hospitalAdminApi.getEnabledDepartments();
        if (res.code === 0) {
            departmentOptions.value = res.data;
        }
    };

    const loadAllDoctors = async () => {
        const res = await hospitalAdminApi.getDoctors({ pageNo: 1, pageSize: 200 });
        if (res.code === 0) {
            allDoctors.value = res.data.result;
            doctorOptions.value = res.data.result;
        }
    };

    const loadDoctorsByDepartment = async (departmentId?: number) => {
        if (!departmentId) {
            doctorOptions.value = allDoctors.value;
            return;
        }
        const res = await hospitalAdminApi.getDoctorsByDepartment(departmentId);
        if (res.code === 0) {
            doctorOptions.value = res.data;
        }
    };

    const fetchSchedules = async () => {
        const res = await hospitalAdminApi.getSchedules(query);
        if (res.code === 0) {
            tableData.value = res.data.result;
            total.value = res.data.totalSize;
        }
    };

    const openCreateDialog = async () => {
        isEdit.value = false;
        resetForm();
        await loadDoctorsByDepartment();
        dialogVisible.value = true;
    };

    const openEditDialog = async (row: IDoctorSchedule) => {
        isEdit.value = true;
        Object.assign(form, row);
        await loadDoctorsByDepartment(row.departmentId);
        dialogVisible.value = true;
    };

    const submit = async () => {
        const api = isEdit.value ? hospitalAdminApi.updateSchedule : hospitalAdminApi.createSchedule;
        const res = await api({ ...form });
        if (res.code === 0) {
            ElMessage.success(isEdit.value ? '排班更新成功' : '排班创建成功');
            dialogVisible.value = false;
            fetchSchedules();
        }
    };

    const closeSchedule = async (row: IDoctorSchedule) => {
        await ElMessageBox.confirm(`确认关闭 ${doctorName(row.doctorId)} 的排班吗？`, '提示', { type: 'warning' });
        const res = await hospitalAdminApi.closeSchedule(row.id!);
        if (res.code === 0) {
            ElMessage.success('排班已关闭');
            fetchSchedules();
        }
    };

    const departmentName = (departmentId?: number) => departmentOptions.value.find(item => item.id === departmentId)?.deptName || '-';
    const doctorName = (doctorId?: number) => allDoctors.value.find(item => item.id === doctorId)?.doctorCode || '-';
    const doctorLabel = (doctor: IDoctor) => `${doctor.doctorCode} / ${doctor.title}`;
    const timeSlotLabel = (value?: number) => value === 1 ? '上午' : value === 2 ? '下午' : value === 3 ? '晚上' : '-';

    onMounted(async () => {
        await loadDepartments();
        await loadAllDoctors();
        await fetchSchedules();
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
        grid-template-columns: 1.1fr 1.1fr 0.8fr 1fr 1fr auto;
        gap: 16px;
    }
    .pager {
        display: flex;
        justify-content: flex-end;
        margin-top: 20px;
    }
}
</style>
