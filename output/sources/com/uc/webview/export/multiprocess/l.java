package com.uc.webview.export.multiprocess;

import aq0.a0;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49360b;

    public l(int i12, String str) {
        this.f49359a = i12;
        this.f49360b = str;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("[");
        int i12 = this.f49359a;
        if (i12 == 0) {
            str = "NormalRenderProc";
        } else if (i12 == 1) {
            str = "IsolateRenderProc";
        } else {
            str = i12 == 2 ? "GPUProc" : "UnknownProc";
        }
        sb2.append(str);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        return a0.b(sb2, this.f49360b, "]");
    }
}
