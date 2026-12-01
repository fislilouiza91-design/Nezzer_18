package com.taobao.android.protodb;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class RecordSet extends NativeBridgedObject {
    public RecordSet(long j12) {
        super(j12);
    }

    @Keep
    private native long nativeGetRecord();

    @Keep
    private native boolean nativeNext();

    public Record getRecord() {
        long jNativeGetRecord = nativeGetRecord();
        if (jNativeGetRecord > 0) {
            return new Record(jNativeGetRecord);
        }
        return null;
    }

    public boolean next() {
        return nativeNext();
    }
}
