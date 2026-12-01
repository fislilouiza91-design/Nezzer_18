package com.aliexpress.android.order.ui;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p0 extends androidx.core.view.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ StatusTabsHolder a;

    public p0(StatusTabsHolder statusTabsHolder) {
        this.a = statusTabsHolder;
    }

    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull v1.w wVar) {
        List<x70.m> listP0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386597706")) {
            iSurgeon.surgeon$dispatch("-1386597706", new Object[]{this, view, wVar});
            return;
        }
        kotlin.jvm.internal.i.f(view, "host");
        kotlin.jvm.internal.i.f(wVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        com.aliexpress.android.order.viewmodel.n0 n0Var = this.a.d;
        wVar.l(v1.w.c.a(1, (n0Var == null || (listP0 = n0Var.P0()) == null) ? 0 : listP0.size(), 1, false));
    }
}
