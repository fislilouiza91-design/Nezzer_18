package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ResultSet extends Result {
    @Keep
    private native byte[] nativeGetBinary(int i10);

    @Keep
    private native byte[] nativeGetBinaryByColumnName(String str);

    @Keep
    private native int nativeGetColumnIndex(String str);

    @Keep
    private native String nativeGetColumnName(int i10);

    @Keep
    private native int nativeGetColumnType(int i10);

    @Keep
    private native int nativeGetColumnsCount();

    @Keep
    private native double nativeGetDouble(int i10);

    @Keep
    private native double nativeGetDoubleByColumnName(String str);

    @Keep
    private native int nativeGetInt(int i10);

    @Keep
    private native int nativeGetIntByColumnName(String str);

    @Keep
    private native long nativeGetLong(int i10);

    @Keep
    private native long nativeGetLongByColumnName(String str);

    @Keep
    private native String nativeGetString(int i10);

    @Keep
    private native String nativeGetStringByColumnName(String str);

    @Keep
    private native boolean nativeNext();

    public final byte[] b(int i10) {
        return nativeGetBinary(i10);
    }

    public final byte[] c(String str) {
        return nativeGetBinaryByColumnName(str);
    }

    public final int d(String str) {
        return nativeGetColumnIndex(str);
    }

    public final String e(int i10) {
        return nativeGetColumnName(i10);
    }

    public final int f(int i10) {
        return nativeGetColumnType(i10);
    }

    public final int g() {
        return nativeGetColumnsCount();
    }

    public final double h(int i10) {
        return nativeGetDouble(i10);
    }

    public final double i(String str) {
        return nativeGetDoubleByColumnName(str);
    }

    public final int j(int i10) {
        return nativeGetInt(i10);
    }

    public final int k(String str) {
        return nativeGetIntByColumnName(str);
    }

    public final long l(int i10) {
        return nativeGetLong(i10);
    }

    public final long m(String str) {
        return nativeGetLongByColumnName(str);
    }

    public final String n(int i10) {
        return nativeGetString(i10);
    }

    public final String o(String str) {
        return nativeGetStringByColumnName(str);
    }

    public final boolean p() {
        return nativeNext();
    }
}
