package com.taobao.message.platform.task.compute.remind.data;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class RemindData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int NONE = 1;
    public static final int NORMAL = 0;
    private static final long serialVersionUID = 1;
    private int transitiveType;
    private int value;

    public int getTransitiveType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1078145933") ? ((Integer) iSurgeon.surgeon$dispatch("1078145933", new Object[]{this})).intValue() : this.transitiveType;
    }

    public int getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533282733") ? ((Integer) iSurgeon.surgeon$dispatch("-533282733", new Object[]{this})).intValue() : this.value;
    }

    public void setTransitiveType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599026357")) {
            iSurgeon.surgeon$dispatch("1599026357", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.transitiveType = i12;
        }
    }

    public void setValue(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097840361")) {
            iSurgeon.surgeon$dispatch("-2097840361", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.value = i12;
        }
    }
}
