package com.alibaba.aliexpresshd.home.ui;

import androidx.p002lifecycle.z0;
import com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.GlobalHouyiMainPageViewModel;
import com.aliexpress.component.monitor.launch.AppLauncherMonitor;
import com.aliexpress.service.eventcenter.EventCenter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class SplashPresenter$initSplashUIController$1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f8495b;

    public SplashPresenter$initSplashUIController$1(MainActivity mainActivity, u0 u0Var) {
        this.f8494a = mainActivity;
        this.f8495b = u0Var;
    }

    public final void a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1778025543")) {
            iSurgeon.surgeon$dispatch("1778025543", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            b.b.b("home_splash_motion_end_event", 1002, EventCenter.b());
        }
        eq0.a aVar = this.f8494a;
        new z0(aVar).a(GlobalHouyiMainPageViewModel.class).getScreenAnimated().m(Boolean.FALSE);
        new z0(aVar).a(com.aliexpress.android.home.base.vm.c.class).O0().m(Boolean.TRUE);
        u0 u0Var = this.f8495b;
        MainActivity mainActivity = u0Var.f8559d;
        if (mainActivity != null) {
            mainActivity.updateStatusBarState();
        }
        TabBarDecoratorDelegate tabBarDecoratorDelegate = u0Var.f8558c;
        if (tabBarDecoratorDelegate != null) {
            tabBarDecoratorDelegate.o();
        }
        com.aliexpress.android.aeflash.utils.b.d(new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.ui.SplashPresenter$initSplashUIController$1$onEnd$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke() {
                m188invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m188invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "156567620")) {
                    iSurgeon2.surgeon$dispatch("156567620", new Object[]{this});
                } else {
                    AppLauncherMonitor.g(5);
                }
            }
        });
        com.alibaba.aliexpresshd.home.splash.a0 a0Var = u0Var.f8556a;
        if (a0Var != null) {
            a0Var.R();
        }
        b.b.b("global_splash_animation_end_event", 1000, EventCenter.b());
        com.alibaba.aliexpresshd.home.splash.a0.O.c().set(false);
    }
}
