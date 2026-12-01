package com.aliexpress.module.navigation.newtraffic.pojo;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TrafficLink {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String originalApp;
    private final String originalUrl;
    private String sourceUrl;
    private String targetUrl;

    public TrafficLink(String str, String str2) {
        this.originalApp = str;
        this.originalUrl = str2;
        this.sourceUrl = str2;
    }

    public String getOriginalApp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29703533") ? (String) iSurgeon.surgeon$dispatch("29703533", new Object[]{this}) : this.originalApp;
    }

    public String getOriginalUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1471359557") ? (String) iSurgeon.surgeon$dispatch("-1471359557", new Object[]{this}) : this.originalUrl;
    }

    public String getSourceUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "908566705") ? (String) iSurgeon.surgeon$dispatch("908566705", new Object[]{this}) : this.sourceUrl;
    }

    public String getTargetUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1077367419") ? (String) iSurgeon.surgeon$dispatch("1077367419", new Object[]{this}) : this.targetUrl;
    }

    public String getUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570569932")) {
            return (String) iSurgeon.surgeon$dispatch("570569932", new Object[]{this});
        }
        return !TextUtils.isEmpty(this.targetUrl) ? this.targetUrl : this.sourceUrl;
    }

    public void setSourceUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "430559205")) {
            iSurgeon.surgeon$dispatch("430559205", new Object[]{this, str});
        } else {
            this.sourceUrl = str;
        }
    }

    public void setTargetUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1368414043")) {
            iSurgeon.surgeon$dispatch("1368414043", new Object[]{this, str});
        } else {
            this.targetUrl = str;
        }
    }
}
