package com.taobao.tao.purchase.inject;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Implementation {
    InjectType injectType() default InjectType.DEFAULT;

    boolean singleton() default false;

    Class[] target() default {};

    String[] value() default {};
}
