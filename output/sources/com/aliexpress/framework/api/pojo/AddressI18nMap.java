package com.aliexpress.framework.api.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressI18nMap {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String cityNavTitle;
    public String hitGray;
    public String provinceNavTitle;
    public String tipBegin;
    public String tipEnd;
    public String tipLink;

    public String getHitGray() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1744932259") ? (String) iSurgeon.surgeon$dispatch("-1744932259", new Object[]{this}) : this.hitGray;
    }

    public void setHitGray(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125421241")) {
            iSurgeon.surgeon$dispatch("125421241", new Object[]{this, str});
        } else {
            this.hitGray = str;
        }
    }
}
