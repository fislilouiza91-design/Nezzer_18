package com.taobao.message.platform.task.compute.remind.data;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class SelfValueData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private String typeKey;
    private String valueKey;

    public String getTypeKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2015866848") ? (String) iSurgeon.surgeon$dispatch("2015866848", new Object[]{this}) : this.typeKey;
    }

    public String getValueKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "959094313") ? (String) iSurgeon.surgeon$dispatch("959094313", new Object[]{this}) : this.valueKey;
    }

    public void setTypeKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "746076566")) {
            iSurgeon.surgeon$dispatch("746076566", new Object[]{this, str});
        } else {
            this.typeKey = str;
        }
    }

    public void setValueKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-215175211")) {
            iSurgeon.surgeon$dispatch("-215175211", new Object[]{this, str});
        } else {
            this.valueKey = str;
        }
    }
}
