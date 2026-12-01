package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzra;
import com.google.firebase.messaging.Constants;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x6 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ y6 e;

    public x6(y6 y6Var, boolean z, Uri uri, String str, String str2) {
        this.e = y6Var;
        this.a = z;
        this.b = uri;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleK0;
        CharSequence charSequence;
        Uri uri = this.b;
        String str = this.d;
        z6 z6Var = this.e.a;
        x4 x4Var = z6Var.a;
        z6Var.g();
        try {
            s9 s9Var = x4Var.l;
            x4.i(s9Var);
            zzra.zzc();
            f fVar = x4Var.g;
            f3 f3Var = g3.q0;
            boolean zO = fVar.o(null, f3Var);
            if (TextUtils.isEmpty(str)) {
                bundleK0 = null;
            } else {
                if (!str.contains("gclid") && !str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_id") && !str.contains("dclid") && !str.contains("srsltid")) {
                    if (zO && str.contains("sfmc_id")) {
                        zO = true;
                    }
                    p3 p3Var = s9Var.a.i;
                    x4.k(p3Var);
                    p3Var.m.a("Activity created with data 'referrer' without required params");
                    bundleK0 = null;
                }
                bundleK0 = s9Var.k0(Uri.parse("https://google.com/search?".concat(str)), zO);
                if (bundleK0 != null) {
                    bundleK0.putString("_cis", "referrer");
                }
            }
            String str2 = this.c;
            y9 y9Var = z6Var.l;
            if (this.a) {
                s9 s9Var2 = x4Var.l;
                x4.i(s9Var2);
                zzra.zzc();
                charSequence = "utm_source";
                Bundle bundleK1 = s9Var2.k0(uri, x4Var.g.o(null, f3Var));
                if (bundleK1 != null) {
                    bundleK1.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                    if (!bundleK1.containsKey("gclid") && bundleK0 != null && bundleK0.containsKey("gclid")) {
                        bundleK1.putString("_cer", "gclid=" + bundleK0.getString("gclid"));
                    }
                    z6Var.n(bundleK1, str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN);
                    y9Var.a(bundleK1, str2);
                }
            } else {
                charSequence = "utm_source";
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            p3 p3Var2 = x4Var.i;
            x4.k(p3Var2);
            p3Var2.m.b(str, "Activity created with referrer");
            if (x4Var.g.o(null, g3.a0)) {
                if (bundleK0 != null) {
                    z6Var.n(bundleK0, str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN);
                    y9Var.a(bundleK0, str2);
                } else {
                    p3 p3Var3 = x4Var.i;
                    x4.k(p3Var3);
                    p3Var3.m.b(str, "Referrer does not contain valid parameters");
                }
                x4Var.n.getClass();
                z6Var.v("auto", "_ldl", null, true, System.currentTimeMillis());
                return;
            }
            if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains(charSequence) && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                p3 p3Var4 = x4Var.i;
                x4.k(p3Var4);
                p3Var4.m.a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                x4Var.n.getClass();
                z6Var.v("auto", "_ldl", str, true, System.currentTimeMillis());
            }
        } catch (RuntimeException e) {
            p3 p3Var5 = x4Var.i;
            x4.k(p3Var5);
            p3Var5.f.b(e, "Throwable caught in handleReferrerForOnActivityCreated");
        }
    }
}
