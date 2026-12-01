package com.aliexpress.android.global.experiment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/global/experiment/h;", "Lva0/a;", InitSecurityBridge.BLANK_STRING, "global-experiment-sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class h extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941025283")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1941025283", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747231541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-747231541", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
