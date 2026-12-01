package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.firebase.messaging.Constants;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e6 implements Runnable {
    public final /* synthetic */ z6 a;

    public e6(z6 z6Var) {
        this.a = z6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y9 y9Var = this.a.l;
        x4 x4Var = y9Var.a;
        v4 v4Var = x4Var.j;
        x4.k(v4Var);
        v4Var.g();
        if (y9Var.b()) {
            boolean zC = y9Var.c();
            z6 z6Var = x4Var.p;
            d4 d4Var = x4Var.h;
            if (zC) {
                x4.i(d4Var);
                d4Var.u.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                bundle.putLong("_cc", 1L);
                x4.j(z6Var);
                z6Var.n(bundle, "auto", "_cmpx");
            } else {
                x4.i(d4Var);
                String strA = d4Var.u.a();
                if (TextUtils.isEmpty(strA)) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.g.a("Cache still valid but referrer not found");
                } else {
                    x4.i(d4Var);
                    long jA = d4Var.v.a() / 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jA - 1) * 3600000);
                    Object obj = pair.first;
                    String str2 = obj == null ? "app" : (String) obj;
                    x4.j(z6Var);
                    z6Var.n((Bundle) pair.second, str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN);
                }
                x4.i(d4Var);
                d4Var.u.b(null);
            }
            x4.i(d4Var);
            d4Var.v.b(0L);
        }
    }
}
