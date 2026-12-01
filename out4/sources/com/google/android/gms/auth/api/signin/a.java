package com.google.android.gms.auth.api.signin;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class a extends com.google.android.gms.common.api.d<GoogleSignInOptions> {

    @VisibleForTesting
    public static int k = 1;

    public final synchronized int c() {
        int i;
        try {
            i = k;
            if (i == 1) {
                Context context = this.a;
                com.google.android.gms.common.h hVar = com.google.android.gms.common.h.d;
                int iB = hVar.b(12451000, context);
                if (iB == 0) {
                    i = 4;
                    k = 4;
                } else if (hVar.a(context, iB, null) != null || DynamiteModule.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    k = 2;
                } else {
                    i = 3;
                    k = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
