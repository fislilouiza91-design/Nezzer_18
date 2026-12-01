package android.taobao.windvane.webview;

import android.os.Build;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    public static void a() {
        String str;
        String str2 = Build.MODEL;
        if (str2 == null || !str2.contains("GT-I95") || (str = Build.MANUFACTURER) == null) {
            return;
        }
        str.equals("samsung");
    }
}
