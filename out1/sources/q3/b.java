package q3;

import anet.channel.k;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.google.android.gms.measurement.internal.m6;
import java.util.Random;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f15398a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String[] f15399b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile AtomicBoolean f15400c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile AtomicLong f15401d = new AtomicLong(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile AtomicLong f15402e = new AtomicLong(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile ScheduledFuture<?> f15403f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f15404g = null;

    public static void a(String str, k kVar) {
        if (f15404g == null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new t3.b.ThreadFactoryC0195b("AWCN Ping"));
            f15404g = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        f15403f = f15404g.scheduleAtFixedRate(new m6(kVar, str, 1), 0L, anet.channel.b.k(), TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0056 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:5:0x000a, B:8:0x003e, B:10:0x004a, B:12:0x0056, B:14:0x005e, B:15:0x008e, B:17:0x0092, B:19:0x0096), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:14:0x005e A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:5:0x000a, B:8:0x003e, B:10:0x004a, B:12:0x0056, B:14:0x005e, B:15:0x008e, B:17:0x0092, B:19:0x0096), top: B:29:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0092 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:5:0x000a, B:8:0x003e, B:10:0x004a, B:12:0x0056, B:14:0x005e, B:15:0x008e, B:17:0x0092, B:19:0x0096), top: B:29:0x000a }] */
    public static synchronized void b(String str, boolean z10) {
        if (z10) {
            try {
                f15401d.decrementAndGet();
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] ping req --!!", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
                if (f15401d.get() != 0 || f15402e.get() == 1000) {
                    if (f15400c.get()) {
                        f15400c.set(false);
                        ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] isPinging reset!!", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
                    }
                    if (f15404g != null && f15403f != null) {
                        f15403f.cancel(true);
                        f15404g.shutdown();
                        f15404g = null;
                        f15403f = null;
                        f15402e.set(0L);
                        ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] ping end!! ", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
                    }
                }
            } catch (Throwable th2) {
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] fail!!", str, "error", th2);
            }
        } else if (f15401d.get() != 0) {
            if (f15400c.get()) {
                f15400c.set(false);
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] isPinging reset!!", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
            }
            if (f15404g != null) {
                f15403f.cancel(true);
                f15404g.shutdown();
                f15404g = null;
                f15403f = null;
                f15402e.set(0L);
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] ping end!! ", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
            }
        } else {
            if (f15400c.get()) {
                f15400c.set(false);
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] isPinging reset!!", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
            }
            if (f15404g != null) {
                f15403f.cancel(true);
                f15404g.shutdown();
                f15404g = null;
                f15403f = null;
                f15402e.set(0L);
                ALog.e("anet.NetworkFullLowLatency", "[low latency] [finishTask] ping end!! ", str, "pingReqCount", Long.valueOf(f15401d.get()), "pingingCount", Long.valueOf(f15402e.get()));
            }
        }
    }

    public static void c(RequestStatistic requestStatistic, String str, long j10, String str2, String str3) {
        requestStatistic.lowLatencyType = str2;
        requestStatistic.lowLatencyTime = System.currentTimeMillis() - j10;
        ALog.e("anet.NetworkFullLowLatency", "[low latency] [isNetFullLowLatencyEnable] lowLatencyType=".concat(str2), str, "lowLatencyTime", Long.valueOf(requestStatistic.lowLatencyTime), "msg", str3);
    }
}
