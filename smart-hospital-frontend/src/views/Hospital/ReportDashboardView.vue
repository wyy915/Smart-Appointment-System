<template>
    <section class="hospital-report-page">
        <div class="page-head">
            <div>
                <p class="eyebrow">Report Center</p>
                <h2>运营报表</h2>
                <p class="summary">围绕预约、收费和接诊三条核心链路，观察门诊运行情况。</p>
            </div>
        </div>

        <el-card class="filter-card" shadow="never">
            <div class="filter-grid">
                <el-date-picker
                    v-model="filters.beginDate"
                    type="date"
                    placeholder="开始日期"
                    value-format="YYYY-MM-DD"
                />
                <el-date-picker
                    v-model="filters.endDate"
                    type="date"
                    placeholder="结束日期"
                    value-format="YYYY-MM-DD"
                />
                <el-select v-model="filters.departmentId" placeholder="科室筛选" clearable>
                    <el-option
                        v-for="item in departmentOptions"
                        :key="item.id"
                        :label="item.deptName"
                        :value="item.id ?? 0"
                    />
                </el-select>
                <el-select v-model="filters.doctorId" placeholder="医生筛选" clearable>
                    <el-option
                        v-for="item in doctorOptions"
                        :key="item.id"
                        :label="doctorLabel(item)"
                        :value="item.id ?? 0"
                    />
                </el-select>
                <el-button type="primary" @click="fetchDashboard">刷新报表</el-button>
            </div>
        </el-card>

        <div class="overview-grid">
            <el-card class="overview-card" shadow="hover">
                <span class="label">总预约量</span>
                <strong>{{ overview.totalAppointments }}</strong>
                <small>所选时间范围内累计预约</small>
            </el-card>
            <el-card class="overview-card" shadow="hover">
                <span class="label">待就诊量</span>
                <strong>{{ overview.waitingVisits }}</strong>
                <small>反映近期接诊压力</small>
            </el-card>
            <el-card class="overview-card" shadow="hover">
                <span class="label">科室收入</span>
                <strong>{{ money(overview.totalRevenue) }}</strong>
                <small>来自已支付挂号收费单</small>
            </el-card>
            <el-card class="overview-card" shadow="hover">
                <span class="label">总接诊量</span>
                <strong>{{ overview.totalVisits }}</strong>
                <small>医生有效接诊统计</small>
            </el-card>
        </div>

        <div class="chart-grid">
            <el-card shadow="never" class="chart-card">
                <div class="chart-head">
                    <h3>预约趋势</h3>
                    <p>观察预约高峰、取消量和待就诊量的变化。</p>
                </div>
                <HospitalReportChart :option="appointmentOption" />
            </el-card>

            <el-card shadow="never" class="chart-card">
                <div class="chart-head">
                    <h3>科室收入排行</h3>
                    <p>展示当前筛选范围内的收费表现。</p>
                </div>
                <HospitalReportChart :option="revenueOption" />
            </el-card>

            <el-card shadow="never" class="chart-card full-width">
                <div class="chart-head">
                    <h3>医生接诊量</h3>
                    <p>帮助识别接诊负荷较高的医生。</p>
                </div>
                <HospitalReportChart :option="doctorVisitOption" height="360px" />
            </el-card>
        </div>
    </section>
</template>

