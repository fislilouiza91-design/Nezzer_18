package com.aliexpress.traffic.sdk.model;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PPCSmartNavigationResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String ahepagedata;
    public long cost;
    public boolean hasException = false;
    public boolean isTimeoutException = false;
    public String navigationUrl;
    public int resultCode;
    public String resultMsg;
    public String traceId;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338751304")) {
            return (String) iSurgeon.surgeon$dispatch("-338751304", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PPCSmartNavigationResult{resultCode=");
        sb2.append(this.resultCode);
        sb2.append(", resultMsg='");
        sb2.append(this.resultMsg);
        sb2.append("', navigationUrl='");
        sb2.append(this.navigationUrl);
        sb2.append("', ahepagedata='");
        sb2.append(this.ahepagedata);
        sb2.append("', hasException=");
        sb2.append(this.hasException);
        sb2.append(", isTimeoutException=");
        sb2.append(this.isTimeoutException);
        sb2.append(", cost=");
        sb2.append(this.cost);
        sb2.append(", traceId=");
        return z0.b(sb2, this.traceId, '}');
    }
}
