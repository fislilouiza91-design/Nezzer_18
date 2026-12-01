package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a;

    @NotNull
    public final AIDetailBottomBarHelper$tipsScheduler$1 b;

    @NotNull
    public final AIDetailBottomBarHelper$tipsScheduler$2 c;

    @NotNull
    public final AIDetailBottomBarHelper$tipsScheduler$3 d;
    public boolean e;
    public boolean f;

    @Nullable
    public String g;

    @NotNull
    public final s0 h;

    public t0(@NotNull Handler handler, @NotNull AIDetailBottomBarHelper$tipsScheduler$1 aIDetailBottomBarHelper$tipsScheduler$1, @NotNull AIDetailBottomBarHelper$tipsScheduler$2 aIDetailBottomBarHelper$tipsScheduler$2, @NotNull AIDetailBottomBarHelper$tipsScheduler$3 aIDetailBottomBarHelper$tipsScheduler$3, @NotNull AIDetailBottomBarHelper$tipsScheduler$4 aIDetailBottomBarHelper$tipsScheduler$4) {
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper$tipsScheduler$1, "delayMsProvider");
        this.a = handler;
        this.b = aIDetailBottomBarHelper$tipsScheduler$1;
        this.c = aIDetailBottomBarHelper$tipsScheduler$2;
        this.d = aIDetailBottomBarHelper$tipsScheduler$3;
        this.h = new s0(this, 0);
    }

    public static void a(t0 t0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103502785")) {
            iSurgeon.surgeon$dispatch("-2103502785", new Object[]{t0Var});
            return;
        }
        kotlin.jvm.internal.i.f(t0Var, "this$0");
        t0Var.c.invoke(t0Var.g);
        t0Var.e = true;
        t0Var.f = false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104059834")) {
            iSurgeon.surgeon$dispatch("1104059834", new Object[]{this});
            return;
        }
        this.a.removeCallbacks(this.h);
        this.f = false;
        this.e = false;
        this.g = null;
        invoke();
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850568692")) {
            iSurgeon.surgeon$dispatch("1850568692", new Object[]{this, str});
            return;
        }
        if (str == null || str.length() == 0) {
            invoke();
            this.e = false;
            this.g = null;
            return;
        }
        this.g = str;
        if (this.e) {
            invoke(str);
        } else {
            if (this.f) {
                return;
            }
            this.a.postDelayed(this.h, ((Number) this.b.invoke()).longValue());
            this.f = true;
        }
    }
}
