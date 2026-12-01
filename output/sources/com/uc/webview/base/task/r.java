package com.uc.webview.base.task;

import android.os.Handler;
import android.os.HandlerThread;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThread f49267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f49268b;

    public r(String str) {
        HandlerThread handlerThread = new HandlerThread(str, 0);
        this.f49267a = handlerThread;
        handlerThread.start();
        this.f49268b = new Handler(handlerThread.getLooper());
        Log.d("Task.trd", "create: " + str);
    }

    public final void a() {
        this.f49267a.quitSafely();
    }

    public final void finalize() {
        this.f49267a.quit();
    }
}
