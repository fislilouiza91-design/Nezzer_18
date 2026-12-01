package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f44220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44221c;

    public /* synthetic */ j6(Object obj, Object obj2, int i12) {
        this.f44219a = i12;
        this.f44221c = obj;
        this.f44220b = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44219a) {
            case 0:
                z6 z6Var = (z6) this.f44221c;
                z6Var.g();
                z6Var.h();
                Bundle bundle = (Bundle) this.f44220b;
                String string = bundle.getString("name");
                String string2 = bundle.getString(FirebaseAnalytics.Param.ORIGIN);
                com.google.android.gms.common.internal.g.e(string);
                com.google.android.gms.common.internal.g.e(string2);
                com.google.android.gms.common.internal.g.i(bundle.get("value"));
                x4 x4Var = z6Var.f44415a;
                boolean zG = x4Var.g();
                s9 s9Var = x4Var.f44633l;
                if (!zG) {
                    p3 p3Var = x4Var.f44630i;
                    x4.k(p3Var);
                    p3Var.f44412n.a("Conditional property not set since app measurement is disabled");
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
                synchronized (((wl1.f) this.f44221c).f72222c) {
                    ((wl1.f) this.f44221c).f72220a.onSuccess((TResult) ((wl1.g) this.f44220b).b());
                    break;
                }
                return;
        }
    }
}
