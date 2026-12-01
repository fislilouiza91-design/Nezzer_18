package com.uc.webview.base.task;

import android.os.Handler;
import android.os.HandlerThread;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r {
    public final HandlerThread a;
    public final Handler b;

    public r(String str) {
        HandlerThread handlerThread = new HandlerThread(str, 0);
        this.a = handlerThread;
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper());
        Log.d("Task.trd", "create: " + str);
    }

    public final void a() {
        this.a.quitSafely();
    }

    public final void finalize() {
        this.a.quit();
    }
}
