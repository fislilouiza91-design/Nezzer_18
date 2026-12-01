package com.alibaba.android.prefetchx.core.data;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile g f9190b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f9191a = new WeakHashMap();

    public static g a() {
        if (f9190b == null) {
            synchronized (g.class) {
                try {
                    if (f9190b == null) {
                        f9190b = new g();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f9190b;
    }
}
