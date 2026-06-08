package com.smart.hospital.web.interceptor;

import com.smart.hospital.common.exception.BaseBizCodeEnum;
import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.service.auth.utils.AuthRequestContextUtil;
import com.smart.hospital.service.system.SystemRoleService;
import com.smart.hospital.web.anotations.RoleRequired;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;

@Aspect
@Component
@SuppressWarnings("unused")
public class RoleRequiredAspect {

    @Autowired
    private SystemRoleService systemRoleService;

    @Pointcut("@annotation(com.smart.hospital.web.anotations.RoleRequired) || @within(com.smart.hospital.web.anotations.RoleRequired)")
    private void pointcut() {
    }

    @Around("pointcut()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        SysUserPO user = AuthRequestContextUtil.getCurrentUser();
        if (Objects.isNull(user)) {
            return CommonResponse.buildError(BaseBizCodeEnum.NOT_LOGIN);
        }

        RoleRequired roleRequired = resolveRoleRequired(joinPoint);
        if (roleRequired == null || roleRequired.value().length == 0) {
            return joinPoint.proceed(joinPoint.getArgs());
        }
        List<String> roleCodes = systemRoleService.getRoleCodesByUserId(user.getId());
        if (roleCodes.contains("ADMIN")) {
            return joinPoint.proceed(joinPoint.getArgs());
        }
        for (String requiredRole : roleRequired.value()) {
            if (roleCodes.contains(requiredRole)) {
                return joinPoint.proceed(joinPoint.getArgs());
            }
        }
        return CommonResponse.buildError(BaseBizCodeEnum.NOT_PERMISSION);
    }

    private RoleRequired resolveRoleRequired(ProceedingJoinPoint joinPoint) {
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        RoleRequired roleRequired = method.getAnnotation(RoleRequired.class);
        if (roleRequired != null) {
            return roleRequired;
        }
        return joinPoint.getTarget().getClass().getAnnotation(RoleRequired.class);
    }
}
