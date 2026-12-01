package com.aliexpress.module.traffic.pojo;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PPCSmartNavigationResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String ahepagedata;
    public String navigationUrl;
    public int resultCode;
    public String resultMsg;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818354757")) {
            return (String) iSurgeon.surgeon$dispatch("1818354757", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PPCSmartNavigationResult{resultCode='");
        sb2.append(this.resultCode);
        sb2.append("', resultMsg='");
        sb2.append(this.resultMsg);
        sb2.append("', navigationUrl='");
        return a0.b(sb2, this.navigationUrl, "'}");
    }
}
