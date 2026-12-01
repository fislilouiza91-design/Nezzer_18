package com.uc.webview.internal.setup.component;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l1 f49576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l1 f49577b;

    public final String toString() {
        l1 l1Var = this.f49576a;
        if (l1Var == null) {
            return "";
        }
        if (this.f49577b == null) {
            return l1Var.toString();
        }
        return "[" + this.f49576a + AVFSCacheConstants.COMMA_SEP + this.f49577b + "]";
    }
}
