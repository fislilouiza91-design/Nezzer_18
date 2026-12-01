package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011770286")) {
            iSurgeon.surgeon$dispatch("-1011770286", new Object[]{this, str});
            return;
        }
        lu.b bVarA = a();
        if (bVarA == null) {
            return;
        }
        if (str != null && str.equals(bVarA.d())) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        bVarA.c().a("reload", i0.k(new Pair[]{new Pair("trigger", "filter"), new Pair("choosenFilterItem", str)}));
    }
}
