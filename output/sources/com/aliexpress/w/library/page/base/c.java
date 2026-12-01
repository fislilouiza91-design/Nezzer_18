package com.aliexpress.w.library.page.base;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements eg0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public eg0.e f40426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public c f40427b;

    @Override // eg0.e
    public final boolean dispatch(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429537815")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("429537815", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        eg0.e eVar = this.f40426a;
        if (eVar != null) {
            i.c(eVar);
            if (eVar.dispatch(event)) {
                return true;
            }
        }
        return handleEvent(event);
    }

    @Override // eg0.e
    public final boolean handleEvent(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-799373241")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-799373241", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        c cVar = this.f40427b;
        return cVar != null && cVar.handleEvent(event);
    }

    @Override // eg0.e
    public final void setDispatchHandler(@NotNull eg0.e node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559692484")) {
            iSurgeon.surgeon$dispatch("1559692484", new Object[]{this, node});
            return;
        }
        i.f(node, "node");
        this.f40426a = node;
        c cVar = node instanceof c ? (c) node : null;
        if (cVar == null) {
            return;
        }
        cVar.f40427b = this;
    }
}
