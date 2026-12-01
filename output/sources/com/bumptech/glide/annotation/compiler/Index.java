package com.bumptech.glide.annotation.compiler;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
@interface Index {
    String[] extensions() default {};

    String[] modules() default {};
}
