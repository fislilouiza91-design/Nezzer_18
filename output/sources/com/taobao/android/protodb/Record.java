package com.taobao.android.protodb;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class Record extends NativeBridgedObject {
    public Record(long j12) {
        super(j12);
    }

    @Keep
    private native double nativeGetDouble(long j12, int i12);

    @Keep
    private native double nativeGetDoubleByColumnName(long j12, String str);

    @Keep
    private native float nativeGetFloat(long j12, int i12);

    @Keep
    private native float nativeGetFloatByColumnName(long j12, String str);

    @Keep
    private native int nativeGetInt(long j12, int i12);

    @Keep
    private native int nativeGetIntByColumnName(long j12, String str);

    @Keep
    private native long nativeGetLong(long j12, int i12);

    @Keep
    private native long nativeGetLongByColumnName(long j12, String str);

    @Keep
    private native String nativeGetString(long j12, int i12);

    @Keep
    private native String nativeGetStringByColumnName(long j12, String str);

    public double getDouble(int i12) {
        return nativeGetDouble(getNativePointer(), i12);
    }

    public float getFloat(int i12) {
        return nativeGetFloat(getNativePointer(), i12);
    }

    public int getInt(int i12) {
        return nativeGetInt(getNativePointer(), i12);
    }

    public Long getLong(int i12) {
        return Long.valueOf(nativeGetLong(getNativePointer(), i12));
    }

    public String getString(int i12) {
        return nativeGetString(getNativePointer(), i12);
    }

    public double getDouble(String str) {
        return nativeGetDoubleByColumnName(getNativePointer(), str);
    }

    public float getFloat(String str) {
        return nativeGetFloatByColumnName(getNativePointer(), str);
    }

    public int getInt(String str) {
        return nativeGetIntByColumnName(getNativePointer(), str);
    }

    public long getLong(String str) {
        return nativeGetLongByColumnName(getNativePointer(), str);
    }

    public String getString(String str) {
        return nativeGetStringByColumnName(getNativePointer(), str);
    }
}
