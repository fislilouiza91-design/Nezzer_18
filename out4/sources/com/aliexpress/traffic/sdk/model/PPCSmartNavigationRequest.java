package com.aliexpress.traffic.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.t;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PPCSmartNavigationRequest extends a<PPCSmartNavigationResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public PPCSmartNavigationRequest(String str, String str2, String str3) {
        super("PPCSmartNavigationRequest", str2, str3, "POST");
        putRequest("originalUrl", str);
        AEGTSetupModel aEGTSetupModelE = g71.a.c().e();
        if (aEGTSetupModelE != null) {
            putRequest("tenant", aEGTSetupModelE.getTenant());
        }
        h71.a aVarA = g71.a.c().a();
        if (aVarA == null || aVarA.a() == null) {
            return;
        }
        putRequest("_lang", aVarA.a().e());
    }

    public boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1168932427")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1168932427", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public int getRetryInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-670671964") ? ((Integer) iSurgeon.surgeon$dispatch("-670671964", new Object[]{this})).intValue() : t.l;
    }

    public boolean isEnableCookie() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-976070149") ? ((Boolean) iSurgeon.surgeon$dispatch("-976070149", new Object[]{this})).booleanValue() : true ^ t.g;
    }

    public boolean isEnableThreadSwitchOpt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1989049022") ? ((Boolean) iSurgeon.surgeon$dispatch("1989049022", new Object[]{this})).booleanValue() : t.k;
    }

    public boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260941797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-260941797", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474788227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("474788227", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
