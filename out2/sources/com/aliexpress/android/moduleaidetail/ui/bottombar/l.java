package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a1 a;

    @NotNull
    public final AIDetailBottomBarHelper$addCartLoadingScheduler$1 b;

    @NotNull
    public final AIDetailBottomBarHelper$addCartLoadingScheduler$2 c;

    @Nullable
    public com.alibaba.aliexpresshd.home.ui.k0 d;

    public l(@NotNull a1 a1Var, @NotNull AIDetailBottomBarHelper$addCartLoadingScheduler$1 aIDetailBottomBarHelper$addCartLoadingScheduler$1, @NotNull AIDetailBottomBarHelper$addCartLoadingScheduler$2 aIDetailBottomBarHelper$addCartLoadingScheduler$2) {
        this.a = a1Var;
        this.b = aIDetailBottomBarHelper$addCartLoadingScheduler$1;
        this.c = aIDetailBottomBarHelper$addCartLoadingScheduler$2;
    }

    public static void a(l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575126863")) {
            iSurgeon.surgeon$dispatch("-575126863", new Object[]{lVar});
        } else {
            kotlin.jvm.internal.i.f(lVar, "this$0");
            lVar.b.invoke();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82515247")) {
            iSurgeon.surgeon$dispatch("82515247", new Object[]{this});
            return;
        }
        Runnable runnable = this.d;
        if (runnable != null) {
            this.a.b(runnable);
        }
        this.d = null;
        invoke();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896643745")) {
            iSurgeon.surgeon$dispatch("1896643745", new Object[]{this});
            return;
        }
        Runnable runnable = this.d;
        a1 a1Var = this.a;
        if (runnable != null) {
            a1Var.b(runnable);
        }
        com.alibaba.aliexpresshd.home.ui.k0 k0Var = new com.alibaba.aliexpresshd.home.ui.k0(this, 2);
        this.d = k0Var;
        a1Var.a(k0Var, 300L);
    }
}
