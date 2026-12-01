package com.aliexpress.traffic.sdk.model;

import aj1.j;
import androidx.core.app.q;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AEGTDdlModel implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String adGroupName;
    public boolean appNeedPpcDdlCall;
    public String bizChannel;
    public String ddlUrl;
    public int errorCode;
    public String errorMsg;
    public boolean migrationFastFail;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-880391921")) {
            return (String) iSurgeon.surgeon$dispatch("-880391921", new Object[]{this});
        }
        try {
            return JSON.toJSONString(this);
        } catch (Exception e) {
            HashMap map = new HashMap();
            q.d(e, new StringBuilder(), "", map, "errorMsg");
            j.g("TrafficRedirectResult_toString", map);
            return "";
        }
    }
}
