package com.aidc.immortal;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class KLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f6246a;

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
            f6246a = true;
        } catch (Exception unused) {
            f6246a = false;
        }
    }

    public static String a(String str, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= objArr.length) {
                break;
            }
            sb2.append(" ");
            Object obj = objArr[i10];
            Object obj2 = objArr[i11];
            StringBuilder sb3 = new StringBuilder();
            if (obj == null) {
                obj = CodeInputView.EMPTY_TEXT;
            }
            sb3.append(obj);
            sb3.append(":");
            if (obj2 == null) {
                obj2 = CodeInputView.EMPTY_TEXT;
            }
            sb3.append(obj2);
            sb2.append(sb3.toString());
            i10 += 2;
        }
        if (i10 == objArr.length - 1) {
            sb2.append(" ");
            sb2.append(objArr[i10]);
        }
        return sb2.toString();
    }

    public static String b(String str) {
        return android.taobao.windvane.embed.a.c("Immortal.", str);
    }

    public static void c(String str, String str2, Object... objArr) {
        if (f(Level.D)) {
            if (f6246a) {
                AdapterForTLog.logd(b(str), a(str2, objArr));
            } else {
                b(str);
                a(str2, objArr);
            }
        }
    }

    public static void d(String str, String str2, Throwable th2, Object... objArr) {
        if (f(Level.E)) {
            if (f6246a) {
                AdapterForTLog.loge(b(str), a(str2, objArr), th2);
            } else {
                b(str);
                a(str2, objArr);
            }
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (f(Level.E)) {
            if (f6246a) {
                AdapterForTLog.loge(b(str), a(str2, objArr));
            } else {
                b(str);
                a(str2, objArr);
            }
        }
    }

    public static boolean f(Level level) {
        if (!f6246a) {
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
