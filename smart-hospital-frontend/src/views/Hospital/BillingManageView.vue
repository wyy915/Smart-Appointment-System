<template>
    <section class="hospital-manage-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Billing Center</p>
                <h2>收费管理</h2>
            </div>
            <el-button type="primary" @click="openCreateOrderDialog()">生成挂号收费单</el-button>
        </div>

        <el-tabs v-model="activeTab" class="billing-tabs">
            <el-tab-pane label="收费单" name="orders">
                <el-card class="filter-card" shadow="never">
                    <div class="filter-row billing-filter">
                        <el-select v-model="orderQuery.patientId" placeholder="患者" clearable>
                            <el-option v-for="item in patientOptions" :key="item.id" :label="patientLabel(item)" :value="item.id ?? 0" />
                        </el-select>
                        <el-select v-model="orderQuery.departmentId" placeholder="科室" clearable>
                            <el-option v-for="item in departmentOptions" :key="item.id" :label="item.deptName" :value="item.id ?? 0" />
                        </el-select>
                        <el-select v-model="orderQuery.status" placeholder="状态" clearable>
                            <el-option label="待支付" :value="1" />
                            <el-option label="已支付" :value="2" />
                            <el-option label="已关闭" :value="3" />
                        </el-select>
                        <el-button type="primary" @click="fetchChargeOrders">查询</el-button>
                    </div>
                </el-card>

                <el-card shadow="never">
                    <el-table :data="chargeOrders">
                        <el-table-column prop="orderNo" label="收费单号" min-width="180" />
                        <el-table-column label="患者" min-width="150">
                            <template #default="{ row }">{{ patientName(row.patientId) }}</template>
                        </el-table-column>
                        <el-table-column label="科室" min-width="140">
                            <template #default="{ row }">{{ departmentName(row.departmentId) }}</template>
                        </el-table-column>
                        <el-table-column label="医生" min-width="150">
                            <template #default="{ row }">{{ doctorName(row.doctorId) }}</template>
                        </el-table-column>
                        <el-table-column prop="payableAmount" label="应付金额" min-width="110" />
                        <el-table-column prop="paidAmount" label="实付金额" min-width="110" />
                        <el-table-column prop="status" label="状态" min-width="100">
                            <template #default="{ row }">
                                <el-tag :type="chargeStatusType(row.status)">{{ chargeStatusLabel(row.status) }}</el-tag>
                            </template>
                        </el-table-column>
                        <el-table-column label="操作" min-width="160" fixed="right">
                            <template #default="{ row }">
                            <el-button link type="primary" :disabled="row.status !== 1" @click="openPayDialog(row)">收费</el-button>
                            <el-button v-if="row.status === 2" link type="success" @click="goToMedicalRecord(row)">去病历</el-button>
                        </template>
                    </el-table-column>
                    </el-table>
                    <div class="pager">
                        <el-pagination
                            v-model:current-page="orderQuery.pageNo"
                            v-model:page-size="orderQuery.pageSize"
                            layout="total, prev, pager, next"
                            :total="orderTotal"
                            @current-change="fetchChargeOrders"
                        />
                    </div>
                </el-card>
            </el-tab-pane>

            <el-tab-pane label="支付记录" name="payments">
                <el-card class="filter-card" shadow="never">
                    <div class="filter-row billing-filter">
                        <el-select v-model="paymentQuery.patientId" placeholder="患者" clearable>
                            <el-option v-for="item in patientOptions" :key="item.id" :label="patientLabel(item)" :value="item.id ?? 0" />
                        </el-select>
                        <el-select v-model="paymentQuery.paymentStatus" placeholder="支付状态" clearable>
                            <el-option label="成功" :value="1" />
                            <el-option label="失败" :value="2" />
                        </el-select>
                        <el-select v-model="paymentQuery.payMethod" placeholder="支付方式" clearable>
                            <el-option label="现金" :value="1" />
                            <el-option label="微信" :value="2" />
                            <el-option label="支付宝" :value="3" />
                            <el-option label="银行卡" :value="4" />
                        </el-select>
                        <el-button type="primary" @click="fetchPaymentRecords">查询</el-button>
                    </div>
                </el-card>

                <el-card shadow="never">
                    <el-table :data="paymentRecords">
                        <el-table-column prop="paymentNo" label="支付流水号" min-width="180" />
                        <el-table-column label="患者" min-width="150">
                            <template #default="{ row }">{{ patientName(row.patientId) }}</template>
                        </el-table-column>
                        <el-table-column prop="payMethod" label="支付方式" min-width="110">
                            <template #default="{ row }">{{ payMethodLabel(row.payMethod) }}</template>
                        </el-table-column>
                        <el-table-column prop="payAmount" label="支付金额" min-width="110" />
                        <el-table-column prop="paymentStatus" label="状态" min-width="100">
                            <template #default="{ row }">
                                <el-tag :type="row.paymentStatus === 1 ? 'success' : 'danger'">{{ row.paymentStatus === 1 ? '成功' : '失败' }}</el-tag>
                            </template>
                        </el-table-column>
                        <el-table-column prop="transactionNo" label="交易流水号" min-width="180" />
                        <el-table-column prop="payTime" label="支付时间" min-width="180" />
                    </el-table>
                    <div class="pager">
                        <el-pagination
                            v-model:current-page="paymentQuery.pageNo"
                            v-model:page-size="paymentQuery.pageSize"
                            layout="total, prev, pager, next"
                            :total="paymentTotal"
                            @current-change="fetchPaymentRecords"
                        />
                    </div>
                </el-card>
            </el-tab-pane>
        </el-tabs>

        <el-dialog v-model="createOrderDialogVisible" title="生成挂号收费单" width="560px">
            <el-form :model="createOrderForm" label-width="100px">
                <el-form-item label="预约单">
                    <el-select v-model="createOrderForm.appointmentId" style="width: 100%">
                        <el-option v-for="item in appointmentOptions" :key="item.id" :label="appointmentLabel(item)" :value="item.id ?? 0" />
                    </el-select>
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="createOrderDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="createRegistrationOrder">生成</el-button>
            </template>
        </el-dialog>

        <el-dialog v-model="payDialogVisible" title="收费处理" width="560px">
            <el-form :model="payForm" label-width="100px">
                <el-form-item label="收费单号">
                    <el-input :model-value="currentOrder?.orderNo || ''" disabled />
                </el-form-item>
                <el-form-item label="支付方式">
                    <el-select v-model="payForm.payMethod" style="width: 100%">
                        <el-option label="现金" :value="1" />
                        <el-option label="微信" :value="2" />
                        <el-option label="支付宝" :value="3" />
                        <el-option label="银行卡" :value="4" />
                    </el-select>
                </el-form-item>
                <el-form-item label="收费员ID">
                    <el-input-number v-model="payForm.cashierUserId" :min="1" style="width: 100%" />
                </el-form-item>
                <el-form-item label="交易流水号">
                    <el-input v-model="payForm.transactionNo" />
                </el-form-item>
                <el-form-item label="备注">
                    <el-input v-model="payForm.remark" type="textarea" :rows="3" />
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="payDialogVisible = false">取消</el-button>
                <el-button type="primary" @click="submitPayment">确认收费</el-button>
            </template>
        </el-dialog>
    </section>
