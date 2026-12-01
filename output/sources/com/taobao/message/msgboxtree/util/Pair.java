package com.taobao.message.msgboxtree.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Pair<F, S> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final F first;
    public final S second;

    public Pair(F f12, S s12) {
        this.first = f12;
        this.second = s12;
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454718709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1454718709", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Pair pair = (Pair) obj;
            F f12 = this.first;
            if (f12 == null ? pair.first != null : !f12.equals(pair.first)) {
                return false;
            }
            S s12 = this.second;
            S s13 = pair.second;
            if (s12 != null) {
                return s12.equals(s13);
            }
            if (s13 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473784514")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1473784514", new Object[]{this})).intValue();
        }
        F f12 = this.first;
        int iHashCode = (f12 != null ? f12.hashCode() : 0) * 31;
        S s12 = this.second;
        return iHashCode + (s12 != null ? s12.hashCode() : 0);
    }
}
