package com.braintreepayments.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class VenmoLifecycleObserver implements androidx.lifecycle.v {

    @VisibleForTesting
    public y2 a;

    @VisibleForTesting
    public androidx.activity.result.g b;

    @VisibleForTesting
    public androidx.activity.result.e c;

    public class a implements androidx.activity.result.a<b3> {
        public a() {
        }

        public final void c(Object obj) {
            b3 b3Var = (b3) obj;
            y2 y2Var = VenmoLifecycleObserver.this.a;
            y2Var.getClass();
            BraintreeException braintreeException = b3Var.a;
            z zVar = y2Var.a;
            if (braintreeException == null) {
                String str = y2Var.f;
                String str2 = y2Var.g;
                boolean zBooleanValue = y2Var.h.booleanValue();
                zVar.getClass();
                zVar.b(new r(zVar, "pay-with-venmo.app-switch.success", str, str2, zBooleanValue));
                zVar.b(new u2(y2Var, b3Var));
                return;
            }
            if (braintreeException instanceof UserCanceledException) {
                String str3 = y2Var.f;
                String str4 = y2Var.g;
                boolean zBooleanValue2 = y2Var.h.booleanValue();
                zVar.getClass();
                com.aliexpress.framework.base.a.b(zVar, "pay-with-venmo.app-switch.canceled", str3, str4, zBooleanValue2);
            }
            y2Var.c(b3Var.a);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ FragmentActivity a;

        public b(FragmentActivity fragmentActivity) {
            this.a = fragmentActivity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VenmoLifecycleObserver venmoLifecycleObserver = VenmoLifecycleObserver.this;
            z zVar = venmoLifecycleObserver.a.a;
            FragmentActivity fragmentActivity = this.a;
            k0 k0VarB = zVar.h.b(fragmentActivity);
            k0 k0VarA = (k0VarB == null || k0VarB.c.b != 13488) ? null : venmoLifecycleObserver.a.a.a(fragmentActivity);
            k0 k0VarC = venmoLifecycleObserver.a.a.h.c(fragmentActivity);
            if (k0VarC != null && k0VarC.c.b == 13488) {
                f0 f0Var = venmoLifecycleObserver.a.a.h;
                k0 k0VarC2 = f0Var.c(fragmentActivity);
                if (k0VarC2 != null) {
                    Context applicationContext = fragmentActivity.getApplicationContext();
                    f0Var.b.getClass();
                    c2.a(applicationContext, "browserSwitch.result");
                    c2.a(applicationContext, "browserSwitch.request");
                }
                k0VarA = k0VarC2;
            }
            if (k0VarA != null) {
                y2 y2Var = venmoLifecycleObserver.a;
                y2Var.j = k0VarA;
                if (y2Var.e != null) {
                    y2Var.b(k0VarA);
                }
            }
        }
    }

    public final void r(@NonNull androidx.lifecycle.x xVar, @NonNull Lifecycle.Event event) {
        FragmentActivity activity;
        if (event == Lifecycle.Event.ON_CREATE) {
            this.c = this.b.c("com.braintreepayments.api.Venmo.RESULT", xVar, new m2(), new a());
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            if (xVar instanceof FragmentActivity) {
                activity = (FragmentActivity) xVar;
            } else {
                activity = xVar instanceof Fragment ? ((Fragment) xVar).getActivity() : null;
            }
            if (activity != null) {
                new Handler(Looper.getMainLooper()).post(new b(activity));
            }
        }
    }
}
