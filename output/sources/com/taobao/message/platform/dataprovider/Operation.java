package com.taobao.message.platform.dataprovider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Operation<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ADD = 0;
    public static final int CLEAR = 2;
    public static final int REMOVE = 1;
    private T data;
    private int index;
    private int operation;

    public Operation(int i12, int i13, T t7) {
        this.operation = i12;
        this.index = i13;
        this.data = t7;
    }

    public T getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-253714345") ? (T) iSurgeon.surgeon$dispatch("-253714345", new Object[]{this}) : this.data;
    }

    public int getIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1018659162") ? ((Integer) iSurgeon.surgeon$dispatch("-1018659162", new Object[]{this})).intValue() : this.index;
    }

    public int getOperation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2052187633") ? ((Integer) iSurgeon.surgeon$dispatch("2052187633", new Object[]{this})).intValue() : this.operation;
    }
}
