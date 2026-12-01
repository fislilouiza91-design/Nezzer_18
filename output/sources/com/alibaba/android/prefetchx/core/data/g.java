package com.alibaba.android.prefetchx.core.data;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile g f11297b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f11298a = new WeakHashMap();

    public static g a() {
        if (f11297b == null) {
            synchronized (g.class) {
                try {
                    if (f11297b == null) {
                        f11297b = new g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f11297b;
    }
}
