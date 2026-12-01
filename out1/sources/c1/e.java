package c1;

import android.app.Application;
import android.content.res.Resources;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4583a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f4584b = false;

    public static boolean a() {
        if (!f4584b) {
            synchronized (e.class) {
                if (!f4584b) {
                    try {
                        Application application = y.a.f16949n;
                        if (application != null) {
                            f4583a = (application.getApplicationInfo().flags & 2) != 0;
                            f4584b = true;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return f4583a;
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
