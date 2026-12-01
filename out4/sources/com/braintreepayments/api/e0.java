package com.braintreepayments.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 {
    public static volatile e0 b;
    public final SharedPreferences a;

    @VisibleForTesting
    public e0(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public static e0 a(Context context) {
        if (b == null) {
            synchronized (e0.class) {
                try {
                    if (b == null) {
                        b = new e0(context.getSharedPreferences("com.braintreepayments.api.SHARED_PREFERENCES", 0));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }
}
