package com.uc.webview.base;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f49169a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f49170b = SystemClock.currentThreadTimeMillis();

    public final String toString() {
        return String.format("milis: %d/%d", Long.valueOf(System.currentTimeMillis() - this.f49169a), Long.valueOf(SystemClock.currentThreadTimeMillis() - this.f49170b));
    }
}
