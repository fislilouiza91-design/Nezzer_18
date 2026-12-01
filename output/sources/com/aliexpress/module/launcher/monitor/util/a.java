package com.aliexpress.module.launcher.monitor.util;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import he.d;
import java.io.PrintStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f32218a = Log.isLoggable("PerfLogger", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f32219b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f32220c = 3;

    public static String a(String str) {
        return android.taobao.windvane.embed.a.c("PerfLogger::", str);
    }

    public static void b(String str, String str2, Object... objArr) {
        if (f32218a) {
            String strC = f32219b ? android.taobao.windvane.embed.a.c("PerfLogger::AePerfKeyInfo::", str) : a(str);
            PrintStream printStream = System.out;
            StringBuilder sbB = v.b(strC, ": ");
            sbB.append(d.a(str2, objArr));
            printStream.println(sbB.toString());
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        if (f32218a) {
            String strC = f32219b ? android.taobao.windvane.embed.a.c("PerfLogger::AePerfKeyInfo::", str) : a(str);
            PrintStream printStream = System.err;
            StringBuilder sbB = v.b(strC, ": ");
            sbB.append(d.a(str2, objArr));
            printStream.println(sbB.toString());
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (!f32218a || 3 < f32220c) {
            return;
        }
        System.out.println(a(str) + ": " + d.a(str2, objArr));
    }

    public static void e(String str, String str2, Object... objArr) {
        if (!f32218a || 2 < f32220c) {
            return;
        }
        System.out.println(a(str) + ": " + d.a(str2, objArr));
    }
}
