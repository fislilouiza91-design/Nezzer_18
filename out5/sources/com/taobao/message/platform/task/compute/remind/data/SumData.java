package com.taobao.message.platform.task.compute.remind.data;

import androidx.annotation.Keep;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class SumData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 1;
    private String typeKey;

    public String getTypeKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "574631462") ? (String) iSurgeon.surgeon$dispatch("574631462", new Object[]{this}) : this.typeKey;
    }

    public void setTypeKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-982547440")) {
            iSurgeon.surgeon$dispatch("-982547440", new Object[]{this, str});
        } else {
            this.typeKey = str;
        }
    }
}
