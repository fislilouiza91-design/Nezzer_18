package com.aliexpress.service.task.task.async;

import android.os.Handler;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class PriorityAsyncTask<Params, Progress, Result> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f39261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f39262b;

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    public class a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f39263a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-37569411") ? (Thread) iSurgeon.surgeon$dispatch("-37569411", new Object[]{this, runnable}) : new Thread(runnable, a8.a.c(this.f39263a, new StringBuilder("PriorityAsyncTask #")));
        }
    }

    public static class b<Data> {
    }

    public static class c extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1751674234")) {
                iSurgeon.surgeon$dispatch("-1751674234", new Object[]{this, message});
                return;
            }
            b bVar = (b) message.obj;
            int i12 = message.what;
            if (i12 == 1) {
                bVar.getClass();
                throw null;
            }
            if (i12 != 2) {
                return;
            }
            bVar.getClass();
            throw null;
        }
    }

    public static class d<V> extends FutureTask<V> implements Comparable<V> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
            throw null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-863306206")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-863306206", new Object[]{this, obj})).intValue();
            }
            if (!(obj instanceof d)) {
                return -1;
            }
            ((d) obj).getClass();
            return 0;
        }
    }

    public static final class e implements Comparator<Runnable> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f39264a = new d(new a());

        public class a implements Callable<Void> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // java.util.concurrent.Callable
            public final Void call() throws Exception {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1550371228")) {
                    return (Void) iSurgeon.surgeon$dispatch("1550371228", new Object[]{this});
                }
                return null;
            }
        }

        @Override // java.util.Comparator
        public final int compare(Runnable runnable, Runnable runnable2) {
            Runnable runnable3 = runnable;
            Runnable runnable4 = runnable2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2056278312")) {
                return ((Integer) iSurgeon.surgeon$dispatch("2056278312", new Object[]{this, runnable3, runnable4})).intValue();
            }
            d dVar = f39264a;
            d dVar2 = (runnable3 == null || !(runnable3 instanceof d)) ? dVar : (d) runnable3;
            if (runnable4 != null && (runnable4 instanceof d)) {
                dVar = (d) runnable4;
            }
            return dVar2.compareTo(dVar);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        a aVar = new a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors + 1, (iAvailableProcessors * 2) + 1, 1L, TimeUnit.SECONDS, new PriorityBlockingQueue(128, new e()), aVar);
        f39261a = threadPoolExecutor;
        new ArrayDeque();
        new c();
        f39262b = threadPoolExecutor;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-1069326831")) {
            throw null;
        }
        ((Boolean) iSurgeon.surgeon$dispatch("-1069326831", new Object[]{this, Boolean.TRUE})).getClass();
    }

    public final Status b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53699773")) {
            return (Status) iSurgeon.surgeon$dispatch("53699773", new Object[]{this});
        }
        return null;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094590727")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1094590727", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
