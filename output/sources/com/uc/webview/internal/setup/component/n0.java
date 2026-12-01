package com.uc.webview.internal.setup.component;

import android.os.Process;
import android.util.Log;
import com.uc.webview.base.klog.KLogHandler;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class n0 {
    public static boolean a(int i12) {
        return i12 <= 3;
    }

    public static void a(String str, String str2, Object... objArr) {
        if (a(4)) {
            return;
        }
        if (objArr.length != 0) {
            str2 = String.format(Locale.getDefault(), str2, objArr);
        }
        Throwable thA = a(objArr);
        if (thA != null) {
            a(4, str, str2, thA);
        } else {
            a(4, str, str2, null);
        }
    }

    public static void a(int i12, String str, String str2, Throwable th2) {
        if (a(i12)) {
            return;
        }
        if (i12 != 99) {
            int i13 = i12 == 99 ? 2 : i12;
            l0.a(str, str2, i13);
            if (th2 != null) {
                l0.a(str, Log.getStackTraceString(th2), i13);
            }
        }
        if (com.uc.webview.base.klog.c.f49201a) {
            if (i12 == 99) {
                i12 = 4;
            }
            KLogHandler.postLogMessage(System.currentTimeMillis(), Process.myPid(), Process.myTid(), m0.f49554a[i12], str, str2, th2);
        }
    }

    public static Throwable a(Object[] objArr) {
        if (objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }
}
