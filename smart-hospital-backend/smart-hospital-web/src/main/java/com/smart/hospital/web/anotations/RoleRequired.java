package com.smart.hospital.web.anotations;

import java.lang.annotation.*;

/**
 * 角色权限校验注解。
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RoleRequired {

    /**
     * 满足任一角色即可访问。
     */
    String[] value();
}
