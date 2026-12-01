package jl;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        ThreadPoolExecutor threadPoolExecutor = a.a;
        d.a = new c(b.a(1));
        d.b = new c(b.a(2));
        d.a.a();
        d.b.a();
    }
}
