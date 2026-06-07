<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Doctor Center</p>
                <h2>医生管理</h2>
            </div>
            <el-button type="primary" @click="openCreateDialog">新增医生</el-button>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-row">
                <el-input v-model="query.keywords" placeholder="搜索医生编码 / 职称 / 擅长 / 姓名" clearable />
                <el-select v-model="query.departmentId" placeholder="所属科室" clearable>
                    <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                </el-select>
                <el-select v-model="query.status" placeholder="状态" clearable>
                    <el-option label="在职" :value="1" />
                    <el-option label="停用" :value="0" />
                </el-select>
                <el-button type="primary" @click="fetchDoctors">查询</el-button>
            </div>
        </el-card>

        <el-card shadow="never">
            <el-table :data="tableData">
                <el-table-column prop="doctorCode" label="医生编码" min-width="120" />
                <el-table-column prop="departmentId" label="科室" min-width="160">
                    <template #default="{ row }">{{ departmentName(row.departmentId) }}</template>
                </el-table-column>
                <el-table-column prop="title" label="职称" min-width="160" />
                <el-table-column prop="specialty" label="擅长方向" min-width="220" />
                <el-table-column prop="outpatientStatus" label="出诊状态" min-width="120">
                    <template #default="{ row }">
                        <el-tag :type="row.outpatientStatus === 1 ? 'success' : 'info'">{{ row.outpatientStatus === 1 ? '可出诊' : '不可出诊' }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="status" label="状态" min-width="120">
                    <template #default="{ row }">
                        <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.status === 1 ? '在职' : '停用' }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" min-width="180" fixed="right">
                    <template #default="{ row }">
                        <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
                        <el-button link type="danger" :disabled="row.status === 0" @click="disableDoctor(row)">停用</el-button>
                    </template>
                </el-table-column>
            </el-table>
            <div class="pager">
                <el-pagination
                    v-model:current-page="query.pageNo"
                    v-model:page-size="query.pageSize"
                    layout="total, prev, pager, next"
                    :total="total"
                    @current-change="fetchDoctors"
                />
            </div>
        </el-card>

        <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑医生' : '新增医生'" width="620px">
            <el-form :model="form" label-width="100px">
                <el-form-item label="用户ID">
                    <el-input-number v-model="form.userId" :min="1" style="width: 100%" />
                </el-form-item>
                <el-form-item label="所属科室">
                    <el-select v-model="form.departmentId" style="width: 100%">
                        <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
                <el-form-item label="医生编码">
                    <el-input v-model="form.doctorCode" />
                </el-form-item>
                <el-form-item label="职称">
                    <el-input v-model="form.title" />
                </el-form-item>
                <el-form-item label="性别">
                    <el-select v-model="form.gender" style="width: 100%">
                        <el-option label="男" :value="1" />
                        <el-option label="女" :value="2" />
                    </el-select>
                </el-form-item>
                <el-form-item label="擅长方向">
                    <el-input v-model="form.specialty" />
                </el-form-item>
                <el-form-item label="简介">
                    <el-input v-model="form.introduction" type="textarea" :rows="3" />
                </el-form-item>
                <el-form-item label="出诊状态">
                    <el-select v-model="form.outpatientStatus" style="width: 100%">
                        <el-option label="可出诊" :value="1" />
                        <el-option label="不可出诊" :value="0" />
                    </el-select>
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
    import { reactive, ref, onMounted } from 'vue';
    import { ElMessage, ElMessageBox } from 'element-plus';
    import { hospitalAdminApi, type IDepartment, type IDoctor } from '@/api/hospital';

    const query = reactive({
        keywords: '',
        departmentId: undefined as number | undefined,
        status: undefined as number | undefined,
        pageNo: 1,
        pageSize: 10
    });

    const tableData = ref<IDoctor[]>([]);
    const total = ref(0);
    const dialogVisible = ref(false);
    const isEdit = ref(false);
    const departmentOptions = ref<IDepartment[]>([]);
    const form = reactive<IDoctor>({
        userId: undefined,
        departmentId: undefined,
        doctorCode: '',
        gender: 1,
        title: '',
        specialty: '',
        introduction: '',
        outpatientStatus: 1,
        status: 1
    });

    const resetForm = () => {
        Object.assign(form, {
            id: undefined,
            userId: undefined,
            departmentId: undefined,
            doctorCode: '',
            gender: 1,
            title: '',
            specialty: '',
            introduction: '',
            outpatientStatus: 1,
            status: 1
        });
    };

    const loadDepartments = async () => {
        const res = await hospitalAdminApi.getEnabledDepartments();
        if (res.code === 0) {
            departmentOptions.value = res.data;
        }
    };

    const fetchDoctors = async () => {
        const res = await hospitalAdminApi.getDoctors(query);
        if (res.code === 0) {
            tableData.value = res.data.result;
            total.value = res.data.totalSize;
        }
    };

    const openCreateDialog = () => {
        isEdit.value = false;
        resetForm();
        dialogVisible.value = true;
    };

    const openEditDialog = (row: IDoctor) => {
        isEdit.value = true;
        Object.assign(form, row);
        dialogVisible.value = true;
    };

    const submit = async () => {
        const api = isEdit.value ? hospitalAdminApi.updateDoctor : hospitalAdminApi.createDoctor;
        const res = await api({ ...form });
        if (res.code === 0) {
            ElMessage.success(isEdit.value ? '医生更新成功' : '医生创建成功');
            dialogVisible.value = false;
            fetchDoctors();
        }
    };

    const disableDoctor = async (row: IDoctor) => {
        await ElMessageBox.confirm(`确认停用医生「${row.doctorCode}」吗？`, '提示', { type: 'warning' });
        const res = await hospitalAdminApi.disableDoctor(row.id!);
        if (res.code === 0) {
            ElMessage.success('医生已停用');
            fetchDoctors();
        }
    };

    const departmentName = (departmentId?: number) => {
        return departmentOptions.value.find(item => item.id === departmentId)?.deptName || '-';
    };

    onMounted(async () => {
        await loadDepartments();
        await fetchDoctors();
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
        grid-template-columns: 2fr 1fr 1fr auto;
        gap: 16px;
    }
    .pager {
        display: flex;
        justify-content: flex-end;
        margin-top: 20px;
    }
}
</style>
