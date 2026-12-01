package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements ou.f.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ou.f a;
    public final /* synthetic */ kv1.a<kotlin.l> b;

    public u(ou.f fVar, kv1.a<kotlin.l> aVar) {
        this.a = fVar;
        this.b = aVar;
    }

    @Override // ou.f.b
    public final void a(int i, @NotNull ou.f.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1130578717")) {
            iSurgeon.surgeon$dispatch("-1130578717", new Object[]{this, Integer.valueOf(i), aVar});
        } else if (i == 0) {
            this.a.c();
        } else {
            this.b.invoke();
        }
    }
}
