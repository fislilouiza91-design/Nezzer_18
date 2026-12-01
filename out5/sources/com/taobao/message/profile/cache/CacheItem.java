package com.taobao.message.profile.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CacheItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Object value;

    public CacheItem(Object obj) {
        this.value = obj;
    }

    public Object getValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2017933165") ? iSurgeon.surgeon$dispatch("-2017933165", new Object[]{this}) : this.value;
    }

    public void setValue(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "469180583")) {
            iSurgeon.surgeon$dispatch("469180583", new Object[]{this, obj});
        } else {
            this.value = obj;
        }
    }
}
