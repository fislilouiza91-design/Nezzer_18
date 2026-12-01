package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TagContainer implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<TagInfo> children;
    private int max = 100;

    @Nullable
    public List<TagInfo> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1155193588") ? (List) iSurgeon.surgeon$dispatch("1155193588", new Object[]{this}) : this.children;
    }

    public int getMax() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "764644231") ? ((Integer) iSurgeon.surgeon$dispatch("764644231", new Object[]{this})).intValue() : this.max;
    }

    public void setChildren(@Nullable List<TagInfo> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961717592")) {
            iSurgeon.surgeon$dispatch("961717592", new Object[]{this, list});
        } else {
            this.children = list;
        }
    }

    public void setMax(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128997533")) {
            iSurgeon.surgeon$dispatch("-128997533", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.max = i12;
        }
    }
}
