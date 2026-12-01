package com.uc.webview.base.task;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements ThreadFactory {
    public final String a;
    public final int b;

    public a(String str, int i) {
        this.a = str;
        i = i < 1 ? 1 : i;
        this.b = i > 10 ? 10 : i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.a);
        thread.setPriority(this.b);
        return thread;
    }
}
