package com.aliexpress.component.monitor.launch;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.monitor.impl.data.GlobalStats;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();

    @Nullable
    public static String e;

    @Nullable
    public e a;
    public int b;
    public long c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "864550000")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("864550000", new Object[]{this, str})).booleanValue();
            }
            return "com.aliexpress.module.navigation.DispatcherActivity".equals(str) || "com.aliexpress.module.navigation.HttpDispatcherActivity".equals(str) || "com.aliexpress.module.navigation.newtraffic.TrafficLandingActivity".equals(str);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700568630")) {
            iSurgeon.surgeon$dispatch("-700568630", new Object[]{this});
        } else {
            this.a = null;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707652323")) {
            iSurgeon.surgeon$dispatch("707652323", new Object[]{this});
        } else {
            AppLauncherMonitor.a.f(1, 0, InitSecurityBridge.BLANK_STRING);
            AppLauncherMonitor.a.f(2, 0, InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787202625")) {
            iSurgeon.surgeon$dispatch("-787202625", new Object[]{this});
        } else {
            AppLauncherMonitor.a.f(3, 0, InitSecurityBridge.BLANK_STRING);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@Nullable Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411299206")) {
            iSurgeon.surgeon$dispatch("411299206", new Object[]{this, activity, bundle});
            return;
        }
        String str = e;
        if (str == null) {
            e = activity == null ? null : activity.getClass().getName();
            com.aliexpress.module.launcher.monitor.util.a.b("AppLauncherLifeCycle", "onActivityCreated, " + ((Object) e) + ", cost: %s", new Object[]{Long.valueOf(com.aliexpress.module.launcher.monitor.util.b.a())});
        } else if (d.a(str)) {
            com.aliexpress.module.launcher.monitor.util.a.b("AppLauncherLifeCycle", "onActivityCreated, " + ((Object) (activity == null ? null : activity.getClass().getName())) + ", cost: %s", new Object[]{Long.valueOf(com.aliexpress.module.launcher.monitor.util.b.a())});
        }
        if (this.b == 0) {
            e eVar = new e(this.c);
            eVar.p(this);
            if (this.c == 0) {
                this.c = eVar.i();
            }
            l lVar = l.a;
            this.a = eVar;
            i.l(Long.valueOf(GlobalStats.launchStartTime), "launchStartTime: ");
        }
        e eVar2 = this.a;
        if (eVar2 != null) {
            eVar2.l(activity, activity != null ? activity.getIntent() : null);
        }
        this.b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005161795")) {
            iSurgeon.surgeon$dispatch("-1005161795", new Object[]{this, activity});
            return;
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.m(activity);
        }
        this.b--;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432372810")) {
            iSurgeon.surgeon$dispatch("432372810", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130153599")) {
            iSurgeon.surgeon$dispatch("130153599", new Object[]{this, activity});
            return;
        }
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        eVar.n(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@Nullable Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803111075")) {
            iSurgeon.surgeon$dispatch("-1803111075", new Object[]{this, activity, bundle});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684102379")) {
            iSurgeon.surgeon$dispatch("-684102379", new Object[]{this, activity});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@Nullable Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892933815")) {
            iSurgeon.surgeon$dispatch("-892933815", new Object[]{this, activity});
            return;
        }
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        eVar.o(activity);
    }
}
