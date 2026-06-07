package com.smart.hospital.web.interceptor;

import com.smart.hospital.common.exception.BaseBizCodeEnum;
import com.smart.hospital.common.result.CommonResponse;
import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.service.auth.utils.AuthRequestContextUtil;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Aspect
@Component
@SuppressWarnings("unused")
public class LoginRequiredAspect {

    @Pointcut("@annotation(com.smart.hospital.web.anotations.LoginRequired) || @within(com.smart.hospital.web.anotations.LoginRequired)")
    private void pointcut() {
    }

    @Around("pointcut()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        SysUserPO user = AuthRequestContextUtil.getCurrentUser();
        if (Objects.isNull(user)) {
            return CommonResponse.buildError(BaseBizCodeEnum.NOT_LOGIN);
        }
        return joinPoint.proceed(joinPoint.getArgs());
    }
}
