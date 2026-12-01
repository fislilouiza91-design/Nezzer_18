package com.aidc.immortal;

import com.taobao.analysis.v3.Constants;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class KLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f8350a;

    public enum Level {
        V,
        D,
        I,
        W,
        E,
        L
    }

    static {
        try {
            f8350a = true;
        } catch (Exception unused) {
            f8350a = false;
        }
    }

    public static String a(String str, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= objArr.length) {
                break;
            }
            sb2.append(" ");
            Object obj = objArr[i12];
            Object obj2 = objArr[i13];
            StringBuilder sb3 = new StringBuilder();
            if (obj == null) {
                obj = "";
            }
            sb3.append(obj);
            sb3.append(Constants.Symbol.COLON);
            if (obj2 == null) {
                obj2 = "";
            }
            sb3.append(obj2);
            sb2.append(sb3.toString());
            i12 += 2;
        }
        if (i12 == objArr.length - 1) {
            sb2.append(" ");
            sb2.append(objArr[i12]);
        }
        return sb2.toString();
    }

    public static String b(String str) {
        return android.taobao.windvane.embed.a.c("Immortal.", str);
    }

    public static void c(String str, String str2, Object... objArr) {
        if (f(Level.D)) {
            if (f8350a) {
                AdapterForTLog.logd(b(str), a(str2, objArr));
            } else {
                b(str);
                a(str2, objArr);
            }
        }
    }

    public static void d(String str, String str2, Throwable th2, Object... objArr) {
        if (f(Level.E)) {
            if (f8350a) {
                AdapterForTLog.loge(b(str), a(str2, objArr), th2);
            } else {
                b(str);
                a(str2, objArr);
            }
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (f(Level.E)) {
            if (f8350a) {
                AdapterForTLog.loge(b(str), a(str2, objArr));
            } else {
                b(str);
                a(str2, objArr);
            }
        }
    }

    public static boolean f(Level level) {
        if (!f8350a) {
            return true;
        }
        Level levelValueOf = Level.L;
        try {
            levelValueOf = Level.valueOf(AdapterForTLog.getLogLevel());
        } catch (Exception unused) {
        }
        return level.ordinal() >= levelValueOf.ordinal();
    }
}
