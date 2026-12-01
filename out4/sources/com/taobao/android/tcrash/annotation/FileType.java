package com.taobao.android.tcrash.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface FileType {
    public static final String ANR = "anr";
    public static final String CRASH_JAVA = "java";
    public static final String CRASH_NATIVE = "native";
}
