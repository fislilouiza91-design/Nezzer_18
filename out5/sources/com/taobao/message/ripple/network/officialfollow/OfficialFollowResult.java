package com.taobao.message.ripple.network.officialfollow;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialFollowResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String result;

    public String getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1098858522") ? (String) iSurgeon.surgeon$dispatch("-1098858522", new Object[]{this}) : this.result;
    }

    public void setResult(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099967816")) {
            iSurgeon.surgeon$dispatch("-1099967816", new Object[]{this, str});
        } else {
            this.result = str;
        }
    }
}
