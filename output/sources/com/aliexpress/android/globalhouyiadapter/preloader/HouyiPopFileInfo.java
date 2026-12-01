package com.aliexpress.android.globalhouyiadapter.preloader;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HouyiPopFileInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    String expectedMd5;
    String fileName;
    String url;

    public String getExpectedMd5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673119437") ? (String) iSurgeon.surgeon$dispatch("673119437", new Object[]{this}) : this.expectedMd5;
    }

    public String getFileName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1388891542") ? (String) iSurgeon.surgeon$dispatch("1388891542", new Object[]{this}) : this.fileName;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1561504746") ? (String) iSurgeon.surgeon$dispatch("-1561504746", new Object[]{this}) : this.url;
    }

    public void setExpectedMd5(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386882121")) {
            iSurgeon.surgeon$dispatch("1386882121", new Object[]{this, str});
        } else {
            this.expectedMd5 = str;
        }
    }

    public void setFileName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "223637000")) {
            iSurgeon.surgeon$dispatch("223637000", new Object[]{this, str});
        } else {
            this.fileName = str;
        }
    }

    public void setUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256541216")) {
            iSurgeon.surgeon$dispatch("256541216", new Object[]{this, str});
        } else {
            this.url = str;
        }
    }
}
