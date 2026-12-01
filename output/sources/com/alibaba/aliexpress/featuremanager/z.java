package com.alibaba.aliexpress.featuremanager;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class z {
    @NotNull
    public static final String a(int i12) {
        if (i12 == 0) {
            return "ALREADY_INSTALLED";
        }
        if (i12 == 1) {
            return "INSTALLED";
        }
        if (i12 == 2) {
            return "FAILED";
        }
        if (i12 == 3) {
            return "CANCELED";
        }
        return "UNKNOWN(" + i12 + ')';
    }
}
