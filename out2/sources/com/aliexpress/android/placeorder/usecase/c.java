package com.aliexpress.android.placeorder.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageNormal$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$3;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.placeorder.repo.b a;

    public c(@NotNull com.aliexpress.android.placeorder.repo.b bVar) {
        i.f(bVar, "repository");
        this.a = bVar;
    }

    public final void a(@NotNull RenderParams renderParams, @NotNull PlaceOrderViewModel$loadPageNormal$1 placeOrderViewModel$loadPageNormal$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545781965")) {
            iSurgeon.surgeon$dispatch("1545781965", new Object[]{this, renderParams, placeOrderViewModel$loadPageNormal$1});
        } else {
            this.a.a(renderParams, placeOrderViewModel$loadPageNormal$1);
        }
    }

    public final void b(@NotNull RenderParams renderParams, @NotNull PlaceOrderViewModel$loadPageStream$1 placeOrderViewModel$loadPageStream$1, @NotNull PlaceOrderViewModel$loadPageStream$2 placeOrderViewModel$loadPageStream$2, @NotNull PlaceOrderViewModel$loadPageStream$3 placeOrderViewModel$loadPageStream$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-395121607")) {
            iSurgeon.surgeon$dispatch("-395121607", new Object[]{this, renderParams, placeOrderViewModel$loadPageStream$1, placeOrderViewModel$loadPageStream$2, placeOrderViewModel$loadPageStream$3});
        } else {
            this.a.c(renderParams, placeOrderViewModel$loadPageStream$1, placeOrderViewModel$loadPageStream$2, placeOrderViewModel$loadPageStream$3);
        }
    }
}
