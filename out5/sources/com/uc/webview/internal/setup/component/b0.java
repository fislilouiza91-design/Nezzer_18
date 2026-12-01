package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 extends x {
    public final c2 b;
    public final int c;

    public b0(c2 c2Var, int i) {
        this.b = c2Var;
        this.c = i;
        this.a[0] = Long.toString(c2Var.c.a.b);
        i0 i0Var = c2Var.c.c;
        if (i0Var != null) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(i0Var.b(), ".");
            sbB.append(c2Var.c.c.g);
            this.a[1] = sbB.toString();
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (l1 l1Var : c2Var.b.c) {
            if (l1Var.c != null) {
                sb.append(l1Var.a.b);
                sb.append(',');
                sb2.append(l1Var.c.b());
                sb2.append(',');
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
            sb2.setLength(sb2.length() - 1);
        }
        this.a[2] = sb.toString();
        String string = sb2.toString();
        String[] strArr = this.a;
        strArr[3] = string;
        strArr[4] = Long.toString(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        e0.a(sb, this.b.c);
        for (l1 l1Var : this.b.b.c) {
            e0.a(sb, l1Var);
        }
        sb.append("res: ");
        int i = this.c;
        sb.append(i == 0 ? "0" : f0.a(i));
        sb.append(", ");
        sb.setLength(sb.length() - 2);
        sb.append(']');
        return sb.toString();
    }
}
