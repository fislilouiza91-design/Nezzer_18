package com.iap.ac.android.common.rpc;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcRequest implements Serializable {
    public final String operationType;
    public final Object request;
    private RpcAppInfo rpcAppInfo;

    public RpcRequest(String str, Object obj) {
        this.operationType = str;
        this.request = obj;
    }

    @Nullable
    public RpcAppInfo getRpcAppInfo() {
        return this.rpcAppInfo;
    }

    public void setRpcAppInfo(@Nullable RpcAppInfo rpcAppInfo) {
        this.rpcAppInfo = rpcAppInfo;
    }
}
