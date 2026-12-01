package jl;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c f57079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f57080b;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            c cVar = new c(b.a(2));
            d.f57080b = cVar;
            cVar.a();
        }
    }

    public static String a() {
        ThreadPoolExecutor threadPoolExecutor = jl.a.f57075a;
        f57079a = new c(b.a(1));
        jl.a.f57075a.execute(new a());
        return f57079a.a();
    }
}
