package s3;

import android.taobao.windvane.jsbridge.WVPluginManager;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f15742a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f15743b = null;

    /* JADX INFO: renamed from: s3.a$a, reason: collision with other inner class name */
    public static final class ThreadFactoryC0185a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "271577665")) {
                return (Thread) iSurgeon.surgeon$dispatch("271577665", new Object[]{this, runnable});
            }
            Thread thread = new Thread(runnable, "AMDC" + a.f15742a.incrementAndGet());
            ALog.f("awcn.AmdcThreadPoolExecutor", "thread created!", null, WVPluginManager.KEY_NAME, thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    public static ScheduledThreadPoolExecutor a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613887169")) {
            return (ScheduledThreadPoolExecutor) iSurgeon.surgeon$dispatch("1613887169", new Object[0]);
        }
        if (f15743b == null) {
            synchronized (a.class) {
                try {
                    if (f15743b == null) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC0185a());
                        f15743b = scheduledThreadPoolExecutor;
                        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
                        f15743b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f15743b;
    }

    public static void b(long j10, Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236586307")) {
            iSurgeon.surgeon$dispatch("-1236586307", new Object[]{runnable, Long.valueOf(j10)});
            return;
        }
        try {
            a().schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            ALog.d("awcn.AmdcThreadPoolExecutor", "schedule task failed", null, e10, new Object[0]);
        }
    }

    public static void c(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668059450")) {
            iSurgeon.surgeon$dispatch("-668059450", new Object[]{runnable});
            return;
        }
        try {
            a().submit(runnable);
        } catch (Exception e10) {
            ALog.d("awcn.AmdcThreadPoolExecutor", "submit task failed", null, e10, new Object[0]);
        }
    }
}
