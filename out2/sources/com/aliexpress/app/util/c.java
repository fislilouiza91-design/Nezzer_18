package com.aliexpress.app.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.impl.AdcActivity;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.launcher.BaseInitApplication;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;
    public static boolean c;

    @NotNull
    public static final c a = new c();
    public static final String d = AIProductDetailActivity.class.getName();
    public static final String e = AdcActivity.class.getName();

    @NotNull
    public static final a f = new a();

    public static final class a implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1876064430")) {
                iSurgeon.surgeon$dispatch("1876064430", new Object[]{this, activity, bundle});
                return;
            }
            i.f(activity, "activity");
            ISurgeon iSurgeon2 = $surgeonFlag;
            String name = InstrumentAPI.support(iSurgeon2, "360144624") ? (String) iSurgeon2.surgeon$dispatch("360144624", new Object[]{this, activity}) : activity.getClass().getName();
            if (activity instanceof FragmentActivity) {
                if ((!i.a(name, c.d) && !i.a(name, c.e)) || com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isMainOpened() || c.c) {
                    return;
                }
                c.c = true;
                d.a.c(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1937805973")) {
                iSurgeon.surgeon$dispatch("1937805973", new Object[]{this, activity});
            } else {
                i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-975492238")) {
                iSurgeon.surgeon$dispatch("-975492238", new Object[]{this, activity});
            } else {
                i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-563989929")) {
                iSurgeon.surgeon$dispatch("-563989929", new Object[]{this, activity});
                return;
            }
            i.f(activity, "activity");
            ISurgeon iSurgeon2 = $surgeonFlag;
            String name = InstrumentAPI.support(iSurgeon2, "360144624") ? (String) iSurgeon2.surgeon$dispatch("360144624", new Object[]{this, activity}) : activity.getClass().getName();
            if (activity instanceof FragmentActivity) {
                if (i.a(name, c.d) || i.a(name, c.e)) {
                    d.a.b();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "320827013")) {
                iSurgeon.surgeon$dispatch("320827013", new Object[]{this, activity, bundle});
            } else {
                i.f(activity, "activity");
                i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1378245907")) {
                iSurgeon.surgeon$dispatch("-1378245907", new Object[]{this, activity});
            } else {
                i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1587077343")) {
                iSurgeon.surgeon$dispatch("-1587077343", new Object[]{this, activity});
            } else {
                i.f(activity, "activity");
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643800449")) {
            iSurgeon.surgeon$dispatch("1643800449", new Object[]{this});
            return;
        }
        b = false;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        i.d(baseInitApplication, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
        baseInitApplication.unregisterActivityLifecycleCallbacks(f);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292454879")) {
            iSurgeon.surgeon$dispatch("1292454879", new Object[]{this});
        } else {
            if (b) {
                return;
            }
            b = true;
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            i.d(baseInitApplication, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
            baseInitApplication.registerActivityLifecycleCallbacks(f);
        }
    }
}
