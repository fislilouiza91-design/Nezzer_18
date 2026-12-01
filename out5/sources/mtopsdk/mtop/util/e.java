package mtopsdk.mtop.util;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import anet.channel.session.h;
import com.braintreepayments.api.c3;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {
    public static volatile ThreadPoolExecutor a;
    public static volatile ThreadPoolExecutor b;
    public static volatile ThreadPoolExecutor c;
    public static volatile ThreadPoolExecutor d;
    public static volatile ThreadPoolExecutor e;
    public static volatile ScheduledThreadPoolExecutor f;
    public static volatile ExecutorService[] g;
    public static volatile ThreadPoolExecutor[] h;
    public static volatile ThreadPoolExecutor i;
    public static int j;

    public static ThreadPoolExecutor a(int i2, int i3, int i4, int i5, a aVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i3, i4, TimeUnit.SECONDS, i5 > 0 ? new LinkedBlockingQueue(i5) : new LinkedBlockingQueue(), aVar);
        if (i4 > 0) {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return threadPoolExecutor;
    }

    public static ExecutorService[] b() {
        if (mtopsdk.common.util.d.b().j) {
            if (c == null) {
                synchronized (e.class) {
                    try {
                        if (c == null) {
                            c = a(2, 8, d(), 0, new a("CallbackPool"));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return new ExecutorService[]{c};
        }
        if (g == null) {
            synchronized (e.class) {
                try {
                    if (g == null) {
                        ExecutorService[] executorServiceArr = new ExecutorService[2];
                        for (int i2 = 0; i2 < 2; i2++) {
                            executorServiceArr[i2] = a(1, 1, d(), 0, new a("CallbackPool" + i2));
                            TBSdkLog.d("mtopsdk.MtopSDKThreadPoolExecutorFactory", null, "[getCallbackExecutorServices] keepLiveTime = " + j);
                        }
                        g = executorServiceArr;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return g;
    }

    public static ThreadPoolExecutor c() {
        if (a == null) {
            synchronized (e.class) {
                try {
                    if (a == null) {
                        a = a(3, 3, d(), 128, new a());
                        TBSdkLog.d("mtopsdk.MtopSDKThreadPoolExecutorFactory", null, "[getDefaultThreadPoolExecutor] keepLiveTime = " + j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static int d() {
        if (j == 0) {
            if (tx1.c.q.k) {
                j = 5;
            } else {
                String str = Build.BRAND;
                if (TextUtils.equals(str, "HUAWEI") || TextUtils.equals(str, "HONOR")) {
                    j = 5;
                } else {
                    j = 60;
                }
            }
        }
        return j;
    }

    public static ThreadPoolExecutor e() {
        if (b == null) {
            synchronized (e.class) {
                try {
                    if (b == null) {
                        b = a(4, 4, d(), 0, new a("RequestPool"));
                        TBSdkLog.d("mtopsdk.MtopSDKThreadPoolExecutorFactory", null, "[getRequestThreadPoolExecutor] keepLiveTime = " + j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static ScheduledThreadPoolExecutor f() {
        if (f == null) {
            synchronized (e.class) {
                try {
                    if (f == null) {
                        f = new ScheduledThreadPoolExecutor(1, new a("SsrTimeoutCallbackPool"));
                        f.setKeepAliveTime(10L, TimeUnit.MILLISECONDS);
                        f.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public static ThreadPoolExecutor[] g() {
        if (h == null) {
            synchronized (e.class) {
                try {
                    if (h == null) {
                        h = new ThreadPoolExecutor[2];
                        for (int i2 = 0; i2 < 2; i2++) {
                            h[i2] = a(1, 1, d(), 0, new a("StreamRequestPool"));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h;
    }

    public static void h(Runnable runnable) {
        try {
            c().submit(runnable);
        } catch (Throwable th) {
            h.e(th, new StringBuilder("[submit]submit runnable to Mtop Default ThreadPool error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
        }
    }

    public static void i(int i2, Runnable runnable) {
        try {
            if (mtopsdk.common.util.d.b().j) {
                b()[0].submit(runnable);
            } else {
                ExecutorService[] executorServiceArrB = b();
                executorServiceArrB[Math.abs(i2 % executorServiceArrB.length)].submit(runnable);
            }
        } catch (Throwable th) {
            h.e(th, new StringBuilder("[submitCallbackTask]submit runnable to Mtop Callback ThreadPool error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
        }
    }

    public static void j(int i2, Runnable runnable) {
        try {
            ThreadPoolExecutor[] threadPoolExecutorArrG = g();
            threadPoolExecutorArrG[Math.abs(i2 % threadPoolExecutorArrG.length)].submit(runnable);
        } catch (Throwable th) {
            h.e(th, new StringBuilder("[submitStreamRequestTask]submit runnable to Mtop Request ThreadPool error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
        }
    }

    public static class a implements ThreadFactory {
        public final int a;
        public final AtomicInteger b;
        public final String c;

        /* JADX INFO: renamed from: mtopsdk.mtop.util.e$a$a, reason: collision with other inner class name */
        public class C0130a extends Thread {
            public C0130a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    Process.setThreadPriority(a.this.a);
                } catch (Throwable th) {
                    h.e(th, new StringBuilder("[run]Thread set thread priority error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
                }
                try {
                    super.run();
                } catch (Throwable th2) {
                    h.e(th2, new StringBuilder("[run]Thread run error ---"), "mtopsdk.MtopSDKThreadPoolExecutorFactory", (String) null);
                }
            }
        }

        public a() {
            this.a = 10;
            this.b = new AtomicInteger();
            this.c = "";
            this.a = 10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sbA = androidx.fragment.app.a.a(32, "MTOPSDK ");
            String str = this.c;
            if (c3.e(str)) {
                sbA.append(str);
                sbA.append(" ");
            } else {
                sbA.append("DefaultPool ");
            }
            sbA.append("Thread:");
            sbA.append(this.b.getAndIncrement());
            return new C0130a(runnable, sbA.toString());
        }

        public a(String str) {
            this.a = 10;
            this.b = new AtomicInteger();
            this.a = 10;
            this.c = str;
        }
    }
}
