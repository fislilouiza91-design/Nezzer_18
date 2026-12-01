package com.aliexpress.module.placeorder.biz.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BadgeTagContainer implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<BadgeTag> children;
    private int max = 100;

    @Nullable
    public List<BadgeTag> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "250819431") ? (List) iSurgeon.surgeon$dispatch("250819431", new Object[]{this}) : this.children;
    }

    public int getMax() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1844992890") ? ((Integer) iSurgeon.surgeon$dispatch("1844992890", new Object[]{this})).intValue() : this.max;
    }

    public void setChildren(@Nullable List<BadgeTag> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304077499")) {
            iSurgeon.surgeon$dispatch("-1304077499", new Object[]{this, list});
        } else {
            this.children = list;
        }
    }

    public void setMax(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997927472")) {
            iSurgeon.surgeon$dispatch("-997927472", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.max = i12;
        }
    }
}
