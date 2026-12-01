package com.aliexpress.common.util;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947165605")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-947165605", new Object[]{Integer.valueOf(i)})).intValue();
        }
        return Build.VERSION.SDK_INT >= 23 ? i | 67108864 : i;
    }
}
