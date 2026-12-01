package com.uc.webview.export.multiprocess.helper;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f49350a = "u4proc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f49351b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f49352c = -1;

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

    public static void a(int i12, String str, String str2, Throwable th2) {
        if (f49351b || i12 > 3) {
            StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 16);
            if (f49352c > 0) {
                sb2.append('[');
                sb2.append(f49352c);
                sb2.append("] ");
            }
            sb2.append(str);
            sb2.append(' ');
            sb2.append(str2);
            c.a(f49350a, sb2.toString(), i12);
            if (th2 != null) {
                c.a(f49350a, Log.getStackTraceString(th2), i12);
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
