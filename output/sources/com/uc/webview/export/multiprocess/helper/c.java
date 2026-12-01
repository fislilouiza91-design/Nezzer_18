package com.uc.webview.export.multiprocess.helper;

import aq0.a0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f49349a;

    static {
        try {
            f49349a = Class.forName("android.util.Log").getDeclaredMethod("println", Integer.TYPE, String.class, String.class);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2, int i12) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        if (i12 == 4) {
            str3 = "I ";
        } else {
            str3 = i12 == 5 ? "W " : "  ";
        }
        String strB = a0.b(sb2, str3, str);
        if (i12 == 4 || i12 == 5) {
            i12 = 6;
        }
        Method method = f49349a;
        if (method != null) {
            try {
                method.invoke(null, Integer.valueOf(i12), strB, str2);
            } catch (Throwable unused) {
                f49349a = null;
            }
        }
    }
}
