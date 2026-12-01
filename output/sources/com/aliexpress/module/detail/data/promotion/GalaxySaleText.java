package com.aliexpress.module.detail.data.promotion;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class GalaxySaleText implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String color;
    private String type;
    private String value;

    public String getColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "597934034") ? (String) iSurgeon.surgeon$dispatch("597934034", new Object[]{this}) : this.color;
    }

    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1991287455") ? (String) iSurgeon.surgeon$dispatch("-1991287455", new Object[]{this}) : this.type;
    }

    public String getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1367240992") ? (String) iSurgeon.surgeon$dispatch("-1367240992", new Object[]{this}) : this.value;
    }

    public void setColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447513884")) {
            iSurgeon.surgeon$dispatch("-447513884", new Object[]{this, str});
        } else {
            this.color = str;
        }
    }

    public void setType(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893125731")) {
            iSurgeon.surgeon$dispatch("-1893125731", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    public void setValue(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238397546")) {
            iSurgeon.surgeon$dispatch("-1238397546", new Object[]{this, str});
        } else {
            this.value = str;
        }
    }
}
