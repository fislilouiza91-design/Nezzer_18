package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class v extends x {
    public final r1 b;
    public final i0 c;

    public v(r1 r1Var, i0 i0Var) {
        this.b = r1Var;
        this.c = i0Var;
        this.a[0] = Long.toString(r1Var.b);
        a();
    }

    public final void a() {
        i0 i0Var = this.c;
        if (i0Var == null) {
            return;
        }
        String str = i0Var.i;
        String[] strArr = this.a;
        strArr[1] = str;
        strArr[2] = i0Var.j;
        File file = i0Var.c;
        if (file != null && file.isFile()) {
            this.a[3] = Long.toString(this.c.c.length());
        }
        this.a[4] = this.c.g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.a);
        if (this.c != null) {
            sb.append('(');
            i0 i0Var = this.c;
            if (i0Var != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i0Var.i);
                sb2.append(".");
                sb2.append(TextUtils.isEmpty(i0Var.k) ? i0Var.j : i0Var.k);
                sb.append(sb2.toString());
                if (this.c.c != null) {
                    sb.append((char) 8595);
                }
            }
            sb.append(')');
        }
        return sb.toString();
    }
}
