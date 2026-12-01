package com.aliexpress.module.share.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GetShareScenePojo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private List<GetShareTemplatePojo> result;

    public List<GetShareTemplatePojo> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371411332") ? (List) iSurgeon.surgeon$dispatch("-371411332", new Object[]{this}) : this.result;
    }

    public void setResult(List<GetShareTemplatePojo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1983940560")) {
            iSurgeon.surgeon$dispatch("1983940560", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
