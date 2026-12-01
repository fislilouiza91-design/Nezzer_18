package com.aliexpress.adc.bridge.handlers;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import vp.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.adc.bridge.handlers.b
    public final void a(@NotNull b.a aVar, @NotNull jq.c cVar, @NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742810494")) {
            iSurgeon.surgeon$dispatch("-1742810494", new Object[]{this, cVar, gVar, aVar});
        } else {
            i.f(cVar, "appController");
            vp.a.a.c(aVar, cVar, gVar);
        }
    }
}
