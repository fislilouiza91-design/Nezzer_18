package com.alibaba.aliexpresshd.home.ui;

import android.content.Intent;
import android.os.Build;
import androidx.p002lifecycle.z0;
import com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.launcher.common.api.switches.LocalSwitches;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpresshd.home.splash.a0 f8556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public TabBarDecoratorDelegate f8558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public MainActivity f8559d;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891208351")) {
            iSurgeon.surgeon$dispatch("-891208351", new Object[]{this});
            return;
        }
        com.alibaba.aliexpresshd.home.splash.a0 a0Var = this.f8556a;
        if (a0Var == null) {
            return;
        }
        a0Var.R();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "447119950")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("447119950", new Object[]{this})).booleanValue();
        }
        return x40.e.a.e() && Build.VERSION.SDK_INT <= 24;
    }

    @Nullable
    public final SplashScreen.Screen c(@NotNull MainActivity mainActivity, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614902996")) {
            return (SplashScreen.Screen) iSurgeon.surgeon$dispatch("-1614902996", new Object[]{this, mainActivity, Boolean.valueOf(z10)});
        }
        try {
            return d(mainActivity, z10);
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.b("SplashPresenter", "init error", th2, new Object[0]);
            return null;
        }
    }

    public final SplashScreen.Screen d(MainActivity mainActivity, boolean z10) {
        boolean booleanExtra;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270291426")) {
            return (SplashScreen.Screen) iSurgeon.surgeon$dispatch("270291426", new Object[]{this, mainActivity, Boolean.valueOf(z10)});
        }
        SplashScreen.Screen screenJ = null;
        if (b() || dh0.m.a.a()) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1983477297")) {
            iSurgeon2.surgeon$dispatch("1983477297", new Object[]{this, mainActivity});
        } else {
            this.f8556a = new com.alibaba.aliexpresshd.home.splash.a0(new SplashPresenter$initSplashUIController$1(mainActivity, this));
        }
        this.f8559d = mainActivity;
        if (!z10) {
            Intent intent = mainActivity.getIntent();
            if ("android.intent.action.MAIN".equals(intent == null ? null : intent.getAction())) {
                boolean z11 = com.aliexpress.module.launcher.monitor.util.a.a && LocalSwitches.isSwitchOn(".ae_startup_disable_splash_local_test");
                com.aliexpress.module.launcher.monitor.util.a.b(MainActivity.MY_LOG_TAG, "disableSplashLocalTest: %s", new Object[]{Boolean.valueOf(z11)});
                if (!z11) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "195428144")) {
                        screenJ = (SplashScreen.Screen) iSurgeon3.surgeon$dispatch("195428144", new Object[]{this, mainActivity});
                    } else {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-796395540")) {
                            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-796395540", new Object[]{this, mainActivity})).booleanValue();
                        } else {
                            boolean z12 = mainActivity.getResources().getConfiguration().orientation != 1;
                            try {
                                booleanExtra = mainActivity.getIntent().getBooleanExtra("skipSplash", false);
                            } catch (Exception e10) {
                                com.aliexpress.service.utils.l.d("SplashPresenter", e10, new Object[0]);
                                booleanExtra = true;
                            }
                            zBooleanValue = booleanExtra || z12;
                        }
                        if (!zBooleanValue) {
                            com.alibaba.aliexpresshd.home.splash.a0 a0Var = this.f8556a;
                            boolean zD0 = a0Var == null ? false : a0Var.d0(mainActivity);
                            this.f8557b = zD0;
                            if (zD0) {
                                com.alibaba.aliexpresshd.home.splash.a0.O.c().set(true);
                                ((com.aliexpress.android.home.base.vm.c) new z0(mainActivity).a(com.aliexpress.android.home.base.vm.c.class)).S0(true);
                                TabBarDecoratorDelegate tabBarDecoratorDelegate = this.f8558c;
                                if (tabBarDecoratorDelegate != null) {
                                    tabBarDecoratorDelegate.p(true);
                                }
                                com.alibaba.aliexpresshd.home.splash.a0 a0Var2 = this.f8556a;
                                if (a0Var2 != null) {
                                    screenJ = a0Var2.J();
                                }
                            } else {
                                x40.e.a.V0();
                                com.alibaba.aliexpresshd.home.splash.a0.O.c().set(false);
                                TabBarDecoratorDelegate tabBarDecoratorDelegate2 = this.f8558c;
                                if (tabBarDecoratorDelegate2 != null) {
                                    tabBarDecoratorDelegate2.p(false);
                                }
                                ((com.aliexpress.android.home.base.vm.c) new z0(mainActivity).a(com.aliexpress.android.home.base.vm.c.class)).S0(false);
                            }
                        }
                    }
                }
            }
        }
        HashMap map = new HashMap();
        map.put("bizCode", "launchTask");
        map.put("sceneCode", "splashTask");
        ke.i.u("AEUGBizTriggerEvent", map);
        return screenJ;
    }

    public final boolean e() {
        com.alibaba.aliexpresshd.home.splash.a0 a0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760226558")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("760226558", new Object[]{this})).booleanValue();
        }
        if (b() || (a0Var = this.f8556a) == null) {
            return false;
        }
        return a0Var.O();
    }

    public final void f(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060603508")) {
            iSurgeon.surgeon$dispatch("2060603508", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        com.alibaba.aliexpresshd.home.splash.a0 a0Var = this.f8556a;
        if (a0Var == null) {
            return;
        }
        a0Var.X(z10);
    }

    public final void g(@Nullable TabBarDecoratorDelegate tabBarDecoratorDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "354235810")) {
            iSurgeon.surgeon$dispatch("354235810", new Object[]{this, tabBarDecoratorDelegate});
        } else {
            this.f8558c = tabBarDecoratorDelegate;
        }
    }

    public final void h(@NotNull MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114856372")) {
            iSurgeon.surgeon$dispatch("1114856372", new Object[]{this, mainActivity});
            return;
        }
        if (!b() && this.f8557b) {
            com.alibaba.aliexpresshd.home.splash.a0 a0Var = this.f8556a;
            if (a0Var != null) {
                a0Var.a0(mainActivity);
            }
            this.f8557b = false;
        }
    }
}
