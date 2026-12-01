package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends t {
    public z(String str, int i) {
        super(str, Integer.toString(i));
    }

    public z(n nVar, int i, String str) {
        super("", Integer.toString(nVar.d));
        int i2 = nVar.c;
        if (i2 != i) {
            this.a[1] = Integer.toBinaryString(nVar.c) + ":" + Integer.toBinaryString(i);
        } else {
            this.a[1] = Integer.toBinaryString(i2);
        }
        this.a[4] = Long.toString(k.a < 0 ? 1L : 0L);
        this.a[5] = Long.toString(1L);
        this.a[2] = str;
    }
}
