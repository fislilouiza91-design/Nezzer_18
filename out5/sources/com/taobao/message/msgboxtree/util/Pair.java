package com.taobao.message.msgboxtree.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Pair<F, S> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final F first;
    public final S second;

    public Pair(F f, S s) {
        this.first = f;
        this.second = s;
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
            F f = this.first;
            if (f == null ? pair.first != null : !f.equals(pair.first)) {
                return false;
            }
            S s = this.second;
            S s2 = pair.second;
            if (s != null) {
                return s.equals(s2);
            }
            if (s2 == null) {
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
        F f = this.first;
        int iHashCode = (f != null ? f.hashCode() : 0) * 31;
        S s = this.second;
        return iHashCode + (s != null ? s.hashCode() : 0);
    }
}
