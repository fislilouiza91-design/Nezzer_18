package vl1;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    public static final h c = new h();
    public final ThreadPoolExecutor a;
    public final wl1.a.ExecutorC0139a b;

    public h() {
        wl1.a aVar = wl1.a.b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(wl1.a.c, wl1.a.d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.a = threadPoolExecutor;
        this.b = wl1.a.b.a;
    }
}
