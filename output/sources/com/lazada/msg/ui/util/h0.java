package com.lazada.msg.ui.util;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437989718")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1437989718", new Object[]{134217728})).intValue();
        }
        return Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
    }
}
