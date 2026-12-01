package com.uc.webview.base.klog;

import com.uc.webview.base.annotations.Reflection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class KLogHandler {
    public static void a(d dVar) {
        ILogger iLogger = ILogger.Instance.get();
        if (iLogger != null) {
            int i = dVar.d;
            String str = dVar.e;
            String str2 = "[" + String.valueOf(dVar.c) + " " + dVar.a + " " + dVar.b + "] " + dVar.f;
            Throwable th = dVar.g;
            if (i == 1) {
                iLogger.i(str, str2, th);
                return;
            }
            if (i == 2) {
                iLogger.w(str, str2, th);
            } else if (i != 3) {
                iLogger.d(str, str2, th);
            } else {
                iLogger.e(str, str2, th);
            }
        }
    }

    @Reflection
    public static void postLogMessage(long j, int i, int i2, int i3, String str, String str2, Throwable th) {
        d dVar = new d(j, i, i2, i3, str, str2, th);
        if (c.a) {
            a.a(dVar);
        }
    }
}
