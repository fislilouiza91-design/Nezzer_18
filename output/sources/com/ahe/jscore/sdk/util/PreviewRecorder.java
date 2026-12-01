package com.ahe.jscore.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PreviewRecorder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final boolean IS_DEBUG = DebugUtil.isDebuggable();
    private int javaJniCalls = 0;
    private int cppJniCalls = 0;
    private HashMap<String, Integer> viewConstructed = null;

    public void cppJniCalled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159268654")) {
            iSurgeon.surgeon$dispatch("1159268654", new Object[]{this});
        } else {
            this.cppJniCalls++;
        }
    }

    public int getCppJniCalls() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1717021501") ? ((Integer) iSurgeon.surgeon$dispatch("-1717021501", new Object[]{this})).intValue() : this.cppJniCalls;
    }

    public int getJavaJniCalls() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2125363128") ? ((Integer) iSurgeon.surgeon$dispatch("-2125363128", new Object[]{this})).intValue() : this.javaJniCalls;
    }

    public int getJniCalls() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1482190026") ? ((Integer) iSurgeon.surgeon$dispatch("1482190026", new Object[]{this})).intValue() : this.javaJniCalls + this.cppJniCalls;
    }

    public HashMap<String, Integer> getViewConstructed() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1947190037") ? (HashMap) iSurgeon.surgeon$dispatch("1947190037", new Object[]{this}) : this.viewConstructed;
    }

    public void javaJniCalled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240374205")) {
            iSurgeon.surgeon$dispatch("1240374205", new Object[]{this});
        } else {
            this.javaJniCalls++;
        }
    }

    public void recordViewConstructed(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8102279")) {
            iSurgeon.surgeon$dispatch("8102279", new Object[]{this, str});
            return;
        }
        if (IS_DEBUG) {
            if (this.viewConstructed == null) {
                this.viewConstructed = new HashMap<>();
            }
            if (!this.viewConstructed.containsKey(str)) {
                this.viewConstructed.put(str, 1);
            } else {
                Integer num = this.viewConstructed.get(str);
                this.viewConstructed.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        }
    }
}
