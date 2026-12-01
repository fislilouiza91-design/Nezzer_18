package com.aliexpress.w.library.page.base;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements eg0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public eg0.e a;

    @Nullable
    public c b;

    public final boolean dispatch(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429537815")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("429537815", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        eg0.e eVar = this.a;
        if (eVar != null) {
            i.c(eVar);
            if (eVar.dispatch(aVar)) {
                return true;
            }
        }
        return handleEvent(aVar);
    }

    public final boolean handleEvent(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799373241")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-799373241", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        c cVar = this.b;
        return cVar != null && cVar.handleEvent(aVar);
    }

    public final void setDispatchHandler(@NotNull eg0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559692484")) {
            iSurgeon.surgeon$dispatch("1559692484", new Object[]{this, eVar});
            return;
        }
        i.f(eVar, "node");
        this.a = eVar;
        c cVar = eVar instanceof c ? (c) eVar : null;
        if (cVar == null) {
            return;
        }
        cVar.b = this;
    }
}
