package com.alibaba.aliexpress.gundam.ocean;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.wireless.security.sdk.SecurityGuardManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static SecurityGuardManager a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "483934573") ? (SecurityGuardManager) iSurgeon.surgeon$dispatch("483934573", new Object[]{context}) : SecurityGuardManager.getInstance(context.getApplicationContext());
    }
}
