package com.smart.hospital.web.interceptor;

import com.smart.hospital.dao.system.pojo.SysUserPO;
import com.smart.hospital.service.auth.AuthService;
import com.smart.hospital.service.auth.utils.AuthRequestContextUtil;
import com.smart.hospital.web.constant.LoginConstant;
import io.micrometer.core.lang.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 医院系统登录态上下文拦截器。
 */
@Slf4j
@Component
public class HospitalUserRequestContextInterceptor implements HandlerInterceptor {

    @Autowired
    private AuthService authService;

    @Override
    public boolean preHandle(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) {
        String token = parseToken(request.getCookies());
        if (token != null) {
            SysUserPO userPO = authService.parseUserByToken(token);
            if (userPO != null) {
                AuthRequestContextUtil.initUser(userPO);
            }
        }
        return true;
    }

    @Override
    public void afterCompletion(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
                                @NonNull Object handler, Exception ex) {
        AuthRequestContextUtil.clearContext();
    }

    public static String parseToken(Cookie[] cookies) {
        if (cookies == null) {
            return null;
        }
        for (Cookie cookie : cookies) {
            if (LoginConstant.COOKIE_NAME.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }
}
