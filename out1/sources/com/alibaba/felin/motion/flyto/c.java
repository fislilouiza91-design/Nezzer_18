package com.alibaba.felin.motion.flyto;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    public static final boolean a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Throwable unused) {
        }
    }

    public static float b(float f10, float f11, float f12) {
        float f13 = f11 - 0.0f;
        float f14 = (f10 / f12) - 1.0f;
        float f15 = (((f14 * f14 * f14) + 1.0f) * f13) + 0.0f;
        if (f13 > 0.0f && f15 > f11) {
            f15 = f11;
        }
        return (f13 >= 0.0f || f15 >= f11) ? f15 : f11;
    }
}
