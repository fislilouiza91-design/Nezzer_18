package com.uc.webview.export.multiprocess;

import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l {
    public final int a;
    public final String b;

    public l(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        int i = this.a;
        if (i == 0) {
            str = "NormalRenderProc";
        } else if (i == 1) {
            str = "IsolateRenderProc";
        } else {
            str = i == 2 ? "GPUProc" : "UnknownProc";
        }
        sb.append(str);
        sb.append(", ");
        return a0.b(sb, this.b, "]");
    }
}
