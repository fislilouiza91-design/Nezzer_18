package kl;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f57796a;

    public static void a(Application application) {
        if (f57796a == null) {
            synchronized (a.class) {
                try {
                    if (f57796a == null) {
                        a aVar = new a();
                        application.getApplicationContext();
                        f57796a = aVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
