package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.AuthenticationTokenClaims;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j6(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z6 z6Var = (z6) this.c;
                z6Var.g();
                z6Var.h();
                Bundle bundle = (Bundle) this.b;
                String string = bundle.getString(AuthenticationTokenClaims.JSON_KEY_NAME);
                String string2 = bundle.getString(FirebaseAnalytics.Param.ORIGIN);
                com.google.android.gms.common.internal.g.e(string);
                com.google.android.gms.common.internal.g.e(string2);
                com.google.android.gms.common.internal.g.i(bundle.get("value"));
                x4 x4Var = z6Var.a;
                boolean zG = x4Var.g();
                s9 s9Var = x4Var.l;
                if (!zG) {
                    p3 p3Var = x4Var.i;
                    x4.k(p3Var);
                    p3Var.n.a("Conditional property not set since app measurement is disabled");
                    return;
                }
                zzlk zzlkVar = new zzlk(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
                try {
                    x4.i(s9Var);
                    bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                    zzau zzauVarN0 = s9Var.n0(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true);
                    x4.i(s9Var);
                    bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                    zzau zzauVarN1 = s9Var.n0(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true);
                    x4.i(s9Var);
                    bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID);
                    x4Var.s().l(new zzac(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), string2, zzlkVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), zzauVarN1, bundle.getLong("trigger_timeout"), zzauVarN0, bundle.getLong("time_to_live"), s9Var.n0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true)));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            default:
                synchronized (((wl1.f) this.c).c) {
                    ((wl1.f) this.c).a.onSuccess((TResult) ((wl1.g) this.b).b());
                    break;
                }
                return;
        }
    }
}
