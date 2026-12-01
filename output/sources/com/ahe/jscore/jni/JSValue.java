package com.ahe.jscore.jni;

import com.ahe.jscore.sdk.util.DebugUtil;
import com.ahe.jscore.sdk.util.LogUtil;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSValue implements UNIJSValue {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static int index;
    private JSContext context;
    public final String jsonStr;
    public final int tagValue;
    private final long valueRef;

    public JSValue(JSContext jSContext, int i12, long j12, String str) {
        this.context = jSContext;
        this.valueRef = j12;
        this.tagValue = i12;
        this.jsonStr = str;
        jSContext.cacheObj(this);
        index++;
        if (DebugUtil.isDebuggable()) {
            LogUtil.d("jsValue index: " + index + " valueType: " + i12 + " valueRef: " + j12);
        }
    }

    @Override // com.ahe.jscore.jni.UNIJSValue
    public void bindValueRef(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-571999467")) {
            iSurgeon.surgeon$dispatch("-571999467", new Object[]{this, Long.valueOf(j12)});
        }
    }

    public Object callAsFunction(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-417815193")) {
            return iSurgeon.surgeon$dispatch("-417815193", new Object[]{this, objArr});
        }
        JSContext jSContext = this.context;
        if (jSContext == null) {
            return null;
        }
        return execFunction(jSContext.getContextRef(), this.valueRef, objArr);
    }

    public native void destroy(long j12, long j13);

    public native Object execFunction(long j12, long j13, Object... objArr);

    public JSContext getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-286619684") ? (JSContext) iSurgeon.surgeon$dispatch("-286619684", new Object[]{this}) : this.context;
    }

    @Override // com.ahe.jscore.jni.UNIJSValue
    public long getValueRef() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564817720") ? ((Long) iSurgeon.surgeon$dispatch("564817720", new Object[]{this})).longValue() : this.valueRef;
    }

    public boolean isJSONArray() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770534233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("770534233", new Object[]{this})).booleanValue();
        }
        return this.tagValue == 7;
    }

    public boolean isJSONObject() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1946596831")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1946596831", new Object[]{this})).booleanValue();
        }
        return this.tagValue == 8;
    }

    public void release() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461525301")) {
            iSurgeon.surgeon$dispatch("1461525301", new Object[]{this});
            return;
        }
        JSContext jSContext = this.context;
        if (jSContext == null) {
            return;
        }
        destroy(jSContext.getContextRef(), this.valueRef);
        this.context = null;
    }
}
