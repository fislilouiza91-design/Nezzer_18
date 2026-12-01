package com.aliexpress.android.moduleaidetail.ui.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@Nullable h hVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641042482")) {
            iSurgeon.surgeon$dispatch("-641042482", new Object[]{hVar, str});
            return;
        }
        if (hVar != null) {
            hVar.c();
        }
        if (hVar != null) {
            hVar.b(str);
        }
    }
}
