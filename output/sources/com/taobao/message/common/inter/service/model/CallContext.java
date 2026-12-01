package com.taobao.message.common.inter.service.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CallContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String identifier;
    private String traceId;

    private CallContext() {
    }

    public static CallContext obtain(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565751277")) {
            return (CallContext) iSurgeon.surgeon$dispatch("565751277", new Object[]{str});
        }
        CallContext callContext = new CallContext();
        callContext.setIdentifier(str);
        callContext.setTraceId(UUID.randomUUID().toString());
        return callContext;
    }

    public String getIdentifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1662963201") ? (String) iSurgeon.surgeon$dispatch("1662963201", new Object[]{this}) : this.identifier;
    }

    public String getTraceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "191902750") ? (String) iSurgeon.surgeon$dispatch("191902750", new Object[]{this}) : this.traceId;
    }

    public CallContext setIdentifier(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1558591513")) {
            return (CallContext) iSurgeon.surgeon$dispatch("1558591513", new Object[]{this, str});
        }
        this.identifier = str;
        return this;
    }

    public CallContext setTraceId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905551732")) {
            return (CallContext) iSurgeon.surgeon$dispatch("905551732", new Object[]{this, str});
        }
        this.traceId = str;
        return this;
    }
}
