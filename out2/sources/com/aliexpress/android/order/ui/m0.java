package com.aliexpress.android.order.ui;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m0 extends st.a<com.aliexpress.android.order.viewmodel.n0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1193038760")) {
            return (StatusTabsHolder) iSurgeon.surgeon$dispatch("-1193038760", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558611, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new StatusTabsHolder(viewB);
    }
}
