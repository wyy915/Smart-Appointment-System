package com.smart.hospital.common.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
/**
 * @author ：wyy
 * @description ：LogAspectAnnotation
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogAspectAnnotation {

    boolean paramsEnabled() default true;

    boolean resultEnabled() default true;
}
