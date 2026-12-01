package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class d0 extends x {
    public final c2 b;
    public final int c;
    public final int d;
    public final File e;

    public d0(c2 c2Var) {
        this(c2Var, -100000, -100000, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        sb.append(this.b.e);
        sb.append(":[");
        sb.append(this.b.b.d);
        sb.append(", ");
        sb.append(this.b.c);
        if (this.e != null) {
            sb.append(", ");
            sb.append((Object) this.e.getName());
        }
        sb.append(']');
        if (this.c != -100000) {
            sb.append(", res: ");
            sb.append(this.c);
            sb.append(", err: ");
            sb.append(this.d);
        }
        sb.append('}');
        return sb.toString();
    }

    public d0(c2 c2Var, int i, int i2, File file) {
        this.b = c2Var;
        this.c = i;
        this.d = i2;
        this.e = file;
        this.a[0] = Long.toString(c2Var.e);
        this.a[1] = Long.toString(c2Var.c.a.b);
        l1 l1Var = c2Var.b.d.a;
        if (l1Var != null) {
            this.a[2] = Long.toString(l1Var.a.b);
        }
        l1 l1Var2 = c2Var.b.d.b;
        if (l1Var2 != null) {
            this.a[3] = Long.toString(l1Var2.a.b);
        }
        if (i != -100000) {
            this.a[4] = i + ":" + i2;
        }
        i0 i0Var = c2Var.c.c;
        if (i0Var != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(i0Var.i);
            sb.append(".");
            sb.append(TextUtils.isEmpty(i0Var.k) ? i0Var.j : i0Var.k);
            this.a[5] = sb.toString();
        }
    }
}
