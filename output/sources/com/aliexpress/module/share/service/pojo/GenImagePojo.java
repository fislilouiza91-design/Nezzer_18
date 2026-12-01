package com.aliexpress.module.share.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GenImagePojo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mergeImgName;
    private String mergeImgUrl;
    private String snsMemberSeqHashId;
    private String templateId;

    public String getMergeImgName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "33863816") ? (String) iSurgeon.surgeon$dispatch("33863816", new Object[]{this}) : this.mergeImgName;
    }

    public String getMergeImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-706401336") ? (String) iSurgeon.surgeon$dispatch("-706401336", new Object[]{this}) : this.mergeImgUrl;
    }

    public String getSnsMemberSeqHashId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "58998696") ? (String) iSurgeon.surgeon$dispatch("58998696", new Object[]{this}) : this.snsMemberSeqHashId;
    }

    public String getTemplateId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-294388121") ? (String) iSurgeon.surgeon$dispatch("-294388121", new Object[]{this}) : this.templateId;
    }

    public void setMergeImgName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447659350")) {
            iSurgeon.surgeon$dispatch("1447659350", new Object[]{this, str});
        } else {
            this.mergeImgName = str;
        }
    }

    public void setMergeImgUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571411118")) {
            iSurgeon.surgeon$dispatch("1571411118", new Object[]{this, str});
        } else {
            this.mergeImgUrl = str;
        }
    }

    public void setSnsMemberSeqHashId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1786953014")) {
            iSurgeon.surgeon$dispatch("1786953014", new Object[]{this, str});
        } else {
            this.snsMemberSeqHashId = str;
        }
    }

    public void setTemplateId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648986711")) {
            iSurgeon.surgeon$dispatch("1648986711", new Object[]{this, str});
        } else {
            this.templateId = str;
        }
    }
}
