package com.iap.ac.android.common.rpc.model;

import anet.channel.session.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcExceptionInterceptResult {
    public boolean isHandled;
    public Object response;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RpcExceptionInterceptResult{isHandled=");
        sb2.append(this.isHandled);
        sb2.append(", response=");
        return h.c(sb2, this.response, '}');
    }
}
