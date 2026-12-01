package com.uc.webview.base;

import android.os.Process;
import com.uc.webview.base.annotations.Reflection;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class Log {
    private static volatile s a;
    private static volatile r b = new r();
    public static final /* synthetic */ int c = 0;

    private static void a(int i, String str, String str2, Throwable th) {
        com.uc.webview.base.klog.d dVar = new com.uc.webview.base.klog.d(System.currentTimeMillis(), com.uc.webview.base.klog.d.h, Process.myTid(), i, android.taobao.windvane.embed.a.c("ucbs.", str), str2, th);
        if (b != null) {
            b.a(dVar);
        }
        if (a != null) {
            a.getClass();
        }
        if (com.uc.webview.base.klog.c.a) {
            com.uc.webview.base.klog.a.a(dVar);
        }
    }

    @Reflection
    public static void d(String str, String str2) {
        d(str, str2, null);
    }

    @Reflection
    public static void e(String str, String str2) {
        e(str, str2, null);
    }

    @Reflection
    public static void i(String str, String str2) {
        i(str, str2, null);
    }

    @Reflection
    public static void rInfo(String str, String str2) {
        rInfo(str, str2, null);
    }

    @Reflection
    public static void w(String str, String str2) {
        w(str, str2, null);
    }

    @Reflection
    public static void d(String str, String str2, Throwable th) {
        a(1, str, str2, th);
    }

    @Reflection
    public static void e(String str, String str2, Throwable th) {
        a(3, str, str2, th);
    }

    @Reflection
    public static void i(String str, String str2, Throwable th) {
        a(1, str, str2, th);
    }

    @Reflection
    public static void rInfo(String str, String str2, Throwable th) {
        a(1, str, str2, th);
    }

    @Reflection
    public static void w(String str, String str2, Throwable th) {
        a(2, str, str2, th);
    }

    public static void a(StringBuilder sb) {
        synchronized (Log.class) {
            try {
                if (b == null) {
                    return;
                }
                LinkedList linkedListA = b.a();
                if (linkedListA != null) {
                    Iterator it = linkedListA.iterator();
                    while (it.hasNext()) {
                        sb.append(((com.uc.webview.base.klog.d) it.next()).toString());
                        sb.append("\n");
                    }
                }
                b = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(boolean z) {
        if (z && a == null) {
            a = new s();
        } else {
            if (z || a == null) {
                return;
            }
            a = null;
        }
    }
}
