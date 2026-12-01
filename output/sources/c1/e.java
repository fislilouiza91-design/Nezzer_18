package c1;

import android.app.Application;
import android.content.res.Resources;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6255a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6256b = false;

    public static boolean a() {
        if (!f6256b) {
            synchronized (e.class) {
                if (!f6256b) {
                    try {
                        Application application = y.a.f73553n;
                        if (application != null) {
                            f6255a = (application.getApplicationInfo().flags & 2) != 0;
                            f6256b = true;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return f6255a;
    }

    public static boolean b() {
        try {
            return Resources.getSystem().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean c() {
        return n.e() && a();
    }
}
