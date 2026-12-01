package com.uc.webview.base;

import android.os.Process;
import com.uc.webview.base.annotations.Reflection;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class Log {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile s f49148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile r f49149b = new r();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f49150c = 0;

    private static void a(int i12, String str, String str2, Throwable th2) {
        com.uc.webview.base.klog.d dVar = new com.uc.webview.base.klog.d(System.currentTimeMillis(), com.uc.webview.base.klog.d.f49202h, Process.myTid(), i12, android.taobao.windvane.embed.a.c("ucbs.", str), str2, th2);
        if (f49149b != null) {
            f49149b.a(dVar);
        }
        if (f49148a != null) {
            f49148a.getClass();
        }
        if (com.uc.webview.base.klog.c.f49201a) {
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
    public static void d(String str, String str2, Throwable th2) {
        a(1, str, str2, th2);
    }

    @Reflection
    public static void e(String str, String str2, Throwable th2) {
        a(3, str, str2, th2);
    }

    @Reflection
    public static void i(String str, String str2, Throwable th2) {
        a(1, str, str2, th2);
    }

    @Reflection
    public static void rInfo(String str, String str2, Throwable th2) {
        a(1, str, str2, th2);
    }

    @Reflection
    public static void w(String str, String str2, Throwable th2) {
        a(2, str, str2, th2);
    }

    public static void a(StringBuilder sb2) {
        synchronized (Log.class) {
            try {
                if (f49149b == null) {
                    return;
                }
                LinkedList linkedListA = f49149b.a();
                if (linkedListA != null) {
                    Iterator it = linkedListA.iterator();
                    while (it.hasNext()) {
                        sb2.append(((com.uc.webview.base.klog.d) it.next()).toString());
                        sb2.append("\n");
                    }
                }
                f49149b = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void a(boolean z12) {
        if (z12 && f49148a == null) {
            f49148a = new s();
        } else {
            if (z12 || f49148a == null) {
                return;
            }
            f49148a = null;
        }
    }
}
