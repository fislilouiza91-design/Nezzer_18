package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PreparedStatement extends b {
    @Keep
    private native void nativeAddBatch();

    @Keep
    private native long nativeExecuteQuery();

    @Keep
    private native long nativeExecuteUpdate();

    @Keep
    private native int nativeGetParamsCount();

    @Keep
    private native void nativeSetBinary(int i10, byte[] bArr, int i11);

    @Keep
    private native void nativeSetDouble(int i10, double d10);

    @Keep
    private native void nativeSetInt(int i10, int i11);

    @Keep
    private native void nativeSetLong(int i10, long j10);

    @Keep
    private native void nativeSetNull(int i10);

    @Keep
    private native void nativeSetString(int i10, String str);

    public final ResultSet b() {
        long jNativeExecuteQuery = nativeExecuteQuery();
        if (jNativeExecuteQuery != 0) {
            return new ResultSet(jNativeExecuteQuery);
        }
        return null;
    }

    public final Result c() {
        long jNativeExecuteUpdate = nativeExecuteUpdate();
        if (jNativeExecuteUpdate != 0) {
            return new Result(jNativeExecuteUpdate);
        }
        return null;
    }

    public final int d() {
        return nativeGetParamsCount();
    }

    public final void e(int i10, byte[] bArr) {
        nativeSetBinary(i10, bArr, bArr.length);
    }

    public final void f(int i10, double d10) {
        nativeSetDouble(i10, d10);
    }

    public final void g(int i10, int i11) {
        nativeSetInt(i10, i11);
    }

    public final void h(int i10, String str) {
        nativeSetString(i10, str);
    }
}
