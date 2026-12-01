package com.twitter.sdk.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import com.aliexpress.module.home.kr.tab.v;
import com.braintreepayments.api.l0;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0 f49061f = new l0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile i f49062g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f49064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TwitterAuthConfig f49065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ts1.b f49066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f49067e;

    public i(k kVar) {
        Context context = kVar.f49110a;
        this.f49063a = context;
        this.f49066d = new ts1.b(context);
        this.f49065c = kVar.f49111b;
        int i12 = ts1.d.f69689a;
        final AtomicLong atomicLong = new AtomicLong(1L);
        ThreadFactory threadFactory = new ThreadFactory() { // from class: ts1.c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName("twitter-worker" + atomicLong.getAndIncrement());
                return threadNewThread;
            }
        };
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ts1.d.f69689a, ts1.d.f69690b, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        Runtime.getRuntime().addShutdownHook(new Thread(new v(threadPoolExecutor), "Twitter Shutdown Hook for twitter-worker"));
        this.f49064b = threadPoolExecutor;
        this.f49067e = f49061f;
    }

    public static void a() {
        if (f49062g == null) {
            throw new IllegalStateException("Must initialize Twitter before using getInstance()");
        }
    }

    public static l0 b() {
        return f49062g == null ? f49061f : f49062g.f49067e;
    }

    public static void c(k kVar) {
        synchronized (i.class) {
            if (f49062g == null) {
                f49062g = new i(kVar);
            }
        }
    }
}
