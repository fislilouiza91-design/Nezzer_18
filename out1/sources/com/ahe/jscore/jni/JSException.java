package com.ahe.jscore.jni;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSException extends RuntimeException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String exception;
    private final String stack;

    public JSException(String str, String str2) {
        super(str);
        this.exception = str;
        this.stack = str2;
    }

    @Override // java.lang.Throwable
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943809916")) {
            return (String) iSurgeon.surgeon$dispatch("1943809916", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("JSRuntimeException{exception='");
        sb2.append(this.exception);
        sb2.append("', stack='");
        return a0.b(sb2, this.stack, "'}");
    }
}
