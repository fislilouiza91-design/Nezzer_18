package ol;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    public static final Handler a;
    public static final Looper b;

    static {
        Looper mainLooper = Looper.getMainLooper();
        b = mainLooper;
        a = new Handler(mainLooper);
    }

    public static void a(Runnable runnable) {
        if (b != Looper.myLooper()) {
            a.post(runnable);
        } else {
            runnable.run();
        }
    }
}
