package com.aliexpress.module.settings.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PasskeyABTestResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bucket;
    private String dataTracks;
    private int intVariationValue;
    private String releaseId;

    public String getBucket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1078796850") ? (String) iSurgeon.surgeon$dispatch("-1078796850", new Object[]{this}) : this.bucket;
    }

    public String getDataTracks() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1048901578") ? (String) iSurgeon.surgeon$dispatch("-1048901578", new Object[]{this}) : this.dataTracks;
    }

    public int getIntVariationValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "337498420") ? ((Integer) iSurgeon.surgeon$dispatch("337498420", new Object[]{this})).intValue() : this.intVariationValue;
    }

    public String getReleaseId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-685151596") ? (String) iSurgeon.surgeon$dispatch("-685151596", new Object[]{this}) : this.releaseId;
    }

    public void setBucket(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478055984")) {
            iSurgeon.surgeon$dispatch("-478055984", new Object[]{this, str});
        } else {
            this.bucket = str;
        }
    }

    public void setDataTracks(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-266093976")) {
            iSurgeon.surgeon$dispatch("-266093976", new Object[]{this, str});
        } else {
            this.dataTracks = str;
        }
    }

    public void setIntVariationValue(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068465238")) {
            iSurgeon.surgeon$dispatch("1068465238", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.intVariationValue = i12;
        }
    }

    public void setReleaseId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730067870")) {
            iSurgeon.surgeon$dispatch("-1730067870", new Object[]{this, str});
        } else {
            this.releaseId = str;
        }
    }
}
