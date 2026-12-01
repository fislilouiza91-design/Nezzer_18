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
    public static final l0 f = new l0();

    @SuppressLint({"StaticFieldLeak"})
    public static volatile i g;
    public final Context a;
    public final ThreadPoolExecutor b;
    public final TwitterAuthConfig c;
    public final ts1.b d;
    public final l0 e;

    public i(k kVar) {
        Context context = kVar.a;
        this.a = context;
        this.d = new ts1.b(context);
        this.c = kVar.b;
        int i = ts1.d.a;
        final AtomicLong atomicLong = new AtomicLong(1L);
        ThreadFactory threadFactory = new ThreadFactory() { // from class: ts1.c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName("twitter-worker" + atomicLong.getAndIncrement());
                return threadNewThread;
            }
        };
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ts1.d.a, ts1.d.b, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        Runtime.getRuntime().addShutdownHook(new Thread((Runnable) new v(threadPoolExecutor), "Twitter Shutdown Hook for twitter-worker"));
        this.b = threadPoolExecutor;
        this.e = f;
    }

    public static void a() {
        if (g == null) {
            throw new IllegalStateException("Must initialize Twitter before using getInstance()");
        }
    }

    public static l0 b() {
        return g == null ? f : g.e;
    }

    public static void c(k kVar) {
        synchronized (i.class) {
            if (g == null) {
                g = new i(kVar);
            }
        }
    }
}
