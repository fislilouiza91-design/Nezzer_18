package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.AuthenticationTokenClaims;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k6 implements Runnable {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ z6 b;

    public k6(z6 z6Var, Bundle bundle) {
        this.b = z6Var;
        this.a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.b;
        z6Var.g();
        z6Var.h();
        Bundle bundle = this.a;
        String string = bundle.getString(AuthenticationTokenClaims.JSON_KEY_NAME);
        com.google.android.gms.common.internal.g.e(string);
        x4 x4Var = z6Var.a;
        if (!x4Var.g()) {
            p3 p3Var = x4Var.i;
            x4.k(p3Var);
            p3Var.n.a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        zzlk zzlkVar = new zzlk(string, 0L, null, "");
        try {
            s9 s9Var = x4Var.l;
            x4.i(s9Var);
            bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
            x4Var.s().l(new zzac(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), "", zzlkVar, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), s9Var.n0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
