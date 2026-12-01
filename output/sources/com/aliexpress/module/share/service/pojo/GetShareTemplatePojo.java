package com.aliexpress.module.share.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GetShareTemplatePojo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String scene;
    private String style;
    private String templateKey;

    public String getScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-513803544") ? (String) iSurgeon.surgeon$dispatch("-513803544", new Object[]{this}) : this.scene;
    }

    public String getStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1548680077") ? (String) iSurgeon.surgeon$dispatch("1548680077", new Object[]{this}) : this.style;
    }

    public String getTemplateKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1670640991") ? (String) iSurgeon.surgeon$dispatch("-1670640991", new Object[]{this}) : this.templateKey;
    }

    public void setScene(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551640434")) {
            iSurgeon.surgeon$dispatch("-551640434", new Object[]{this, str});
        } else {
            this.scene = str;
        }
    }

    public void setStyle(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039157623")) {
            iSurgeon.surgeon$dispatch("-1039157623", new Object[]{this, str});
        } else {
            this.style = str;
        }
    }

    public void setTemplateKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744752885")) {
            iSurgeon.surgeon$dispatch("1744752885", new Object[]{this, str});
        } else {
            this.templateKey = str;
        }
    }
}
