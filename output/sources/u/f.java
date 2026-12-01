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
    public static f f70145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f70146i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f70147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f70148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.a f70149c = u.a.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f70150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f70151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f70152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f70153g;

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f70154a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, a8.a.c(this.f70154a, new StringBuilder("com.alipay.mobile.common.transport.http.HttpManager.HttpWorker #")));
            thread.setPriority(4);
            return thread;
        }
    }

    public f(Context context) {
        this.f70147a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f70146i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f70148b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f70147a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    public final e a(g gVar) {
        boolean zBooleanValue;
        ThreadPoolExecutor threadPoolExecutor = this.f70148b;
        Context context = this.f70147a;
        Boolean bool = com.google.android.gms.maps.a.f43870b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                zBooleanValue = (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0;
                com.google.android.gms.maps.a.f43870b = Boolean.valueOf(zBooleanValue);
            } catch (Exception unused) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Integer numValueOf = Integer.valueOf(threadPoolExecutor.getActiveCount());
            Long lValueOf = Long.valueOf(threadPoolExecutor.getCompletedTaskCount());
            Long lValueOf2 = Long.valueOf(threadPoolExecutor.getTaskCount());
            long j12 = this.f70152f;
            Long lValueOf3 = Long.valueOf(j12 == 0 ? 0L : ((this.f70150d * 1000) / j12) >> 10);
            int i12 = this.f70153g;
            String.format(str, numValueOf, lValueOf, lValueOf2, lValueOf3, Long.valueOf(i12 != 0 ? this.f70151e / ((long) i12) : 0L), Long.valueOf(this.f70150d), Long.valueOf(this.f70151e), Long.valueOf(this.f70152f), Integer.valueOf(this.f70153g));
        }
        i iVar = new i(this, gVar);
        e eVar = new e(iVar, iVar);
        threadPoolExecutor.execute(eVar);
        return eVar;
    }

    public final void b(long j12) {
        this.f70151e += j12;
        this.f70153g++;
    }
}
