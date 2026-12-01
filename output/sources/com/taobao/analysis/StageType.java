package com.taobao.analysis;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface StageType {
    public static final String PARSE = "parse";
    public static final String PROCESS = "process";
    public static final String RENDER = "render";

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }
}
