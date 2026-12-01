package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void b(o oVar, x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521477262")) {
            iSurgeon.surgeon$dispatch("-1521477262", new Object[]{oVar, xVar, null});
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177138015")) {
            iSurgeon.surgeon$dispatch("-1177138015", new Object[]{this});
        }
    }
}
