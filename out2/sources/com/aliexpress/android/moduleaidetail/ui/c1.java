package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;

    public c1(AIProductDetailFragment aIProductDetailFragment) {
        this.a = aIProductDetailFragment;
    }

    public final void a(@NotNull r70.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2009244888")) {
            iSurgeon.surgeon$dispatch("-2009244888", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "result");
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.F(cVar);
        }
    }
}
