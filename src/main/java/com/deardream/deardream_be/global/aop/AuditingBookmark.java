package com.deardream.deardream_be.global.aop;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuditingBookmark {
    String value();
}
