package com.alibaba.aliexpress.painter.util;

import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450268234")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1450268234", new Object[0])).booleanValue();
        }
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
