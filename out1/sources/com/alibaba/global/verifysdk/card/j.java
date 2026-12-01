package com.alibaba.global.verifysdk.card;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements uk.a.InterfaceC0213a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // uk.a.InterfaceC0213a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028089686")) {
            iSurgeon.surgeon$dispatch("1028089686", new Object[]{this, str});
        }
    }
}
