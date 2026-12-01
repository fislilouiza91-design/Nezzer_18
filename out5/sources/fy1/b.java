package fy1;

import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b {
    public static boolean a(hx1.a aVar) {
        if (aVar == null) {
            return false;
        }
        try {
            return !aVar.g.X1 && aVar.d.signDegraded;
        } catch (Throwable th) {
            TBSdkLog.d("mtopsdk.SignDegradedUtils", aVar.h, "[isSignDegraded] error " + th);
            return false;
        }
    }
}
