package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219145480") ? ((Integer) iSurgeon.surgeon$dispatch("1219145480", new Object[]{16})).intValue() : 1 << (32 - Integer.numberOfLeadingZeros(15));
    }
}
