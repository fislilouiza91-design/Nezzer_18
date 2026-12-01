package com.alibaba.sky.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(String str) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647380227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1647380227", new Object[]{str})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "316875380")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("316875380", new Object[]{str})).booleanValue();
        } else if (str == null || InitSecurityBridge.BLANK_STRING.equals(str.trim())) {
            zBooleanValue = true;
        }
        return !zBooleanValue;
    }
}
