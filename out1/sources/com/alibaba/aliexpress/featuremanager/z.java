package com.alibaba.aliexpress.featuremanager;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z {
    @NotNull
    public static final String a(int i10) {
        if (i10 == 0) {
            return "ALREADY_INSTALLED";
        }
        if (i10 == 1) {
            return "INSTALLED";
        }
        if (i10 == 2) {
            return "FAILED";
        }
        if (i10 == 3) {
            return "CANCELED";
        }
        return "UNKNOWN(" + i10 + ')';
    }
}
