package com.uc.webview.internal.setup.component;

import com.taobao.analysis.v3.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends t {
    public z(String str, int i12) {
        super(str, Integer.toString(i12));
    }

    public z(n nVar, int i12, String str) {
        super("", Integer.toString(nVar.f49560d));
        int i13 = nVar.f49559c;
        if (i13 != i12) {
            this.f49630a[1] = Integer.toBinaryString(nVar.f49559c) + Constants.Symbol.COLON + Integer.toBinaryString(i12);
        } else {
            this.f49630a[1] = Integer.toBinaryString(i13);
        }
        this.f49630a[4] = Long.toString(k.f49544a < 0 ? 1L : 0L);
        this.f49630a[5] = Long.toString(1L);
        this.f49630a[2] = str;
    }
}
