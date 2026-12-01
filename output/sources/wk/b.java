package wk;

import android.content.Context;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yk.a f72180a = new yk.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f72181b = Long.valueOf(System.currentTimeMillis());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f72182c = null;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f72183a = new b();
    }

    public static synchronized b a() {
        return a.f72183a;
    }

    public final void b(Context context, xk.a aVar) {
        try {
            bl.b bVar = bl.b.f5961m;
            if (bVar.f5962a != null && bVar.f5964c != null) {
                yk.b bVar2 = new yk.b();
                bVar2.f74291a = context;
                bVar2.f74292b = aVar;
                synchronized (this.f72180a) {
                    try {
                        if (yk.a.f74288a == null) {
                            yk.a.ThreadFactoryC1090a threadFactoryC1090a = new yk.a.ThreadFactoryC1090a();
                            threadFactoryC1090a.f74290a = 1;
                            yk.a.f74288a = Executors.newScheduledThreadPool(3, threadFactoryC1090a);
                        }
                        yk.a.f74288a.submit(bVar2);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
