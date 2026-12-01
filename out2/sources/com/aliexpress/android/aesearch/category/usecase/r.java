package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c1 a(@NotNull hx.d dVar, @NotNull hx.c cVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525883480")) {
            return (c1) iSurgeon.surgeon$dispatch("1525883480", new Object[]{this, dVar, cVar, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(dVar, "item");
        kotlin.jvm.internal.i.f(cVar, "floorModel");
        if (dVar.o()) {
            return z ? c1.a.a : new c1.c(dVar, cVar);
        }
        return dVar.q() ? new c1.b(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, null) : new c1.b(dVar.f(), dVar.d(), dVar.c());
    }
}
