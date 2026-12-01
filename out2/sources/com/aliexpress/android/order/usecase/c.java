package com.aliexpress.android.order.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$loadOrderDetail$1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.order.repo.d a;

    public c(@NotNull com.aliexpress.android.order.repo.d dVar) {
        this.a = dVar;
    }

    @Nullable
    public final Object a(@NotNull x70.d dVar, @NotNull OrderDetailPageViewModel$loadOrderDetail$1 orderDetailPageViewModel$loadOrderDetail$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1028368476") ? iSurgeon.surgeon$dispatch("1028368476", new Object[]{this, dVar, orderDetailPageViewModel$loadOrderDetail$1}) : this.a.f(dVar, orderDetailPageViewModel$loadOrderDetail$1);
    }
}
