package com.google.firebase.concurrent;

import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f46422e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f46423a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StrictMode.ThreadPolicy f46426d;

    public b(String str, int i12, @Nullable StrictMode.ThreadPolicy threadPolicy) {
        this.f46424b = str;
        this.f46425c = i12;
        this.f46426d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f46422e.newThread(new a(this, runnable, 0));
        Locale locale = Locale.ROOT;
        threadNewThread.setName(com.aliexpress.framework.pojo.b.c(new StringBuilder(), this.f46424b, " Thread #", this.f46423a.getAndIncrement()));
        return threadNewThread;
    }
}
