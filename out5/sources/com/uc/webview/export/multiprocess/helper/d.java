package com.uc.webview.export.multiprocess.helper;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d {
    public static String a = "u4proc";
    public static boolean b = false;
    public static int c = -1;

    public static String a(String str, Object... objArr) {
        try {
            return objArr.length != 0 ? String.format(Locale.getDefault(), str, objArr) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        String strA = a(str2, objArr);
        Throwable thA = a(objArr);
        if (thA != null) {
            a(4, str, strA, thA);
        } else {
            a(4, str, strA, null);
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

    public static void a(int i, String str, String str2, Throwable th) {
        if (b || i > 3) {
            StringBuilder sb = new StringBuilder(str2.length() + str.length() + 16);
            if (c > 0) {
                sb.append('[');
                sb.append(c);
                sb.append("] ");
            }
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            c.a(a, sb.toString(), i);
            if (th != null) {
                c.a(a, Log.getStackTraceString(th), i);
            }
        }
    }

    public static void a(String str, String str2, Object... objArr) {
        String strA = a(str2, objArr);
        Throwable thA = a(objArr);
        if (thA != null) {
            a(6, str, strA, thA);
        } else {
            a(6, str, strA, null);
        }
    }
}
