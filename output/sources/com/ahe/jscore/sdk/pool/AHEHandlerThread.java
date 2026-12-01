package com.ahe.jscore.sdk.pool;

import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEHandlerThread extends HandlerThread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int threadId;

    public AHEHandlerThread(String str) {
        super(str);
    }

    @Override // android.os.HandlerThread
    public int getThreadId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "169252041") ? ((Integer) iSurgeon.surgeon$dispatch("169252041", new Object[]{this})).intValue() : this.threadId;
    }

    public void setThreadId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862628345")) {
            iSurgeon.surgeon$dispatch("1862628345", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.threadId = i12;
        }
    }

    public AHEHandlerThread(String str, int i12) {
        super(str, i12);
    }
}
