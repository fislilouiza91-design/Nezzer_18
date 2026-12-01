package com.aliexpress.android.moduleaisku.ui;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k1 extends st.a<com.aliexpress.android.moduleaisku.viewmodel.h2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    public k1(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472816456")) {
            return (AISkuNPAncScaleImageHeaderVH) iSurgeon.surgeon$dispatch("472816456", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558726, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPAncScaleImageHeaderVH(viewB, this.a);
    }
}
