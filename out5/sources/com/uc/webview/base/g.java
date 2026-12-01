package com.uc.webview.base;

import android.os.SystemClock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {
    public final long a = System.currentTimeMillis();
    public final long b = SystemClock.currentThreadTimeMillis();

    public final String toString() {
        return String.format("milis: %d/%d", Long.valueOf(System.currentTimeMillis() - this.a), Long.valueOf(SystemClock.currentThreadTimeMillis() - this.b));
    }
}
