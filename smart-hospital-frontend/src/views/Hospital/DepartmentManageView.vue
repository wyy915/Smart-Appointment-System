<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Department Center</p>
                <h2>科室管理</h2>
            </div>
            <el-button type="primary" @click="openCreateDialog">新增科室</el-button>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-row">
                <el-input v-model="query.keywords" placeholder="搜索科室编码 / 名称 / 位置" clearable />
                <el-select v-model="query.status" placeholder="状态" clearable>
                    <el-option label="启用" :value="1" />
                    <el-option label="停用" :value="0" />
                </el-select>
                <el-button type="primary" @click="fetchDepartments">查询</el-button>
            </div>
        </el-card>

        <el-card shadow="never">
            <el-table :data="tableData" style="width: 100%">
                <el-table-column prop="deptCode" label="科室编码" min-width="120" />
                <el-table-column prop="deptName" label="科室名称" min-width="160" />
                <el-table-column prop="deptType" label="科室类型" min-width="120">
                    <template #default="{ row }">{{ deptTypeLabel(row.deptType) }}</template>
                </el-table-column>
                <el-table-column prop="phone" label="联系电话" min-width="140" />
                <el-table-column prop="location" label="位置" min-width="180" />
                <el-table-column prop="status" label="状态" min-width="100">
                    <template #default="{ row }">
                        <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '停用' }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" min-width="200" fixed="right">
                    <template #default="{ row }">
                        <el-button link type="primary" @click="openEditDialog(row)">编辑</el-button>
                        <el-button link type="danger" :disabled="row.status === 0" @click="disableDepartment(row)">停用</el-button>
                    </template>
                </el-table-column>
            </el-table>
            <div class="pager">
                <el-pagination
                    v-model:current-page="query.pageNo"
                    v-model:page-size="query.pageSize"
                    layout="total, prev, pager, next"
                    :total="total"
                    @current-change="fetchDepartments"
                />
            </div>
        </el-card>

        <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑科室' : '新增科室'" width="560px">
            <el-form :model="form" label-width="100px">
                <el-form-item label="科室编码">
                    <el-input v-model="form.deptCode" />
                </el-form-item>
                <el-form-item label="科室名称">
                    <el-input v-model="form.deptName" />
                </el-form-item>
                <el-form-item label="科室类型">
                    <el-select v-model="form.deptType" style="width: 100%">
                        <el-option label="门诊" :value="1" />
                        <el-option label="医技" :value="2" />
                        <el-option label="行政" :value="3" />
                    </el-select>
                </el-form-item>
                <el-form-item label="联系电话">
                    <el-input v-model="form.phone" />
                </el-form-item>
                <el-form-item label="位置">
                    <el-input v-model="form.location" />
                </el-form-item>
                <el-form-item label="描述">
                    <el-input v-model="form.description" type="textarea" :rows="3" />
                </el-form-item>
                <el-form-item label="排序">
                    <el-input-number v-model="form.sortNum" :min="0" />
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
    import { hospitalAdminApi, type IDepartment } from '@/api/hospital';

    const query = reactive({
        keywords: '',
        status: undefined as number | undefined,
        pageNo: 1,
        pageSize: 10
    });

    const total = ref(0);
    const tableData = ref<IDepartment[]>([]);
    const dialogVisible = ref(false);
    const isEdit = ref(false);
    const form = reactive<IDepartment>({
        deptCode: '',
        deptName: '',
        deptType: 1,
        phone: '',
        location: '',
        description: '',
        status: 1,
        sortNum: 0
    });

    const resetForm = () => {
        Object.assign(form, {
            id: undefined,
            deptCode: '',
            deptName: '',
            deptType: 1,
            phone: '',
            location: '',
            description: '',
            status: 1,
            sortNum: 0
        });
    };

    const fetchDepartments = async () => {
        const res = await hospitalAdminApi.getDepartments(query);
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

    const openEditDialog = (row: IDepartment) => {
        isEdit.value = true;
        Object.assign(form, row);
        dialogVisible.value = true;
    };

    const submit = async () => {
        const api = isEdit.value ? hospitalAdminApi.updateDepartment : hospitalAdminApi.createDepartment;
        const res = await api({ ...form });
        if (res.code === 0) {
            ElMessage.success(isEdit.value ? '科室更新成功' : '科室创建成功');
            dialogVisible.value = false;
            fetchDepartments();
        }
    };

    const disableDepartment = async (row: IDepartment) => {
        await ElMessageBox.confirm(`确认停用科室「${row.deptName}」吗？`, '提示', { type: 'warning' });
        const res = await hospitalAdminApi.disableDepartment(row.id!);
        if (res.code === 0) {
            ElMessage.success('科室已停用');
            fetchDepartments();
        }
    };

    const deptTypeLabel = (value?: number) => {
        switch (value) {
            case 1: return '门诊';
            case 2: return '医技';
            case 3: return '行政';
            default: return '-';
        }
    };

    onMounted(fetchDepartments);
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
    .filter-card {
        border-radius: 18px;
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
