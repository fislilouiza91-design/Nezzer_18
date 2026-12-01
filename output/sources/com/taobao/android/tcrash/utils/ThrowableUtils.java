package com.taobao.android.tcrash.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ThrowableUtils {
    public static Throwable getCause(Throwable th2) {
        Throwable th3;
        Throwable cause = th2.getCause();
        while (true) {
            Throwable th4 = cause;
            th3 = th2;
            th2 = th4;
            if (th2 == null || th3 == th2) {
                break;
            }
            cause = th2.getCause();
        }
        return th3;
    }
}
