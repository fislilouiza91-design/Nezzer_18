package com.aliexpress.adc.sre.white;

import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class h implements com.alibaba.aliexpress.masonry.track.visibility.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.aliexpress.masonry.track.visibility.c
    public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726097757")) {
            iSurgeon.surgeon$dispatch("-726097757", new Object[]{this, aVar, visibleState});
        } else {
            kotlin.jvm.internal.i.f(visibleState, "visibleState");
        }
    }
}
