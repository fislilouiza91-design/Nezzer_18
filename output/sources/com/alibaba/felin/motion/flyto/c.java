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

    public static float b(float f12, float f13, float f14) {
        float f15 = f13 - 0.0f;
        float f16 = (f12 / f14) - 1.0f;
        float f17 = (((f16 * f16 * f16) + 1.0f) * f15) + 0.0f;
        if (f15 > 0.0f && f17 > f13) {
            f17 = f13;
        }
        return (f15 >= 0.0f || f17 >= f13) ? f17 : f13;
    }
}
