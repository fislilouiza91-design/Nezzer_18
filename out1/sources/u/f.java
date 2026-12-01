package u;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static f f16242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f16243i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f16245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.a f16246c = u.a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f16248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f16249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16250g;

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f16251a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, a8.a.c(this.f16251a, new StringBuilder("com.alipay.mobile.common.transport.http.HttpManager.HttpWorker #")));
            thread.setPriority(4);
            return thread;
        }
    }

    public f(Context context) {
        this.f16244a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f16243i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f16245b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f16244a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    public final e a(g gVar) {
        boolean zBooleanValue;
        ThreadPoolExecutor threadPoolExecutor = this.f16245b;
        Context context = this.f16244a;
        Boolean bool = com.google.android.gms.maps.a.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                zBooleanValue = (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0;
                com.google.android.gms.maps.a.b = Boolean.valueOf(zBooleanValue);
            } catch (Exception unused) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Integer numValueOf = Integer.valueOf(threadPoolExecutor.getActiveCount());
            Long lValueOf = Long.valueOf(threadPoolExecutor.getCompletedTaskCount());
            Long lValueOf2 = Long.valueOf(threadPoolExecutor.getTaskCount());
            long j10 = this.f16249f;
            Long lValueOf3 = Long.valueOf(j10 == 0 ? 0L : ((this.f16247d * 1000) / j10) >> 10);
            int i10 = this.f16250g;
            String.format(str, numValueOf, lValueOf, lValueOf2, lValueOf3, Long.valueOf(i10 != 0 ? this.f16248e / ((long) i10) : 0L), Long.valueOf(this.f16247d), Long.valueOf(this.f16248e), Long.valueOf(this.f16249f), Integer.valueOf(this.f16250g));
        }
        i iVar = new i(this, gVar);
        e eVar = new e(iVar, iVar);
        threadPoolExecutor.execute(eVar);
        return eVar;
    }

    public final void b(long j10) {
        this.f16248e += j10;
        this.f16250g++;
    }
}
