package jl;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        ThreadPoolExecutor threadPoolExecutor = a.f57075a;
        d.f57079a = new c(b.a(1));
        d.f57080b = new c(b.a(2));
        d.f57079a.a();
        d.f57080b.a();
    }
}
