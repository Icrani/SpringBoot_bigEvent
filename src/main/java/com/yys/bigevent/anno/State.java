package com.yys.bigevent.anno;

import com.yys.bigevent.validation.StateValidation;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented //元注解
@Target({ElementType.FIELD}) // 注解所修饰的对象范围
@Retention(RetentionPolicy.RUNTIME) // 注解的保留时间

@Constraint(
        validatedBy = {StateValidation.class}
) // 指定提供校验规则的类


public @interface State {
    String message() default "state参数的值应该是已发布或者草稿";

    Class<?>[] groups() default {};

    //负载 获取到State注解的附加信息
    Class<? extends Payload>[] payload() default {};
}
