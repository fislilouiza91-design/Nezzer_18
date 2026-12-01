package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910162051")) {
            iSurgeon.surgeon$dispatch("1910162051", new Object[]{this});
        }
    }

    public final void b(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488323340")) {
            iSurgeon.surgeon$dispatch("488323340", new Object[]{this, xVar});
        }
    }
}
