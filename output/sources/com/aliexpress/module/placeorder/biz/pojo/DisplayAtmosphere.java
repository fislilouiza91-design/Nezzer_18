package com.aliexpress.module.placeorder.biz.pojo;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DisplayAtmosphere implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String content;
    private String title;

    @Nullable
    public String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847697976") ? (String) iSurgeon.surgeon$dispatch("-847697976", new Object[]{this}) : this.content;
    }

    @Nullable
    public String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2022072025") ? (String) iSurgeon.surgeon$dispatch("-2022072025", new Object[]{this}) : this.title;
    }

    public void setContent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2125087058")) {
            iSurgeon.surgeon$dispatch("-2125087058", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public void setTitle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63323089")) {
            iSurgeon.surgeon$dispatch("-63323089", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
