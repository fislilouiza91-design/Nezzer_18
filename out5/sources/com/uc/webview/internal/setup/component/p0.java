package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p0 {
    public l1 a;
    public l1 b;

    public final String toString() {
        l1 l1Var = this.a;
        if (l1Var == null) {
            return "";
        }
        if (this.b == null) {
            return l1Var.toString();
        }
        return "[" + this.a + ", " + this.b + "]";
    }
}
