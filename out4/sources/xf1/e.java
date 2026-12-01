package xf1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static boolean a;
    public static volatile Handler b;

    public static void a(String str, Object... objArr) {
        if (a) {
            String.format(str, objArr);
        }
    }

    public static void b(String str, String str2) {
        String strC = android.taobao.windvane.embed.a.c("FEIS.", str);
        String strC2 = android.taobao.windvane.embed.a.c("[error] ", str2);
        if (a) {
            String strA = com.aliexpress.framework.base.a.a(strC, "  ", strC2);
            if (b == null) {
                synchronized (e.class) {
                    try {
                        if (b == null) {
                            b = new Handler(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            b.post(new d(strA));
        }
    }
}
