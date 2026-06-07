<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Patient Center</p>
                <h2>患者管理</h2>
            </div>
            <el-button type="primary" @click="openCreateDialog">新增患者</el-button>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-row">
                <el-input v-model="query.keywords" placeholder="搜索姓名 / 患者编号 / 手机号 / 身份证" clearable />
                <el-select v-model="query.status" placeholder="状态" clearable>
                    <el-option label="有效" :value="1" />
                    <el-option label="停用" :value="0" />
                </el-select>
                <el-button type="primary" @click="fetchPatients">查询</el-button>
            </div>
        </el-card>

        <el-card shadow="never">
            <el-table :data="tableData">
                <el-table-column prop="patientNo" label="患者编号" min-width="120" />
                <el-table-column prop="patientName" label="姓名" min-width="120" />
                <el-table-column prop="gender" label="性别" min-width="100">
                    <template #default="{ row }">{{ row.gender === 1 ? '男' : row.gender === 2 ? '女' : '-' }}</template>
                </el-table-column>
                <el-table-column prop="phone" label="手机号" min-width="140" />
                <el-table-column prop="idCard" label="身份证号" min-width="200" />
                <el-table-column prop="bloodType" label="血型" min-width="100" />
                <el-table-column prop="status" label="状态" min-width="100">
                    <template #default="{ row }">
                        <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '有效' : '停用' }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" min-width="140" fixed="right">
                    <template #default="{ row }">
                        <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
                    </template>
                </el-table-column>
            </el-table>
            <div class="pager">
                <el-pagination
                    v-model:current-page="query.pageNo"
                    v-model:page-size="query.pageSize"
                    layout="total, prev, pager, next"
                    :total="total"
                    @current-change="fetchPatients"
                />
            </div>
        </el-card>

        <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑患者' : '新增患者'" width="640px">
            <el-form :model="form" label-width="100px">
                <el-form-item label="患者编号">
                    <el-input v-model="form.patientNo" />
                </el-form-item>
                <el-form-item label="姓名">
                    <el-input v-model="form.patientName" />
                </el-form-item>
                <el-form-item label="性别">
                    <el-select v-model="form.gender" style="width: 100%">
                        <el-option label="男" :value="1" />
                        <el-option label="女" :value="2" />
                    </el-select>
                </el-form-item>
                <el-form-item label="手机号">
                    <el-input v-model="form.phone" />
                </el-form-item>
                <el-form-item label="身份证号">
                    <el-input v-model="form.idCard" />
                </el-form-item>
                <el-form-item label="血型">
                    <el-input v-model="form.bloodType" />
                </el-form-item>
                <el-form-item label="住址">
                    <el-input v-model="form.address" />
                </el-form-item>
                <el-form-item label="紧急联系人">
                    <el-input v-model="form.emergencyContact" />
                </el-form-item>
                <el-form-item label="紧急电话">
                    <el-input v-model="form.emergencyPhone" />
                </el-form-item>
                <el-form-item label="过敏史">
                    <el-input v-model="form.allergyHistory" type="textarea" :rows="3" />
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
    import { ElMessage } from 'element-plus';
    import { hospitalAdminApi, type IPatient } from '@/api/hospital';

    const query = reactive({
        keywords: '',
        status: undefined as number | undefined,
        pageNo: 1,
        pageSize: 10
    });

    const tableData = ref<IPatient[]>([]);
    const total = ref(0);
    const dialogVisible = ref(false);
    const isEdit = ref(false);
    const form = reactive<IPatient>({
        patientNo: '',
        patientName: '',
        gender: 1,
        phone: '',
        idCard: '',
        address: '',
        bloodType: '',
        emergencyContact: '',
        emergencyPhone: '',
        allergyHistory: '',
        status: 1
    });

    const resetForm = () => {
        Object.assign(form, {
            id: undefined,
            patientNo: '',
            patientName: '',
            gender: 1,
            phone: '',
            idCard: '',
            address: '',
            bloodType: '',
            emergencyContact: '',
            emergencyPhone: '',
            allergyHistory: '',
            status: 1
        });
    };

    const fetchPatients = async () => {
        const res = await hospitalAdminApi.getPatients(query);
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

    const openEditDialog = (row: IPatient) => {
        isEdit.value = true;
        Object.assign(form, row);
        dialogVisible.value = true;
    };

    const submit = async () => {
        const api = isEdit.value ? hospitalAdminApi.updatePatient : hospitalAdminApi.createPatient;
        const res = await api({ ...form });
        if (res.code === 0) {
            ElMessage.success(isEdit.value ? '患者信息更新成功' : '患者创建成功');
            dialogVisible.value = false;
            fetchPatients();
        }
    };

    onMounted(fetchPatients);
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
        grid-template-columns: 2fr 1fr auto;
        gap: 16px;
    }
    .pager {
        display: flex;
        justify-content: flex-end;
        margin-top: 20px;
    }
}
</style>
