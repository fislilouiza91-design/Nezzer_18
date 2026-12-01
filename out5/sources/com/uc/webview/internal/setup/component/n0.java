package com.uc.webview.internal.setup.component;

import android.os.Process;
import android.util.Log;
import com.uc.webview.base.klog.KLogHandler;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class n0 {
    public static boolean a(int i) {
        return i <= 3;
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

    public static void a(int i, String str, String str2, Throwable th) {
        if (a(i)) {
            return;
        }
        if (i != 99) {
            int i2 = i == 99 ? 2 : i;
            l0.a(str, str2, i2);
            if (th != null) {
                l0.a(str, Log.getStackTraceString(th), i2);
            }
        }
        if (com.uc.webview.base.klog.c.a) {
            if (i == 99) {
                i = 4;
            }
            KLogHandler.postLogMessage(System.currentTimeMillis(), Process.myPid(), Process.myTid(), m0.a[i], str, str2, th);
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
