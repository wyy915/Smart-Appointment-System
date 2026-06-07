package com.smart.hospital.service.auth.utils;

import com.smart.hospital.dao.system.pojo.SysUserPO;

import java.util.Optional;

/**
 * 医院系统认证上下文。
 */
public class AuthRequestContextUtil {

    private static final ThreadLocal<SysUserPO> REQUEST_CONTEXT = ThreadLocal.withInitial(() -> null);

    public static void initUser(SysUserPO userPO) {
        REQUEST_CONTEXT.set(userPO);
    }

    public static SysUserPO getCurrentUser() {
        return REQUEST_CONTEXT.get();
    }

    public static Long getCurrentUserId() {
        Optional<SysUserPO> userPO = Optional.ofNullable(REQUEST_CONTEXT.get());
        return userPO.map(SysUserPO::getId).orElse(-1L);
    }

    public static void clearContext() {
        REQUEST_CONTEXT.remove();
    }
}
