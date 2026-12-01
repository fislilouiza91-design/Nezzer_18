package iq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f56525c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f56526a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f56527b;

    /* JADX INFO: renamed from: iq.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0647a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ThreadFactoryC0647a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1604512474")) {
                return (Thread) iSurgeon.surgeon$dispatch("1604512474", new Object[]{this, runnable});
            }
            return new Thread(runnable, "pha-thread-new-" + a.this.f56526a);
        }
    }

    public a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 3L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0647a());
        this.f56527b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception e12) {
            d.k(e12);
        }
    }

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434607074")) {
            return (a) iSurgeon.surgeon$dispatch("-434607074", new Object[0]);
        }
        if (f56525c == null) {
            synchronized (a.class) {
                try {
                    if (f56525c == null) {
                        f56525c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f56525c;
    }

    @Override // iq.b
    public final <T> Future<T> a(Callable<T> callable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-728551735") ? (Future) iSurgeon.surgeon$dispatch("-728551735", new Object[]{this, callable}) : this.f56527b.submit(callable);
    }

    @Override // iq.b
    public final Future<?> b(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "927351730") ? (Future) iSurgeon.surgeon$dispatch("927351730", new Object[]{this, runnable}) : this.f56527b.submit(runnable);
    }
}
