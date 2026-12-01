package jl;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    public static c a;
    public static c b;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            c cVar = new c(b.a(2));
            d.b = cVar;
            cVar.a();
        }
    }

    public static String a() {
        ThreadPoolExecutor threadPoolExecutor = jl.a.a;
        a = new c(b.a(1));
        jl.a.a.execute(new a());
        return a.a();
    }
}
