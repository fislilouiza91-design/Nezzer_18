package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g a;

    public d(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        this.a = gVar;
    }

    public final void a(@NotNull IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240750125")) {
            iSurgeon.surgeon$dispatch("-240750125", new Object[]{this, iGalaxyComponent});
        } else {
            kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
            this.a.b().d(new e80.c.i(iGalaxyComponent));
        }
    }

    @NotNull
    public final String b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184752775")) {
            return (String) iSurgeon.surgeon$dispatch("184752775", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "payText");
        kotlin.jvm.internal.i.f(str2, "placeOrderText");
        AEFrontPaymentEngine aEFrontPaymentEngineU = this.a.a().u();
        if (!(aEFrontPaymentEngineU != null)) {
            aEFrontPaymentEngineU = null;
        }
        if (aEFrontPaymentEngineU != null && !aEFrontPaymentEngineU.n()) {
            com.alibaba.global.payment.sdk.front.b bVarO = aEFrontPaymentEngineU.o();
            if ((bVarO != null ? bVarO.i1() : null) != null) {
                return str;
            }
        }
        return str2;
    }
}
