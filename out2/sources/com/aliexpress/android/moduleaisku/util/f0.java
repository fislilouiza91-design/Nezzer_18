package com.aliexpress.android.moduleaisku.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f0 implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ DetailLayoutStateTracker a;

    public f0(DetailLayoutStateTracker detailLayoutStateTracker) {
        this.a = detailLayoutStateTracker;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-598148243")) {
            iSurgeon.surgeon$dispatch("-598148243", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830281738")) {
            iSurgeon.surgeon$dispatch("-1830281738", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591838287")) {
            iSurgeon.surgeon$dispatch("-591838287", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "pausedActivity");
        DetailLayoutStateTracker detailLayoutStateTracker = this.a;
        if (activity == detailLayoutStateTracker.a) {
            detailLayoutStateTracker.u = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1555619336")) {
            iSurgeon.surgeon$dispatch("-1555619336", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "resumedActivity");
        DetailLayoutStateTracker detailLayoutStateTracker = this.a;
        if (activity == detailLayoutStateTracker.a) {
            detailLayoutStateTracker.u = true;
            if (detailLayoutStateTracker.t) {
                DetailLayoutStateTracker.h(detailLayoutStateTracker);
                return;
            }
            return;
        }
        if (detailLayoutStateTracker.t || !detailLayoutStateTracker.r) {
            return;
        }
        detailLayoutStateTracker.q++;
        DetailLayoutStateTracker.g(detailLayoutStateTracker);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233964676")) {
            iSurgeon.surgeon$dispatch("1233964676", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            kotlin.jvm.internal.i.f(bundle, "outState");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1925091982")) {
            iSurgeon.surgeon$dispatch("1925091982", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "startedActivity");
        DetailLayoutStateTracker detailLayoutStateTracker = this.a;
        if (activity == detailLayoutStateTracker.a || detailLayoutStateTracker.t || !detailLayoutStateTracker.r) {
            return;
        }
        detailLayoutStateTracker.q++;
        DetailLayoutStateTracker.g(detailLayoutStateTracker);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716260546")) {
            iSurgeon.surgeon$dispatch("1716260546", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }
}
