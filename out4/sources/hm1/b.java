package hm1;

import com.iap.ac.android.common.log.ACLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static final String a = "TraceId#".concat("Utils");

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            ACLog.d(a, "classExists false: ".concat(str));
            return false;
        }
    }
}
