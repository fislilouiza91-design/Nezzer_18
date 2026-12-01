package pl1;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f65793c = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f65794a = i.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f65795b;

    public b0() {
        i.f65814d.getClass();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f65795b = threadPoolExecutor;
    }
}
