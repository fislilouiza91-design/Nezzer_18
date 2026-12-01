package com.uc.webview.internal.setup.component;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q0 {
    public final l1[] a;
    public final l1[] b;
    public final l1[] c;
    public final p0 d = new p0();

    public q0(int i, j0 j0Var) {
        int i2;
        int i3 = 0;
        int i4 = 1;
        if (i == 109 || i == 108) {
            l1[] l1VarArr = {l1.a(100)};
            this.c = l1VarArr;
            this.a = l1VarArr;
            this.b = new l1[0];
            return;
        }
        l1 l1VarA = b.a(j0Var);
        int[] iArr = {1, 2};
        int[] iArr2 = {3, 4};
        int i5 = l1VarA != null ? 1 : 0;
        l1[] l1VarArr2 = new l1[i5 + 4];
        this.c = l1VarArr2;
        l1[] l1VarArr3 = new l1[i5 + 2];
        this.a = l1VarArr3;
        this.b = new l1[2];
        if (l1VarA != null) {
            l1VarArr2[0] = l1VarA;
            l1VarArr3[0] = l1VarA;
            i2 = 1;
        } else {
            i2 = 0;
            i4 = 0;
        }
        int i6 = 0;
        while (i6 < 2) {
            l1 l1VarA2 = l1.a(iArr[i6]);
            this.c[i4] = l1VarA2;
            this.a[i2] = l1VarA2;
            i6++;
            i2++;
            i4++;
        }
        int i7 = 0;
        while (i3 < 2) {
            l1 l1VarA3 = l1.a(iArr2[i3]);
            this.c[i4] = l1VarA3;
            this.b[i7] = l1VarA3;
            i3++;
            i7++;
            i4++;
        }
    }

    public final l1 a(String str, boolean z) {
        i0 i0Var;
        for (l1 l1Var : this.a) {
            if ((!z || l1Var.a()) && (i0Var = l1Var.c) != null && str.equals(i0Var.j)) {
                return l1Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        l1 l1Var = this.d.a;
        if (l1Var != null) {
            sb.append(l1Var.a.a);
            if (this.d.b != null) {
                sb.append(", ");
                sb.append(this.d.b.a.a);
            }
        } else {
            for (l1 l1Var2 : this.c) {
                sb.append(l1Var2.a.a);
                sb.append(", ");
            }
            sb.setLength(sb.length() - 2);
        }
        sb.append(']');
        return sb.toString();
    }

    public final boolean a(l1 l1Var, boolean z) {
        l1 l1VarA;
        for (l1 l1Var2 : this.b) {
            i0 i0Var = l1Var2.c;
            if (i0Var != null && l1Var.c.g.equals(i0Var.j) && (l1VarA = a(l1Var2.c.g, z)) != null) {
                p0 p0Var = this.d;
                p0Var.a = l1VarA;
                p0Var.b = l1Var2;
                return true;
            }
        }
        return false;
    }
}
