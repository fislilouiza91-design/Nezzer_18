package com.uc.webview.export.multiprocess.helper;

import aq0.a0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class c {
    public static Method a;

    static {
        try {
            a = Class.forName("android.util.Log").getDeclaredMethod("println", Integer.TYPE, String.class, String.class);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2, int i) {
        String str3;
        StringBuilder sb = new StringBuilder();
        if (i == 4) {
            str3 = "I ";
        } else {
            str3 = i == 5 ? "W " : "  ";
        }
        String strB = a0.b(sb, str3, str);
        if (i == 4 || i == 5) {
            i = 6;
        }
        Method method = a;
        if (method != null) {
            try {
                method.invoke(null, Integer.valueOf(i), strB, str2);
            } catch (Throwable unused) {
                a = null;
            }
        }
    }
}
