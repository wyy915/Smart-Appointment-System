<template>
    <RouterView v-if="isLoginRoute" />
    <el-container v-else class="hospital-layout">
        <el-header class="hospital-header">
            <div class="logo-label">智慧门诊医院管理系统</div>
            <div style="flex: 1;">
                <el-menu
                    v-if="userStore.userInfo.realName"
                    mode="horizontal"
                    class="hospital-header-menu"
                    background-color="#154b42"
                    text-color="#fff"
                    active-text-color="#f2d27a"
                    :default-active="headerActive"
                    @select="handleMenuSelect"
                >
                    <el-menu-item index="/hospital-home">医院首页</el-menu-item>
                    <el-sub-menu v-if="canSeeMasterData" index="master-data">
                        <template #title>基础管理</template>
                        <el-menu-item index="/department">科室管理</el-menu-item>
                        <el-menu-item index="/doctor">医生管理</el-menu-item>
                        <el-menu-item index="/patient">患者管理</el-menu-item>
                    </el-sub-menu>
                    <el-sub-menu index="outpatient-flow">
                        <template #title>门诊流程</template>
                        <el-menu-item v-if="canSeeSchedule" index="/schedule">排班管理</el-menu-item>
                        <el-menu-item v-if="canSeeAppointment" index="/appointment">预约挂号</el-menu-item>
                        <el-menu-item v-if="canSeeBilling" index="/billing">收费管理</el-menu-item>
                        <el-menu-item v-if="canSeeRecord" index="/record">病历管理</el-menu-item>
                    </el-sub-menu>
                    <el-menu-item v-if="canSeeReport" index="/report">报表中心</el-menu-item>
                </el-menu>
            </div>
            
            <el-dropdown class="header-account-dropdown" popper-class="header-dropdown-popper">
                <div class="header-account-info">
                    <el-avatar>{{ userStore.userInfo.realName?.slice(0, 1) || '医' }}</el-avatar>
                    <span v-if="userStore.userInfo.realName" class="name" @click="toHome">{{ userStore.userInfo.realName }}</span>
                </div>
                <template #dropdown>
                    <el-dropdown-menu>
                        <el-dropdown-item @click="logOut">退出</el-dropdown-item>
                    </el-dropdown-menu>
                </template>
            </el-dropdown>
        </el-header>
        <el-container>
            <el-main class="hospital-main-content">
                <RouterView />
            </el-main>
        </el-container>
    </el-container>
</template>

<script setup lang="ts">
    import { computed, onMounted, watch, ref } from 'vue';
    import { RouterView } from 'vue-router';
    import router from '@/router';
    import { useUserStore } from '@/stores/user';

    const userStore = useUserStore();
    const headerActive = ref('/hospital-home');
    const isLoginRoute = computed(() => router.currentRoute.value.path === '/login');
    const roleCodes = computed(() => userStore.userInfo.roleCodes || []);
    const isAdmin = computed(() => roleCodes.value.includes('ADMIN') || roleCodes.value.length === 0);
    const canSeeMasterData = computed(() => isAdmin.value || roleCodes.value.includes('NURSE'));
    const canSeeSchedule = computed(() => isAdmin.value || roleCodes.value.includes('DOCTOR') || roleCodes.value.includes('NURSE'));
    const canSeeAppointment = computed(() => isAdmin.value || roleCodes.value.includes('DOCTOR') || roleCodes.value.includes('NURSE') || roleCodes.value.includes('PATIENT'));
    const canSeeBilling = computed(() => isAdmin.value || roleCodes.value.includes('CASHIER'));
    const canSeeRecord = computed(() => isAdmin.value || roleCodes.value.includes('DOCTOR'));
    const canSeeReport = computed(() => isAdmin.value || roleCodes.value.includes('DOCTOR') || roleCodes.value.includes('CASHIER'));

    watch(
        () => router.currentRoute.value,
        cur => {
            headerActive.value = cur.path
        },
        {deep: true, immediate: true}
    )
    
    const syncUserState = async () => {
        const isLoggedIn = await userStore.getUserData();
        if (!isLoggedIn && !isLoginRoute.value) {
            router.push('/login');
        }
        if (isLoggedIn && isLoginRoute.value) {
            router.push('/hospital-home');
        }
    };

    onMounted(syncUserState)
    watch(() => router.currentRoute.value.path, syncUserState)

    const toHome = () => {
        router.push({
            path: '/hospital-home'
        })
    }

    const logOut = () => {
        userStore.logOut();
    }

    const handleMenuSelect = (index: string) => {
        if (index.startsWith('/')) {
            router.push(index)
        }
    }
</script>

<style lang="scss">
.hospital-layout {
    background: linear-gradient(180deg, #f4f8f5 0%, #eef4f7 100%);
    min-height: 100vh;
    .hospital-header {
        background-color: #154b42;
        display: flex;
        align-items: center;
        .logo-label {
            color: #fff;
            font-size: 24px;
            font-weight: 600;
        }
        .header-account-info {
            display: flex;
            align-items: center;
            color: #fff;
            cursor: pointer;
            .name{
                margin-left: 8px;
            }
        }
        .header-account-dropdown {
            .header-account-info:focus-visible {
                outline: unset;
            }
        }
    }
    .hospital-header-menu {
        flex: 1;
        margin-left: 32px;
        border: none !important;
    }

    .hospital-main-content {
        max-width: 1200px;
        margin: auto;
        width: 100%;
        padding: 28px 20px;
    }
}
.header-dropdown-popper {
    width: 100px;
}
</style>
