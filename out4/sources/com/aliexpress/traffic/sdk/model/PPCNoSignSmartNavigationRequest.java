package com.aliexpress.traffic.sdk.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.utils.t;
import tg0.b;
import tg0.e;
import tg0.k;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PPCNoSignSmartNavigationRequest extends a<PPCSmartNavigationResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public PPCNoSignSmartNavigationRequest(String str, String str2, String str3) {
        super("PPCNoSignSmartNavigationRequest", str2, str3, "POST");
        putRequest("originalUrl", str);
        putRequest("ship_to", e.q().g());
        Province provinceB = k.a().b();
        if (provinceB != null) {
            putRequest("ship_to_province", provinceB.code);
        }
        City cityA = b.c().a();
        if (cityA != null) {
            putRequest("ship_to_city", cityA.code);
        }
        putRequest("upsd", o71.a.a() ? "1|1|1|1" : "0|0|0|0");
        putRequest("ahe", "1");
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
        if (InstrumentAPI.support(iSurgeon, "2122484045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2122484045", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public int getRetryInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424370906") ? ((Integer) iSurgeon.surgeon$dispatch("-424370906", new Object[]{this})).intValue() : t.l;
    }

    public boolean isEnableCookie() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1053234173") ? ((Boolean) iSurgeon.surgeon$dispatch("1053234173", new Object[]{this})).booleanValue() : true ^ t.g;
    }

    public boolean isEnableThreadSwitchOpt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "350085884") ? ((Boolean) iSurgeon.surgeon$dispatch("350085884", new Object[]{this})).booleanValue() : t.k;
    }

    public boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487226919")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1487226919", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean isSecuritySignDegraded() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965799719")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-965799719", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "921189953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("921189953", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