<script setup lang="ts">
    import { computed, onMounted, reactive, ref } from 'vue';
    import dayjs from 'dayjs';
    import type { EChartsOption } from 'echarts';
    import HospitalReportChart from './components/HospitalReportChart.vue';
    import {
        hospitalAdminApi,
        type IDailyAppointmentStat,
        type IDepartment,
        type IDepartmentRevenueStat,
        type IDoctor,
        type IDoctorVisitStat
    } from '@/api/hospital';

    const filters = reactive({
        beginDate: dayjs().subtract(6, 'day').format('YYYY-MM-DD'),
        endDate: dayjs().format('YYYY-MM-DD'),
        departmentId: undefined as number | undefined,
        doctorId: undefined as number | undefined
    });

    const departmentOptions = ref<IDepartment[]>([]);
    const doctorOptions = ref<IDoctor[]>([]);
    const appointmentStats = ref<IDailyAppointmentStat[]>([]);
    const revenueStats = ref<IDepartmentRevenueStat[]>([]);
    const doctorVisitStats = ref<IDoctorVisitStat[]>([]);

    const loadBaseOptions = async () => {
        const [departmentRes, doctorRes] = await Promise.all([
            hospitalAdminApi.getEnabledDepartments(),
            hospitalAdminApi.getDoctors({ pageNo: 1, pageSize: 200 })
        ]);
        if (departmentRes.code === 0) {
            departmentOptions.value = departmentRes.data;
        }
        if (doctorRes.code === 0) {
            doctorOptions.value = doctorRes.data.result;
        }
    };

    const fetchDashboard = async () => {
        const commonParams = {
            beginDate: filters.beginDate,
            endDate: filters.endDate
        };
        const [appointmentRes, revenueRes, doctorVisitRes] = await Promise.all([
            hospitalAdminApi.getDailyAppointmentStats(commonParams),
            hospitalAdminApi.getDepartmentRevenueStats({
                ...commonParams,
                departmentId: filters.departmentId
            }),
            hospitalAdminApi.getDoctorVisitStats({
                ...commonParams,
                doctorId: filters.doctorId
            })
        ]);
        if (appointmentRes.code === 0) appointmentStats.value = appointmentRes.data;
        if (revenueRes.code === 0) revenueStats.value = revenueRes.data;
        if (doctorVisitRes.code === 0) doctorVisitStats.value = doctorVisitRes.data;
    };

    const overview = computed(() => ({
        totalAppointments: appointmentStats.value.reduce((sum, item) => sum + (item.totalAppointmentCount || 0), 0),
        waitingVisits: appointmentStats.value.reduce((sum, item) => sum + (item.waitingVisitCount || 0), 0),
        totalRevenue: revenueStats.value.reduce((sum, item) => sum + (item.totalPaidAmount || 0), 0),
        totalVisits: doctorVisitStats.value.reduce((sum, item) => sum + (item.visitCount || 0), 0)
    }));

    const appointmentOption = computed<EChartsOption>(() => ({
        tooltip: { trigger: 'axis' },
        legend: { top: 0 },
        grid: { left: 40, right: 24, top: 50, bottom: 30 },
        xAxis: {
            type: 'category',
            data: appointmentStats.value.map(item => dayjs(item.statDate).format('MM-DD'))
        },
        yAxis: { type: 'value' },
        series: [
            {
                name: '总预约量',
                type: 'line',
                smooth: true,
                data: appointmentStats.value.map(item => item.totalAppointmentCount)
            },
            {
                name: '待就诊量',
                type: 'line',
                smooth: true,
                data: appointmentStats.value.map(item => item.waitingVisitCount)
            },
            {
                name: '取消量',
                type: 'line',
                smooth: true,
                data: appointmentStats.value.map(item => item.cancelledCount)
            }
        ]
    }));

    const revenueOption = computed<EChartsOption>(() => ({
        tooltip: { trigger: 'axis' },
        grid: { left: 40, right: 24, top: 30, bottom: 60 },
        xAxis: {
            type: 'category',
            axisLabel: { rotate: 20 },
            data: revenueStats.value.map(item => `${item.deptName}\n${dayjs(item.statDate).format('MM-DD')}`)
        },
        yAxis: { type: 'value' },
        series: [
            {
                name: '收入',
                type: 'bar',
                barWidth: 26,
                itemStyle: {
                    borderRadius: [8, 8, 0, 0],
                    color: '#2f7f73'
                },
                data: revenueStats.value.map(item => item.totalPaidAmount)
            }
        ]
    }));

    const doctorVisitOption = computed<EChartsOption>(() => ({
        tooltip: { trigger: 'axis' },
        grid: { left: 40, right: 24, top: 30, bottom: 60 },
        xAxis: {
            type: 'category',
            axisLabel: { rotate: 18 },
            data: doctorVisitStats.value.map(item => `${item.doctorName}\n${dayjs(item.statDate).format('MM-DD')}`)
        },
        yAxis: { type: 'value' },
        series: [
            {
                name: '接诊量',
                type: 'bar',
                barWidth: 24,
                itemStyle: {
                    borderRadius: [8, 8, 0, 0],
                    color: '#d97c48'
                },
                data: doctorVisitStats.value.map(item => item.visitCount)
            }
        ]
    }));

    const doctorLabel = (doctor: IDoctor) => `${doctor.doctorCode} / ${doctor.title}`;
    const money = (value: number) => `¥ ${value.toFixed(2)}`;

    onMounted(async () => {
        await loadBaseOptions();
        await fetchDashboard();
    });
</script>

<style lang="scss" scoped>
.hospital-report-page {
    display: flex;
    flex-direction: column;
    gap: 20px;
    .page-head {
        .eyebrow {
            margin: 0 0 8px;
            color: #6a7e77;
            letter-spacing: 0.12em;
            text-transform: uppercase;
            font-size: 12px;
        }
        h2 {
            margin: 0 0 8px;
            font-size: 30px;
            color: #1a342f;
        }
        .summary {
            margin: 0;
            color: #627871;
        }
    }
    .filter-grid {
        display: grid;
        grid-template-columns: repeat(5, minmax(0, 1fr));
        gap: 16px;
    }
    .overview-grid {
        display: grid;
        grid-template-columns: repeat(4, minmax(0, 1fr));
        gap: 16px;
    }
    .overview-card {
        border-radius: 18px;
        .label {
            display: block;
            color: #68827b;
            font-size: 13px;
            margin-bottom: 10px;
        }
        strong {
            display: block;
            font-size: 28px;
            color: #18352f;
            margin-bottom: 6px;
        }
        small {
            color: #7b8f89;
        }
    }
    .chart-grid {
        display: grid;
        grid-template-columns: repeat(2, minmax(0, 1fr));
        gap: 20px;
    }
    .chart-card {
        border-radius: 20px;
        .chart-head {
            margin-bottom: 12px;
            h3 {
                margin: 0 0 6px;
                color: #1a342f;
            }
            p {
                margin: 0;
                color: #6b817a;
                font-size: 13px;
            }
        }
        &.full-width {
            grid-column: 1 / -1;
        }
    }
}
</style>
