package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c1 extends st.a<com.aliexpress.android.moduleaisku.viewmodel.j> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.ahe.android.hybridengine.x0 a;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w b;

    public c1(@NotNull com.ahe.android.hybridengine.x0 x0Var, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        this.a = x0Var;
        this.b = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394980240")) {
            return (AISkuNPPriceVH) iSurgeon.surgeon$dispatch("-394980240", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558731, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPPriceVH(viewB, this.a, this.b);
    }
}
