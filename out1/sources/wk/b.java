package wk;

import android.content.Context;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yk.a f16831a = new yk.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f16832b = Long.valueOf(System.currentTimeMillis());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16833c = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16834a = new b();
    }

    public static synchronized b a() {
        return a.f16834a;
    }

    public final void b(Context context, xk.a aVar) {
        try {
            bl.b bVar = bl.b.f4557m;
            if (bVar.f4558a != null && bVar.f4560c != null) {
                yk.b bVar2 = new yk.b();
                bVar2.f17357a = context;
                bVar2.f17358b = aVar;
                synchronized (this.f16831a) {
                    try {
                        if (yk.a.f17354a == null) {
                            yk.a.ThreadFactoryC0236a threadFactoryC0236a = new yk.a.ThreadFactoryC0236a();
                            threadFactoryC0236a.f17356a = 1;
                            yk.a.f17354a = Executors.newScheduledThreadPool(3, threadFactoryC0236a);
                        }
                        yk.a.f17354a.submit(bVar2);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
