package com.aliexpress.module.traffic;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a0 implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f38565a;

    public a0(b0 b0Var) {
        this.f38565a = b0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678676755")) {
            iSurgeon.surgeon$dispatch("1678676755", new Object[]{this, activity, bundle});
        } else {
            this.f38565a.f38580b.incrementAndGet();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648127376")) {
            iSurgeon.surgeon$dispatch("1648127376", new Object[]{this, activity});
            return;
        }
        b0 b0Var = this.f38565a;
        if (b0Var.f38582d == activity) {
            b0Var.f38580b.decrementAndGet();
            b0Var.f38582d = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202462633")) {
            iSurgeon.surgeon$dispatch("-202462633", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925091346")) {
            iSurgeon.surgeon$dispatch("1925091346", new Object[]{this, activity});
        } else {
            this.f38565a.f38582d = activity;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457339222")) {
            iSurgeon.surgeon$dispatch("-457339222", new Object[]{this, activity, bundle});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1110835368")) {
            iSurgeon.surgeon$dispatch("1110835368", new Object[]{this, activity});
        } else {
            this.f38565a.f38581c++;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902003932")) {
            iSurgeon.surgeon$dispatch("902003932", new Object[]{this, activity});
        } else {
            this.f38565a.f38581c--;
        }
    }
}
