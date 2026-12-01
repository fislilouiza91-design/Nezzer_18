package com.aliexpress.component.monitor.launch;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546894115")) {
            return (String) iSurgeon.surgeon$dispatch("-1546894115", new Object[]{activity});
        }
        return activity == null ? InitSecurityBridge.BLANK_STRING : activity.getClass().getName();
    }
}
