package com.uc.webview.base.task;

import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ String b;

    public j(String str, Runnable runnable) {
        this.a = runnable;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } catch (Throwable th) {
            Log.w("l", "runTask [" + this.b + "] failed", th);
        }
    }
}
