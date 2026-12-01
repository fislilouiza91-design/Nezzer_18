package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.internal.measurement.zzpb;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@TargetApi(14)
@MainThread
@VisibleForTesting
public final class y6 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ z6 a;

    public y6(z6 z6Var) {
        this.a = z6Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Uri uri;
        String stringExtra;
        String str;
        boolean z;
        x4 x4Var = this.a.a;
        try {
            try {
                p3 p3Var = x4Var.i;
                x4.k(p3Var);
                p3Var.n.a(Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_CREATED);
                Intent intent = activity.getIntent();
                if (intent == null) {
                    return;
                }
                zzpb.zzc();
                Uri data = null;
                if (x4Var.g.o(null, g3.y0)) {
                    Uri data2 = intent.getData();
                    if (data2 == null || !data2.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                            }
                        }
                    } else {
                        uri = data2;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        x4.i(x4Var.l);
                        stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                        if (!"android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) {
                            str = "gs";
                        } else {
                            str = "auto";
                        }
                        String str2 = str;
                        String queryParameter = uri.getQueryParameter("referrer");
                        if (bundle == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        v4 v4Var = x4Var.j;
                        x4.k(v4Var);
                        v4Var.o(new x6(this, z, uri, str2, queryParameter));
                        return;
                    }
                    return;
                }
                data = intent.getData();
                uri = data;
                if (uri != null) {
                    x4.i(x4Var.l);
                    stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    if ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra)) {
                        str = "gs";
                    } else {
                        str = "gs";
                    }
                    String str3 = str;
                    String queryParameter2 = uri.getQueryParameter("referrer");
                    if (bundle == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    v4 v4Var2 = x4Var.j;
                    x4.k(v4Var2);
                    v4Var2.o(new x6(this, z, uri, str3, queryParameter2));
                    return;
                }
                return;
            } catch (RuntimeException e) {
                p3 p3Var2 = x4Var.i;
                x4.k(p3Var2);
                p3Var2.f.b(e, "Throwable caught in onActivityCreated");
                return;
            }
        } finally {
            l7 l7Var = x4Var.o;
            x4.j(l7Var);
            l7Var.o(activity, bundle);
        }
        l7 l7Var2 = x4Var.o;
        x4.j(l7Var2);
        l7Var2.o(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        l7 l7Var = this.a.a.o;
        x4.j(l7Var);
        synchronized (l7Var.l) {
            try {
                if (activity == l7Var.g) {
                    l7Var.g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (l7Var.a.g.p()) {
            l7Var.f.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(Activity activity) {
        l7 l7Var = this.a.a.o;
        x4.j(l7Var);
        synchronized (l7Var.l) {
            l7Var.k = false;
            l7Var.h = true;
        }
        l7Var.a.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l7Var.a.g.p()) {
            f7 f7VarP = l7Var.p(activity);
            l7Var.d = l7Var.c;
            l7Var.c = null;
            v4 v4Var = l7Var.a.j;
            x4.k(v4Var);
            v4Var.o(new j7(l7Var, f7VarP, jElapsedRealtime));
        } else {
            l7Var.c = null;
            v4 v4Var2 = l7Var.a.j;
            x4.k(v4Var2);
            v4Var2.o(new y0(l7Var, jElapsedRealtime, 1));
        }
        x8 x8Var = this.a.a.k;
        x4.j(x8Var);
        x8Var.a.n.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        v4 v4Var3 = x8Var.a.j;
        x4.k(v4Var3);
        v4Var3.o(new q8(x8Var, jElapsedRealtime2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(Activity activity) {
        x8 x8Var = this.a.a.k;
        x4.j(x8Var);
        x8Var.a.n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        v4 v4Var = x8Var.a.j;
        x4.k(v4Var);
        v4Var.o(new p8(x8Var, jElapsedRealtime));
        l7 l7Var = this.a.a.o;
        x4.j(l7Var);
        synchronized (l7Var.l) {
            l7Var.k = true;
            if (activity != l7Var.g) {
                synchronized (l7Var.l) {
                    l7Var.g = activity;
                    l7Var.h = false;
                }
                if (l7Var.a.g.p()) {
                    l7Var.i = null;
                    v4 v4Var2 = l7Var.a.j;
                    x4.k(v4Var2);
                    v4Var2.o(new k7(l7Var));
                }
            }
        }
        if (!l7Var.a.g.p()) {
            l7Var.c = l7Var.i;
            v4 v4Var3 = l7Var.a.j;
            x4.k(v4Var3);
            v4Var3.o(new i7(l7Var, 0));
            return;
        }
        l7Var.q(activity, l7Var.p(activity), false);
        z1 z1VarM = l7Var.a.m();
        z1VarM.a.n.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        v4 v4Var4 = z1VarM.a.j;
        x4.k(v4Var4);
        v4Var4.o(new y0(z1VarM, jElapsedRealtime2, 0));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        f7 f7Var;
        l7 l7Var = this.a.a.o;
        x4.j(l7Var);
        if (!l7Var.a.g.p() || bundle == null || (f7Var = (f7) l7Var.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(ProtocolConst.KEY_ID, f7Var.c);
        bundle2.putString(AuthenticationTokenClaims.JSON_KEY_NAME, f7Var.a);
        bundle2.putString("referrer_name", f7Var.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
