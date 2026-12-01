package kl;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static a a;

    public static void a(Application application) {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a aVar = new a();
                        application.getApplicationContext();
                        a = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
