package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final int a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1945060144") ? ((Integer) iSurgeon.surgeon$dispatch("1945060144", new Object[]{Integer.valueOf(i)})).intValue() : com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, i);
    }
}
