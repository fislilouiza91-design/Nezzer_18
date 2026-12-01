package com.aliexpress.android.aeaicart.ui.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements ou.f.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ou.f a;
    public final /* synthetic */ com.aliexpress.android.aeaicart.viewmodel.floor.b b;

    public g(ou.f fVar, com.aliexpress.android.aeaicart.viewmodel.floor.b bVar) {
        this.a = fVar;
        this.b = bVar;
    }

    @Override // ou.f.b
    public final void a(int i, @NotNull ou.f.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705813892")) {
            iSurgeon.surgeon$dispatch("-1705813892", new Object[]{this, Integer.valueOf(i), aVar});
        } else if (i == 0) {
            this.a.c();
        } else {
            this.b.y1();
        }
    }
}
