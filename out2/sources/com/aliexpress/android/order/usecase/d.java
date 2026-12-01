package com.aliexpress.android.order.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.viewmodel.OrderListPageViewModel$loadOrderList$1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x70.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.order.repo.d a;

    public d(@NotNull com.aliexpress.android.order.repo.d dVar) {
        this.a = dVar;
    }

    @Nullable
    public final Object a(@NotNull g gVar, @NotNull OrderListPageViewModel$loadOrderList$1 orderListPageViewModel$loadOrderList$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "677291958") ? iSurgeon.surgeon$dispatch("677291958", new Object[]{this, gVar, orderListPageViewModel$loadOrderList$1}) : this.a.g(gVar, orderListPageViewModel$loadOrderList$1);
    }
}
