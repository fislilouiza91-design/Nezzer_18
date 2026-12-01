package com.braintreepayments.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile e0 f41109b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f41110a;

    @VisibleForTesting
    public e0(SharedPreferences sharedPreferences) {
        this.f41110a = sharedPreferences;
    }

    public static e0 a(Context context) {
        if (f41109b == null) {
            synchronized (e0.class) {
                try {
                    if (f41109b == null) {
                        f41109b = new e0(context.getSharedPreferences("com.braintreepayments.api.SHARED_PREFERENCES", 0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f41109b;
    }
}
