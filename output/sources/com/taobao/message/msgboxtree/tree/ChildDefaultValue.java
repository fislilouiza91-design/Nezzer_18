package com.taobao.message.msgboxtree.tree;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ChildDefaultValue {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private Map<String, Computed> computedMap;
    private boolean isVirtual;
    private int syncMode;

    public Map<String, Computed> getComputedMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "314561944") ? (Map) iSurgeon.surgeon$dispatch("314561944", new Object[]{this}) : this.computedMap;
    }

    public int getSyncMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1602406989") ? ((Integer) iSurgeon.surgeon$dispatch("1602406989", new Object[]{this})).intValue() : this.syncMode;
    }

    public boolean isVirtual() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1294863535") ? ((Boolean) iSurgeon.surgeon$dispatch("-1294863535", new Object[]{this})).booleanValue() : this.isVirtual;
    }

    public void setComputedMap(Map<String, Computed> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623227658")) {
            iSurgeon.surgeon$dispatch("-1623227658", new Object[]{this, map});
        } else {
            this.computedMap = map;
        }
    }

    public void setSyncMode(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954208523")) {
            iSurgeon.surgeon$dispatch("-954208523", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.syncMode = i12;
        }
    }

    public void setVirtual(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747626111")) {
            iSurgeon.surgeon$dispatch("-747626111", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isVirtual = z12;
        }
    }
}
