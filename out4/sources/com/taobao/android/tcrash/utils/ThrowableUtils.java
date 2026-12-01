package com.taobao.android.tcrash.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ThrowableUtils {
    public static Throwable getCause(Throwable th) {
        Throwable th2;
        Throwable cause = th.getCause();
        while (true) {
            Throwable th3 = cause;
            th2 = th;
            th = th3;
            if (th == null || th2 == th) {
                break;
            }
            cause = th.getCause();
        }
        return th2;
    }
}
