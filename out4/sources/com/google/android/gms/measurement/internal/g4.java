package com.google.android.gms.measurement.internal;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g4 {
    public final x4 a;

    public g4(m9 m9Var) {
        this.a = m9Var.l;
    }

    @VisibleForTesting
    public final boolean a() {
        x4 x4Var = this.a;
        try {
            gi1.b bVarA = gi1.c.a(x4Var.a);
            if (bVarA != null) {
                return bVarA.b(128, "com.android.vending").versionCode >= 80837300;
            }
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.n.b(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
