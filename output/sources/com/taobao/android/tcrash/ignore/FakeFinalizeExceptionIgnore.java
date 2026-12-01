package com.taobao.android.tcrash.ignore;

import com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FakeFinalizeExceptionIgnore implements UncaughtExceptionIgnore {
    @Override // com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore
    public String getName() {
        return "FakeFinalizeExceptionIgnore";
    }

    @Override // com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore
    public boolean uncaughtExceptionIgnore(Thread thread, Throwable th2) {
        String name = thread.getName();
        if (("FinalizerDaemon".equals(name) || "FakeFinalizerDaemon".equals(name) || "FinalizerWatchdogDaemon".equals(name) || "FakeFinalizerWatchdogDaemon".equals(name)) && (th2 instanceof IllegalStateException)) {
            return "not running".equals(th2.getMessage()) || "already running".equals(th2.getMessage());
        }
        return false;
    }
}
