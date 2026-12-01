package com.uc.webview.internal.setup.component;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u extends v {
    /* JADX WARN: Illegal instructions before constructor call */
    public u(l1 l1Var, int i) {
        r1 r1Var = l1Var.a;
        super(r1Var, l1Var.c);
        Arrays.fill(this.a, (Object) null);
        this.a[0] = Long.toString(r1Var.b);
        this.a[1] = Long.toString(i);
    }

    @Override // com.uc.webview.internal.setup.component.v
    public final String toString() {
        return "error: " + this.a[1] + ", " + super.toString();
    }
}
