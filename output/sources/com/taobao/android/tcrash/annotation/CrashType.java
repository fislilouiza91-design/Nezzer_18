package com.taobao.android.tcrash.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface CrashType {
    public static final int ANR = 2;
    public static final int CRASH_JAVA = 0;
    public static final int CRASH_NATIVE = 1;
}
