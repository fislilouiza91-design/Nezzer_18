package com.uc.webview.base.klog;

import com.uc.webview.base.annotations.Reflection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class KLogHandler {
    public static void a(d dVar) {
        ILogger iLogger = ILogger.Instance.get();
        if (iLogger != null) {
            int i12 = dVar.f49207d;
            String str = dVar.f49208e;
            String str2 = "[" + String.valueOf(dVar.f49206c) + " " + dVar.f49204a + " " + dVar.f49205b + "] " + dVar.f49209f;
            Throwable th2 = dVar.f49210g;
            if (i12 == 1) {
                iLogger.i(str, str2, th2);
                return;
            }
            if (i12 == 2) {
                iLogger.w(str, str2, th2);
            } else if (i12 != 3) {
                iLogger.d(str, str2, th2);
            } else {
                iLogger.e(str, str2, th2);
            }
        }
    }

    @Reflection
    public static void postLogMessage(long j12, int i12, int i13, int i14, String str, String str2, Throwable th2) {
        d dVar = new d(j12, i12, i13, i14, str, str2, th2);
        if (c.f49201a) {
            a.a(dVar);
        }
    }
}
