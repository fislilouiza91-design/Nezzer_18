package com.uc.webview.export.multiprocess;

import android.os.HandlerThread;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends HandlerThread {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, String str) {
        super(str, 0);
        this.a = jVar;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        synchronized (this.a.a) {
            this.a.a.notify();
        }
    }
}
