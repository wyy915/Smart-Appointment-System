package com.smart.hospital.web.config;


import com.smart.hospital.web.interceptor.HospitalUserRequestContextInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @desc: 这块需要注意拦截器的顺序
 */
@Configuration
public class WebRequestConfig implements WebMvcConfigurer {

    @Autowired
    private HospitalUserRequestContextInterceptor hospitalUserRequestContextInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(hospitalUserRequestContextInterceptor);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("*")
                .maxAge(3600)
                .allowCredentials(true);
    }


}
