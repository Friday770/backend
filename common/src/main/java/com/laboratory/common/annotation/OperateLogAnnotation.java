package com.laboratory.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 操作日志注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface OperateLogAnnotation {

    /**
     * 模块名称
     */
    String module() default "";

    /**
     * 操作名称
     */
    String action() default "";

    /**
     * 是否保存请求参数
     */
    boolean saveRequestParam() default true;

}
