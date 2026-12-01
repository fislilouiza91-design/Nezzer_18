package com.uc.webview.base.task;

import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f49257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f49258b;

    public j(String str, Runnable runnable) {
        this.f49257a = runnable;
        this.f49258b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f49257a.run();
        } catch (Throwable th2) {
            Log.w(kg0.a.PARA_FROM_PACKAGEINFO_LENGTH, "runTask [" + this.f49258b + "] failed", th2);
        }
    }
}
