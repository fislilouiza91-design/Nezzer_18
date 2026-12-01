package com.aliexpress.android.globalhouyiadapter.service;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface GlobalHouyiFragmentConfiguration {
    String fragmentName() default "";

    String params() default "";

    boolean useActivityParams() default false;
}
