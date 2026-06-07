<template>
    <section class="hospital-home-page">
        <div class="hero">
            <p class="eyebrow">Hospital Console</p>
            <h1>智慧门诊医院管理系统</h1>
            <p class="summary">
                当前前端已经切换到医院版登录链路，后续可以继续把科室、医生、患者、排班、挂号、收费和病历页面逐步接入。
            </p>
        </div>
        <div class="module-grid">
            <el-card class="module-card clickable" shadow="hover" @click="$router.push('/department')">
                <h3>基础管理</h3>
                <p>科室、医生、患者档案管理已具备后端接口。</p>
            </el-card>
            <el-card class="module-card clickable" shadow="hover" @click="$router.push('/appointment')">
                <h3>门诊预约</h3>
                <p>排班、号源、预约创建、取消预约已经具备核心服务。</p>
            </el-card>
            <el-card class="module-card clickable" shadow="hover" @click="$router.push('/report')">
                <h3>收费病历</h3>
                <p>收费单、支付记录、病历录入和统计报表接口已经准备完成。</p>
            </el-card>
        </div>
        <div class="current-user" v-if="userStore.userInfo.realName">
            <el-descriptions title="当前登录用户" :column="2" border>
                <el-descriptions-item label="姓名">{{ userStore.userInfo.realName }}</el-descriptions-item>
                <el-descriptions-item label="用户名">{{ userStore.userInfo.username }}</el-descriptions-item>
                <el-descriptions-item label="手机号">{{ userStore.userInfo.phone || '-' }}</el-descriptions-item>
                <el-descriptions-item label="邮箱">{{ userStore.userInfo.email || '-' }}</el-descriptions-item>
            </el-descriptions>
        </div>
    </section>
</template>

<script setup lang="ts">
    import { useUserStore } from '@/stores/user';

    const userStore = useUserStore();
</script>

<style lang="scss" scoped>
.hospital-home-page {
    display: flex;
    flex-direction: column;
    gap: 24px;
    .hero {
        padding: 28px 32px;
        border-radius: 24px;
        background: linear-gradient(135deg, #e8f4ef 0%, #d4ebf7 100%);
        .eyebrow {
            text-transform: uppercase;
            letter-spacing: 0.12em;
            font-size: 12px;
            color: #4d6b61;
            margin-bottom: 8px;
        }
        h1 {
            margin: 0 0 12px;
            font-size: 34px;
            color: #18352f;
        }
        .summary {
            margin: 0;
            max-width: 720px;
            color: #34514b;
            line-height: 1.7;
        }
    }
    .module-grid {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
        gap: 20px;
        .module-card {
            border-radius: 18px;
            &.clickable {
                cursor: pointer;
                transition: transform 180ms ease, box-shadow 180ms ease;
                &:hover {
                    transform: translateY(-4px);
                }
            }
            h3 {
                margin: 0 0 8px;
                color: #18352f;
            }
            p {
                margin: 0;
                color: #516a63;
                line-height: 1.6;
            }
        }
    }
}
</style>
