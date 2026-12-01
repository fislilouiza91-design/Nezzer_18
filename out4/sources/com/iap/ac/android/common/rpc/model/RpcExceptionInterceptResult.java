package com.iap.ac.android.common.rpc.model;

import anet.channel.session.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcExceptionInterceptResult {
    public boolean isHandled;
    public Object response;

    public String toString() {
        StringBuilder sb = new StringBuilder("RpcExceptionInterceptResult{isHandled=");
        sb.append(this.isHandled);
        sb.append(", response=");
        return h.c(sb, this.response, '}');
    }
}
