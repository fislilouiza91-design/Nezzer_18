package com.aliexpress.android.home.base.ahe.viewholder;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.v4.delegate.ANCHomeUltronAHEAdapterDelegate;
import lt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;

    @Nullable
    public ANCHomeUltronAHEAdapterDelegate.HomeHolder b;

    public final void a(@Nullable AHERootView aHERootView, @Nullable ANCHomeUltronAHEAdapterDelegate.HomeHolder homeHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573156930")) {
            iSurgeon.surgeon$dispatch("-1573156930", new Object[]{this, aHERootView, homeHolder});
            return;
        }
        if (this.a) {
            return;
        }
        this.a = true;
        this.b = homeHolder;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1249985871")) {
            iSurgeon2.surgeon$dispatch("1249985871", new Object[]{this});
        }
    }

    public final void b(@NotNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8957710")) {
            iSurgeon.surgeon$dispatch("-8957710", new Object[]{this, aHERootView});
        }
    }

    public final void c(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898593784")) {
            iSurgeon.surgeon$dispatch("1898593784", new Object[]{this, dVar});
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187043749")) {
            iSurgeon.surgeon$dispatch("187043749", new Object[]{this});
        }
    }

    public final void e(@NotNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595911112")) {
            iSurgeon.surgeon$dispatch("-1595911112", new Object[]{this, aHERootView});
        }
    }
}
