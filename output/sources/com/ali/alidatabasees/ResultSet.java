package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ResultSet extends Result {
    @Keep
    private native byte[] nativeGetBinary(int i12);

    @Keep
    private native byte[] nativeGetBinaryByColumnName(String str);

    @Keep
    private native int nativeGetColumnIndex(String str);

    @Keep
    private native String nativeGetColumnName(int i12);

    @Keep
    private native int nativeGetColumnType(int i12);

    @Keep
    private native int nativeGetColumnsCount();

    @Keep
    private native double nativeGetDouble(int i12);

    @Keep
    private native double nativeGetDoubleByColumnName(String str);

    @Keep
    private native int nativeGetInt(int i12);

    @Keep
    private native int nativeGetIntByColumnName(String str);

    @Keep
    private native long nativeGetLong(int i12);

    @Keep
    private native long nativeGetLongByColumnName(String str);

    @Keep
    private native String nativeGetString(int i12);

    @Keep
    private native String nativeGetStringByColumnName(String str);

    @Keep
    private native boolean nativeNext();

    public final byte[] b(int i12) {
        return nativeGetBinary(i12);
    }

    public final byte[] c(String str) {
        return nativeGetBinaryByColumnName(str);
    }

    public final int d(String str) {
        return nativeGetColumnIndex(str);
    }

    public final String e(int i12) {
        return nativeGetColumnName(i12);
    }

    public final int f(int i12) {
        return nativeGetColumnType(i12);
    }

    public final int g() {
        return nativeGetColumnsCount();
    }

    public final double h(int i12) {
        return nativeGetDouble(i12);
    }

    public final double i(String str) {
        return nativeGetDoubleByColumnName(str);
    }

    public final int j(int i12) {
        return nativeGetInt(i12);
    }

    public final int k(String str) {
        return nativeGetIntByColumnName(str);
    }

    public final long l(int i12) {
        return nativeGetLong(i12);
    }

    public final long m(String str) {
        return nativeGetLongByColumnName(str);
    }

    public final String n(int i12) {
        return nativeGetString(i12);
    }

    public final String o(String str) {
        return nativeGetStringByColumnName(str);
    }

    public final boolean p() {
        return nativeNext();
    }
}
