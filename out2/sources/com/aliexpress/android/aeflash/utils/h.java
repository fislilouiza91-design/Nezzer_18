package com.aliexpress.android.aeflash.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.config.AESreRuntimeConfigs$doSomethingAboutVersion$1;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor(a.a);

    public static final class a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static final ThreadGroup b;

        @NotNull
        public static final String d;

        @NotNull
        public static final a a = new a();

        @NotNull
        public static final AtomicInteger c = new AtomicInteger(1);

        static {
            AtomicInteger atomicInteger = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            b = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            d = "SRE-" + atomicInteger.getAndIncrement() + "-Thread";
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(@NotNull Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1083549578")) {
                return (Thread) iSurgeon.surgeon$dispatch("-1083549578", new Object[]{this, runnable});
            }
            kotlin.jvm.internal.i.f(runnable, "r");
            Thread thread = new Thread(b, runnable, kotlin.jvm.internal.i.l(Integer.valueOf(c.getAndIncrement()), d), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    public static void a(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-563104560")) {
            iSurgeon.surgeon$dispatch("-563104560", new Object[]{aVar});
        } else {
            aVar.invoke();
        }
    }

    public static void b(kv1.a aVar, l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974038399")) {
            iSurgeon.surgeon$dispatch("-974038399", new Object[]{aVar, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "$function");
        kotlin.jvm.internal.i.f(lVar, "$failure");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1223123106")) {
            iSurgeon2.surgeon$dispatch("1223123106", new Object[]{a, aVar, lVar});
            return;
        }
        try {
            aVar.invoke();
        } catch (Throwable th) {
            lVar.invoke(th);
        }
    }

    public static void c(AESreRuntimeConfigs$doSomethingAboutVersion$1 aESreRuntimeConfigs$doSomethingAboutVersion$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854200449")) {
            iSurgeon.surgeon$dispatch("1854200449", new Object[]{aESreRuntimeConfigs$doSomethingAboutVersion$1});
        } else {
            kotlin.jvm.internal.i.f(aESreRuntimeConfigs$doSomethingAboutVersion$1, "$function");
            aESreRuntimeConfigs$doSomethingAboutVersion$1.invoke();
        }
    }

    public static void f(AESreRuntimeConfigs$doSomethingAboutVersion$1 aESreRuntimeConfigs$doSomethingAboutVersion$1) {
        h hVar = a;
        SREExecutor$scheduleSafe$1 sREExecutor$scheduleSafe$1 = new l<Throwable, kotlin.l>() { // from class: com.aliexpress.android.aeflash.utils.SREExecutor$scheduleSafe$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull Throwable th) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-935695758")) {
                    iSurgeon.surgeon$dispatch("-935695758", new Object[]{this, th});
                } else {
                    kotlin.jvm.internal.i.f(th, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.l.a;
            }
        };
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-803132881")) {
            iSurgeon.surgeon$dispatch("-803132881", new Object[]{hVar, aESreRuntimeConfigs$doSomethingAboutVersion$1, 5000L, sREExecutor$scheduleSafe$1});
            return;
        }
        kotlin.jvm.internal.i.f(aESreRuntimeConfigs$doSomethingAboutVersion$1, "function");
        kotlin.jvm.internal.i.f(sREExecutor$scheduleSafe$1, "failure");
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1626101444")) {
                iSurgeon2.surgeon$dispatch("-1626101444", new Object[]{hVar, aESreRuntimeConfigs$doSomethingAboutVersion$1, 5000L});
            } else {
                b.schedule(new g(aESreRuntimeConfigs$doSomethingAboutVersion$1, 0), 5000L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            sREExecutor$scheduleSafe$1.invoke(th);
        }
    }

    public final void d(@NotNull kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747726362")) {
            iSurgeon.surgeon$dispatch("1747726362", new Object[]{this, aVar});
        } else {
            b.submit(new f(aVar));
        }
    }

    public final void e(@NotNull kv1.a<kotlin.l> aVar, @NotNull l<? super Throwable, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995128813")) {
            iSurgeon.surgeon$dispatch("-1995128813", new Object[]{this, aVar, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "function");
        kotlin.jvm.internal.i.f(lVar, "failure");
        b.submit(new com.alibaba.aliexpress.android.search.core.ahe.holder.g(aVar, lVar));
    }
}
