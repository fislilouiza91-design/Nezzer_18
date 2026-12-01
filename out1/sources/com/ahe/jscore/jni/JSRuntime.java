package com.ahe.jscore.jni;

import androidx.fragment.app.h0;
import com.ahe.jscore.sdk.AHEJSRuntimeCacheManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSRuntime {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final Map<Long, JSContext> ctxRefs = h0.a();
    private long runtimeRef = create();
    private final JSGlobalContext globalContext = new JSGlobalContext();

    private native long create();

    private native void destroy(long j10);

    private native void runGC(long j10);

    public JSGlobalContext getGlobalContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236321059") ? (JSGlobalContext) iSurgeon.surgeon$dispatch("236321059", new Object[]{this}) : this.globalContext;
    }

    public long getRuntimeRef() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1205235322") ? ((Long) iSurgeon.surgeon$dispatch("-1205235322", new Object[]{this})).longValue() : this.runtimeRef;
    }

    public void release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525360164")) {
            iSurgeon.surgeon$dispatch("-1525360164", new Object[]{this});
            return;
        }
        AHEJSRuntimeCacheManager.INSTANCE.clearRuntimeCache(this);
        destroy(this.runtimeRef);
        this.runtimeRef = 0L;
    }

    public void removeContext(JSContext jSContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145633197")) {
            iSurgeon.surgeon$dispatch("-145633197", new Object[]{this, jSContext});
        } else {
            if (jSContext == null) {
                return;
            }
            this.ctxRefs.remove(Long.valueOf(jSContext.getContextRef()));
        }
    }

    public void storeContext(JSContext jSContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198855764")) {
            iSurgeon.surgeon$dispatch("198855764", new Object[]{this, jSContext});
        } else {
            if (jSContext == null) {
                return;
            }
            this.ctxRefs.put(Long.valueOf(jSContext.getContextRef()), jSContext);
        }
    }

    public void syncGarbageCollection() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745541525")) {
            iSurgeon.surgeon$dispatch("-745541525", new Object[]{this});
            return;
        }
        long j10 = this.runtimeRef;
        if (j10 <= 0) {
            return;
        }
        runGC(j10);
    }
}
