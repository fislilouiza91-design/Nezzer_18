package xf1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f72970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Handler f72971b;

    public static void a(String str, Object... objArr) {
        if (f72970a) {
            String.format(str, objArr);
        }
    }

    public static void b(String str, String str2) {
        String strC = android.taobao.windvane.embed.a.c("FEIS.", str);
        String strC2 = android.taobao.windvane.embed.a.c("[error] ", str2);
        if (f72970a) {
            String strA = com.aliexpress.framework.base.a.a(strC, "  ", strC2);
            if (f72971b == null) {
                synchronized (e.class) {
                    try {
                        if (f72971b == null) {
                            f72971b = new Handler(Looper.getMainLooper());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            f72971b.post(new d(strA));
        }
    }
}
