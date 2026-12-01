package com.uc.webview.internal.setup.component;

import java.util.Collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class w extends x {
    public final l1[] b;

    public w(Collection collection) {
        this.b = (l1[]) collection.toArray(new l1[collection.size()]);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        int i = 0;
        while (true) {
            l1[] l1VarArr = this.b;
            if (i >= l1VarArr.length) {
                break;
            }
            l1 l1Var = l1VarArr[i];
            if (l1Var != null) {
                sb.append(l1Var.a.b);
                sb.append(',');
                if (l1Var.a()) {
                    sb2.append(l1Var.a.b);
                    sb2.append(',');
                }
                i0 i0Var = l1Var.c;
                if (i0Var != null) {
                    sb3.append(i0Var.b());
                    int[] iArr = {1, 2};
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 2) {
                            sb3.append('.');
                            sb3.append(l1Var.c.g);
                            break;
                        } else {
                            if (l1Var.a.b == iArr[i2]) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                    sb3.append(',');
                }
            }
            i++;
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
            this.a[0] = sb.toString();
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
            this.a[1] = sb2.toString();
        }
        if (sb3.length() > 0) {
            sb3.setLength(sb3.length() - 1);
            this.a[2] = sb3.toString();
        }
    }

    public String a() {
        return ", ";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (l1 l1Var : this.b) {
            e0.a(sb, l1Var);
        }
        sb.append(a());
        sb.setLength(sb.length() - 2);
        sb.append(']');
        return sb.toString();
    }
}
