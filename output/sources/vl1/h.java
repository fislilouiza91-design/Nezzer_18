package vl1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f71565c = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f71566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wl1.a.ExecutorC1044a f71567b;

    public h() {
        wl1.a aVar = wl1.a.f72206b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(wl1.a.f72207c, wl1.a.f72208d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f71566a = threadPoolExecutor;
        this.f71567b = wl1.a.f72206b.f72209a;
    }
}
