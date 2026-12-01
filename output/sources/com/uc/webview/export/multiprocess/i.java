package com.uc.webview.export.multiprocess;

import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f49354a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str) {
        super(str, 0);
        this.f49354a = jVar;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        synchronized (this.f49354a.f49355a) {
            this.f49354a.f49355a.notify();
        }
    }
}
