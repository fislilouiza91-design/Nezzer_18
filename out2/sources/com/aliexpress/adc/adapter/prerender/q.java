package com.aliexpress.adc.adapter.prerender;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final q a = new q();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @Nullable
    public static a d;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1868149045")) {
                iSurgeon.surgeon$dispatch("1868149045", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-263258322")) {
                iSurgeon.surgeon$dispatch("-263258322", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "419999097")) {
                iSurgeon.surgeon$dispatch("419999097", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-253431504")) {
                iSurgeon.surgeon$dispatch("-253431504", new Object[]{this, activity});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            q qVar = q.a;
            q.a(activity, this.a, this.b);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "563800652")) {
                iSurgeon.surgeon$dispatch("563800652", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
                kotlin.jvm.internal.i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1067687482")) {
                iSurgeon.surgeon$dispatch("-1067687482", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(@NotNull Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1276518918")) {
                iSurgeon.surgeon$dispatch("-1276518918", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }
    }

    public static final void a(Activity activity, String str, String str2) {
        boolean zA = false;
        q qVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99498217")) {
            iSurgeon.surgeon$dispatch("99498217", new Object[]{qVar, activity, str, str2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "95442514")) {
            zA = ((Boolean) iSurgeon2.surgeon$dispatch("95442514", new Object[]{qVar, activity})).booleanValue();
        } else {
            try {
                if (activity instanceof AEBasicActivity) {
                    zA = kotlin.jvm.internal.i.a(((AEBasicActivity) activity).getPage(), "Home");
                } else {
                    Result.constructor-impl(kotlin.l.a);
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        com.aliexpress.adc.utils.d.p("start checkPreRender, isHomePage = " + zA);
        if (zA) {
            try {
                AtomicBoolean atomicBoolean = c;
                if (atomicBoolean.get()) {
                    return;
                }
                com.aliexpress.adc.config.d.a aVarS = com.aliexpress.adc.config.d.d.s();
                if (aVarS != null && aVarS.a()) {
                    com.aliexpress.adc.utils.d.p("checkPreRender fail , duringStartDelayTime = true");
                    return;
                }
                f fVar = f.a;
                boolean zC = fVar.c(str);
                com.aliexpress.adc.utils.d.p("checkPreRender, activityId = " + str + " , enableTabPreRender = " + zC);
                if (zC) {
                    atomicBoolean.set(true);
                    fVar.f(str2);
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = d;
                    if (activityLifecycleCallbacks != null) {
                        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                        if (baseInitApplication != null) {
                            baseInitApplication.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                        }
                        d = null;
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        com.aliexpress.adc.config.d.a aVarS;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "560163381")) {
            iSurgeon.surgeon$dispatch("560163381", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "activityId");
        kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
        com.aliexpress.adc.config.d dVar = com.aliexpress.adc.config.d.d;
        if (dVar.c("enable_compensate_prerender", false) && (aVarS = dVar.s()) != null && aVarS.a() && b.compareAndSet(false, true)) {
            try {
                a aVar = new a(str, str2);
                d = aVar;
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                if (baseInitApplication != null) {
                    baseInitApplication.registerActivityLifecycleCallbacks(aVar);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }
}
