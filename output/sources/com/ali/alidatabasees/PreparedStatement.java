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
    private native void nativeSetBinary(int i12, byte[] bArr, int i13);

    @Keep
    private native void nativeSetDouble(int i12, double d12);

    @Keep
    private native void nativeSetInt(int i12, int i13);

    @Keep
    private native void nativeSetLong(int i12, long j12);

    @Keep
    private native void nativeSetNull(int i12);

    @Keep
    private native void nativeSetString(int i12, String str);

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

    public final void e(int i12, byte[] bArr) {
        nativeSetBinary(i12, bArr, bArr.length);
    }

    public final void f(int i12, double d12) {
        nativeSetDouble(i12, d12);
    }

    public final void g(int i12, int i13) {
        nativeSetInt(i12, i13);
    }

    public final void h(int i12, String str) {
        nativeSetString(i12, str);
    }
}
