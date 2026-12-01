package com.aliexpress.module.launcher.monitor.util;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile AtomicLong f32221a = new AtomicLong(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile AtomicLong f32222b = new AtomicLong(-1);

    public static long a() {
        return SystemClock.elapsedRealtime() - f32221a.get();
    }
}
