package com.alibaba.global.verifysdk.password;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements uk.a.InterfaceC0999a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // uk.a.InterfaceC0999a
    public final void ARefUrlLinkClicked(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629338224")) {
            iSurgeon.surgeon$dispatch("-629338224", new Object[]{this, str});
        }
    }
}
