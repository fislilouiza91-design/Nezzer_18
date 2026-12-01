package com.aliexpress.android.aesearch.category.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements com.aliexpress.android.aesearch.category.usecase.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final gx.e a = new gx.e();

    @Override // com.aliexpress.android.aesearch.category.usecase.o
    public final void a(@NotNull gx.f fVar, @NotNull gx.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "454025350")) {
            iSurgeon.surgeon$dispatch("454025350", new Object[]{this, fVar, hVar});
        } else {
            this.a.c(fVar, hVar);
        }
    }
}
