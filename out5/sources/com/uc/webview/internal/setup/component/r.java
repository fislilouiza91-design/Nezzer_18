package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends t {
    public final boolean c;
    public final boolean d;
    public final int e;

    public r(boolean z, boolean z2, boolean z3, int i, boolean z4) {
        super("", null);
        this.c = z2;
        this.d = z3;
        this.e = i;
        this.a[0] = Long.toString(z ? 1L : 0L);
        this.a[1] = Long.toString(z2 ? 1L : 0L);
        this.a[2] = Long.toString(z3 ? 1L : 0L);
        this.a[3] = Long.toString(z4 ? 1L : 0L);
        this.a[4] = Long.toString(i);
        this.a[5] = Long.toString(1L);
    }

    @Override // com.uc.webview.internal.setup.component.t
    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a[0]);
        for (int i = 1; i < this.a.length; i++) {
            sb.append(',');
            sb.append(this.a[i]);
        }
        return sb.toString();
    }
}
