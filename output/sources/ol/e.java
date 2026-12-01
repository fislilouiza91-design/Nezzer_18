package ol;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f64868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Looper f64869b;

    static {
        Looper mainLooper = Looper.getMainLooper();
        f64869b = mainLooper;
        f64868a = new Handler(mainLooper);
    }

    public static void a(Runnable runnable) {
        if (f64869b != Looper.myLooper()) {
            f64868a.post(runnable);
        } else {
            runnable.run();
        }
    }
}
