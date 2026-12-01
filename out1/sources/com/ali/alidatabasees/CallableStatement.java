package com.ali.alidatabasees;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CallableStatement extends b {
    @Keep
    private native long nativeExecuteQuery();

    @Keep
    private native long nativeExecuteUpdate();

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
}
