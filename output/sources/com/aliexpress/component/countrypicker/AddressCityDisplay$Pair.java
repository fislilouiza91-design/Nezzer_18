package com.aliexpress.component.countrypicker;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AddressCityDisplay$Pair implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String key;
    public String value;

    public AddressCityDisplay$Pair(String str, String str2) {
        this.key = str;
        this.value = str2;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "869452153") ? (String) iSurgeon.surgeon$dispatch("869452153", new Object[]{this}) : this.value;
    }

    public AddressCityDisplay$Pair() {
    }
}
