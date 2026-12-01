package com.aliexpress.android.aeflash.monitor;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943839982")) {
            iSurgeon.surgeon$dispatch("-1943839982", new Object[]{this, application});
            return;
        }
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111008734")) {
            iSurgeon.surgeon$dispatch("-2111008734", new Object[]{this, activity, bundle});
            return;
        }
        i.f(activity, "activity");
        try {
            com.aliexpress.android.aeflash.monitor.page.a aVar = com.aliexpress.android.aeflash.monitor.page.a.a;
            aVar.e(activity);
            aVar.b(activity, "onActivityCreated");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884902561")) {
            iSurgeon.surgeon$dispatch("1884902561", new Object[]{this, activity});
            return;
        }
        i.f(activity, "activity");
        try {
            com.aliexpress.android.aeflash.monitor.page.a aVar = com.aliexpress.android.aeflash.monitor.page.a.a;
            aVar.c(activity);
            aVar.b(activity, "onActivityDestroyed");
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133397274")) {
            iSurgeon.surgeon$dispatch("-133397274", new Object[]{this, activity});
        } else {
            i.f(activity, "activity");
            com.aliexpress.android.aeflash.monitor.page.a.a.b(activity, "onActivityStarted");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228849821")) {
            iSurgeon.surgeon$dispatch("-228849821", new Object[]{this, activity});
        } else {
            i.f(activity, "activity");
            com.aliexpress.android.aeflash.monitor.page.a.a.b(activity, "onActivityResumed");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136357639")) {
            iSurgeon.surgeon$dispatch("-2136357639", new Object[]{this, activity, bundle});
            return;
        }
        i.f(activity, "activity");
        i.f(bundle, "outState");
        com.aliexpress.android.aeflash.monitor.page.a.a.b(activity, "onActivitySaveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043105799")) {
            iSurgeon.surgeon$dispatch("-1043105799", new Object[]{this, activity});
        } else {
            i.f(activity, "activity");
            com.aliexpress.android.aeflash.monitor.page.a.a.b(activity, "onActivityStarted");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251937235")) {
            iSurgeon.surgeon$dispatch("-1251937235", new Object[]{this, activity});
            return;
        }
        i.f(activity, "activity");
        com.aliexpress.android.aeflash.monitor.page.a aVar = com.aliexpress.android.aeflash.monitor.page.a.a;
        aVar.d(activity);
        aVar.b(activity, "onActivityStopped");
    }
}
