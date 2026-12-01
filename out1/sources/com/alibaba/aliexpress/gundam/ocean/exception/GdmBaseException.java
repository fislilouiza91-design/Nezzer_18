package com.alibaba.aliexpress.gundam.ocean.exception;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmBaseException extends Exception {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -2431196726844826744L;
    private boolean needFreshToken;
    private String trackURL;

    public GdmBaseException() {
    }

    public String getTrackURL() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1791873526") ? (String) iSurgeon.surgeon$dispatch("1791873526", new Object[]{this}) : this.trackURL;
    }

    public boolean isNeedRefreshToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1468601684") ? ((Boolean) iSurgeon.surgeon$dispatch("-1468601684", new Object[]{this})).booleanValue() : this.needFreshToken;
    }

    public void setNeedRefreshToken(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491888550")) {
            iSurgeon.surgeon$dispatch("491888550", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needFreshToken = z10;
        }
    }

    public void setTrackURL(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168823384")) {
            iSurgeon.surgeon$dispatch("-168823384", new Object[]{this, str});
        } else {
            this.trackURL = str;
        }
    }

    public GdmBaseException(Throwable th2) {
        super(th2);
    }

    public GdmBaseException(String str) {
        super(str);
    }

    public GdmBaseException(String str, Throwable th2) {
        super(str, th2);
    }
}
