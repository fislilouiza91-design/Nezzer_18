package com.lazada.msg.ui.util;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.taobao.message.kit.util.Env;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Context a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164166369")) {
            return (Context) iSurgeon.surgeon$dispatch("164166369", new Object[0]);
        }
        AEApp aEApp = com.aidc.immortal.a.a;
        return aEApp != null ? aEApp : Env.getApplication();
    }
}
