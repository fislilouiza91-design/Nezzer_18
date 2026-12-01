package com.uc.webview.base;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile SharedPreferences f49275a;

    public static v a() {
        if (b() == null) {
            return null;
        }
        return new v();
    }

    public static SharedPreferences b() {
        Context context;
        if (f49275a == null) {
            synchronized (w.class) {
                try {
                    if (f49275a == null && (context = EnvInfo.getContext()) != null) {
                        f49275a = context.getSharedPreferences("u4sdk_sp", 4);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f49275a;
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

    public static void a(int i12, String str) {
        v vVarA = a();
        if (vVarA != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    vVarA.f49274a.put(str, Integer.valueOf(i12));
                }
                vVarA.a();
            } catch (Throwable unused) {
            }
        }
    }
}
