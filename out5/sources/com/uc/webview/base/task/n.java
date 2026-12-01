package com.uc.webview.base.task;

import com.uc.webview.base.Log;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements ThreadFactory {
    public final /* synthetic */ q a;

    public n(q qVar) {
        this.a = qVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        q qVar = this.a;
        String strC = android.taobao.windvane.embed.a.c("u4sdk-", "pool-" + String.valueOf(qVar.a.incrementAndGet()));
        Thread thread = new Thread(runnable, strC);
        thread.setUncaughtExceptionHandler(qVar.c);
        Log.d("Task.pl", "create: " + strC);
        return thread;
    }
}