</template>

<script setup lang="ts">
    import { onMounted, reactive, ref, watch } from 'vue';
    import { ElMessage } from 'element-plus';
    import { useRoute, useRouter } from 'vue-router';
    import {
        hospitalAdminApi,
        type IAppointment,
        type IChargeOrder,
        type IDepartment,
        type IDoctor,
        type IPatient,
        type IPaymentRecord,
        type IPaymentReq
    } from '@/api/hospital';

    const route = useRoute();
    const router = useRouter();
    const activeTab = ref('orders');
    const chargeOrders = ref<IChargeOrder[]>([]);
    const paymentRecords = ref<IPaymentRecord[]>([]);
    const orderTotal = ref(0);
    const paymentTotal = ref(0);
    const departmentOptions = ref<IDepartment[]>([]);
    const doctorOptions = ref<IDoctor[]>([]);
    const patientOptions = ref<IPatient[]>([]);
    const appointmentOptions = ref<IAppointment[]>([]);

    const orderQuery = reactive({
        patientId: undefined as number | undefined,
        doctorId: undefined as number | undefined,
        departmentId: undefined as number | undefined,
        status: undefined as number | undefined,
        chargeType: 1,
        pageNo: 1,
        pageSize: 10
    });

    const paymentQuery = reactive({
        patientId: undefined as number | undefined,
        appointmentId: undefined as number | undefined,
        paymentStatus: undefined as number | undefined,
        payMethod: undefined as number | undefined,
        pageNo: 1,
        pageSize: 10
    });

    const createOrderDialogVisible = ref(false);
    const createOrderForm = reactive({
        appointmentId: undefined as number | undefined
    });

    const payDialogVisible = ref(false);
    const currentOrder = ref<IChargeOrder | null>(null);
    const payForm = reactive<IPaymentReq>({
        chargeOrderId: 0,
        payMethod: 2,
        cashierUserId: undefined,
        transactionNo: '',
        remark: ''
    });

    const loadAppointmentOptions = async () => {
        const appointmentRes = await hospitalAdminApi.getAppointments({ pageNo: 1, pageSize: 200, status: 1 });
        if (appointmentRes.code === 0) appointmentOptions.value = appointmentRes.data.result;
    };

    const loadBaseData = async () => {
        const [departmentRes, doctorRes, patientRes, appointmentRes] = await Promise.all([
            hospitalAdminApi.getEnabledDepartments(),
            hospitalAdminApi.getDoctors({ pageNo: 1, pageSize: 200 }),
            hospitalAdminApi.getPatients({ pageNo: 1, pageSize: 200 }),
            hospitalAdminApi.getAppointments({ pageNo: 1, pageSize: 200, status: 1 })
        ]);
        if (departmentRes.code === 0) departmentOptions.value = departmentRes.data;
        if (doctorRes.code === 0) doctorOptions.value = doctorRes.data.result;
        if (patientRes.code === 0) patientOptions.value = patientRes.data.result;
        if (appointmentRes.code === 0) appointmentOptions.value = appointmentRes.data.result;
    };

    const fetchChargeOrders = async () => {
        const res = await hospitalAdminApi.getChargeOrders(orderQuery);
        if (res.code === 0) {
            chargeOrders.value = res.data.result;
            orderTotal.value = res.data.totalSize;
        }
    };

    const fetchPaymentRecords = async () => {
        const res = await hospitalAdminApi.getPaymentRecords(paymentQuery);
        if (res.code === 0) {
            paymentRecords.value = res.data.result;
            paymentTotal.value = res.data.totalSize;
        }
    };

    const openCreateOrderDialog = (appointmentId?: number) => {
        createOrderForm.appointmentId = appointmentId;
        createOrderDialogVisible.value = true;
    };

    const createRegistrationOrder = async () => {
        if (!createOrderForm.appointmentId) return;
        const res = await hospitalAdminApi.createRegistrationOrder(createOrderForm.appointmentId);
        if (res.code === 0) {
            ElMessage.success('挂号收费单生成成功');
            createOrderDialogVisible.value = false;
            await fetchChargeOrders();
            await loadAppointmentOptions();
            openPayDialog(res.data);
        }
    };

    const openPayDialog = (order: IChargeOrder) => {
        currentOrder.value = order;
        Object.assign(payForm, {
            chargeOrderId: order.id!,
            payMethod: 2,
            cashierUserId: undefined,
            transactionNo: '',
            remark: ''
        });
        payDialogVisible.value = true;
    };

    const submitPayment = async () => {
        const res = await hospitalAdminApi.payChargeOrder({ ...payForm });
        if (res.code === 0) {
            ElMessage.success('收费成功，可前往病历管理录入病历');
            payDialogVisible.value = false;
            await fetchChargeOrders();
            await fetchPaymentRecords();
            await loadAppointmentOptions();
        }
    };

    const goToMedicalRecord = (order: IChargeOrder) => {
        router.push({
            path: '/record',
            query: {
                appointmentId: order.appointmentId
            }
        });
    };

    const syncRouteAppointment = () => {
        const appointmentId = Number(route.query.appointmentId);
        if (!appointmentId) return;
        openCreateOrderDialog(appointmentId);
        router.replace({ path: '/billing' });
    };

    const patientName = (patientId?: number) => patientOptions.value.find(item => item.id === patientId)?.patientName || '-';
    const patientLabel = (patient: IPatient) => `${patient.patientName} / ${patient.patientNo}`;
    const doctorName = (doctorId?: number) => doctorOptions.value.find(item => item.id === doctorId)?.doctorCode || '-';
    const departmentName = (departmentId?: number) => departmentOptions.value.find(item => item.id === departmentId)?.deptName || '-';
    const appointmentLabel = (appointment: IAppointment) => `${appointment.appointmentNo} / ${patientName(appointment.patientId)} / ${departmentName(appointment.departmentId)}`;
    const chargeStatusLabel = (value?: number) => value === 1 ? '待支付' : value === 2 ? '已支付' : value === 3 ? '已关闭' : '-';
    const chargeStatusType = (value?: number) => value === 1 ? 'warning' : value === 2 ? 'success' : 'info';
    const payMethodLabel = (value?: number) => value === 1 ? '现金' : value === 2 ? '微信' : value === 3 ? '支付宝' : value === 4 ? '银行卡' : '-';

    onMounted(async () => {
        await loadBaseData();
        await fetchChargeOrders();
        await fetchPaymentRecords();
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
    .billing-filter {
        display: grid;
        grid-template-columns: 1.2fr 1fr 0.8fr auto;
        gap: 16px;
    }
    .pager {
        display: flex;
        justify-content: flex-end;
        margin-top: 20px;
    }
}
</style>
