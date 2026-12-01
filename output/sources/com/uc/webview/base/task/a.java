package com.uc.webview.base.task;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49240b;

    public a(String str, int i12) {
        this.f49239a = str;
        i12 = i12 < 1 ? 1 : i12;
        this.f49240b = i12 > 10 ? 10 : i12;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f49239a);
        thread.setPriority(this.f49240b);
        return thread;
    }
}
