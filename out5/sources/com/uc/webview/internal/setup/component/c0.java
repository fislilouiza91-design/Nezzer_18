package com.uc.webview.internal.setup.component;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 extends w {
    public final int c;

    public c0(ArrayList arrayList, int i) {
        super(arrayList);
        this.c = i;
        this.a[4] = Long.toString(i);
        this.a[5] = Long.toString(1L);
    }

    @Override // com.uc.webview.internal.setup.component.w
    public final String a() {
        StringBuilder sb = new StringBuilder("res: ");
        int i = this.c;
        return aq0.a0.b(sb, i == 0 ? "0" : f0.a(i), ", ");
    }
}
