package com.uc.webview.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class w {
    public static volatile SharedPreferences a;

    public static v a() {
        if (b() == null) {
            return null;
        }
        return new v();
    }

    public static SharedPreferences b() {
        Context context;
        if (a == null) {
            synchronized (w.class) {
                try {
                    if (a == null && (context = EnvInfo.getContext()) != null) {
                        a = context.getSharedPreferences("u4sdk_sp", 4);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static String a(String str, String str2) {
        SharedPreferences sharedPreferencesB = b();
        return sharedPreferencesB != null ? sharedPreferencesB.getString(str, str2) : str2;
    }

    public static int a(String str) {
        try {
            SharedPreferences sharedPreferencesB = b();
            if (sharedPreferencesB != null) {
                return sharedPreferencesB.getInt(str, 0);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static void a(int i, String str) {
        v vVarA = a();
        if (vVarA != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    vVarA.a.put(str, Integer.valueOf(i));
                }
                vVarA.a();
            } catch (Throwable unused) {
            }
        }
    }
}
