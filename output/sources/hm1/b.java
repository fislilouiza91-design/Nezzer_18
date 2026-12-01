package hm1;

import com.iap.ac.android.common.log.ACLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f55124a = "TraceId#".concat("Utils");

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            ACLog.d(f55124a, "classExists false: ".concat(str));
            return false;
        }
    }
}
