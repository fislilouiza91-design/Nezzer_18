package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ABTestResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bucket;
    private String dataTracks;
    private int intVariationValue;
    private String releaseId;

    public String getBucket() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1487488599") ? (String) iSurgeon.surgeon$dispatch("-1487488599", new Object[]{this}) : this.bucket;
    }

    public String getDataTracks() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "969375377") ? (String) iSurgeon.surgeon$dispatch("969375377", new Object[]{this}) : this.dataTracks;
    }

    public int getIntVariationValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1956745905") ? ((Integer) iSurgeon.surgeon$dispatch("-1956745905", new Object[]{this})).intValue() : this.intVariationValue;
    }

    public String getReleaseId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "211238105") ? (String) iSurgeon.surgeon$dispatch("211238105", new Object[]{this}) : this.releaseId;
    }

    public void setBucket(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-262598315")) {
            iSurgeon.surgeon$dispatch("-262598315", new Object[]{this, str});
        } else {
            this.bucket = str;
        }
    }

    public void setDataTracks(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124017811")) {
            iSurgeon.surgeon$dispatch("-2124017811", new Object[]{this, str});
        } else {
            this.dataTracks = str;
        }
    }

    public void setIntVariationValue(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1333632101")) {
            iSurgeon.surgeon$dispatch("-1333632101", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.intVariationValue = i12;
        }
    }

    public void setReleaseId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288209085")) {
            iSurgeon.surgeon$dispatch("288209085", new Object[]{this, str});
        } else {
            this.releaseId = str;
        }
    }
}
