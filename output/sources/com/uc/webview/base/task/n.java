package com.uc.webview.base.task;

import com.uc.webview.base.Log;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f49262a;

    public n(q qVar) {
        this.f49262a = qVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        q qVar = this.f49262a;
        String strC = android.taobao.windvane.embed.a.c("u4sdk-", "pool-" + String.valueOf(qVar.f49264a.incrementAndGet()));
        Thread thread = new Thread(runnable, strC);
        thread.setUncaughtExceptionHandler(qVar.f49266c);
        Log.d("Task.pl", "create: " + strC);
        return thread;
    }
}
