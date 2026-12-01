package ub0;

import android.app.Application;
import com.ahe.jscore.sdk.module.AHEJSExportManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;
    public static boolean b = false;

    public static void a(Application application, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505673273")) {
            iSurgeon.surgeon$dispatch("1505673273", new Object[]{application, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } else if (z) {
            AHEJSExportManager.INSTANCE.setEnableDelayLoad(true, InitSecurityBridge.BLANK_STRING);
            d.d(application, z, z2);
        }
    }
}
