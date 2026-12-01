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
        StringBuilder sb = new StringBuilder("PPCSmartNavigationResult{resultCode=");
        sb.append(this.resultCode);
        sb.append(", resultMsg='");
        sb.append(this.resultMsg);
        sb.append("', navigationUrl='");
        sb.append(this.navigationUrl);
        sb.append("', ahepagedata='");
        sb.append(this.ahepagedata);
        sb.append("', hasException=");
        sb.append(this.hasException);
        sb.append(", isTimeoutException=");
        sb.append(this.isTimeoutException);
        sb.append(", cost=");
        sb.append(this.cost);
        sb.append(", traceId=");
        return z0.b(sb, this.traceId, '}');
    }
}
