package com.aliexpress.android.order.ui;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends st.a<com.aliexpress.android.order.viewmodel.j> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390607836")) {
            return (OrderBottomActionUSHolder) iSurgeon.surgeon$dispatch("-390607836", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558608, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new OrderBottomActionUSHolder(viewB);
    }
}
