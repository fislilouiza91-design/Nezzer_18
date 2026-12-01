package com.aliexpress.android.order.ui;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.order.viewmodel.OrderMergePaymentFloorViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z extends st.a<OrderMergePaymentFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394485946")) {
            return (OrderMergePaymentHolder) iSurgeon.surgeon$dispatch("-394485946", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558621, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new OrderMergePaymentHolder(viewB);
    }
}
