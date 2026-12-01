package com.google.android.gms.internal.auth;

import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p2 implements w2 {
    public final l2 a;
    public final i3 b;
    public final j1 c;

    public p2(i3 i3Var, j1 j1Var, l2 l2Var) {
        this.b = i3Var;
        this.c = j1Var;
        this.a = l2Var;
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final void a(Object obj) {
        this.b.e(obj);
        this.c.b(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final boolean b(s1 s1Var, s1 s1Var2) {
        i3 i3Var = this.b;
        return i3Var.b(s1Var).equals(i3Var.b(s1Var2));
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final int c(s1 s1Var) {
        return this.b.b(s1Var).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final void d(Object obj, byte[] bArr, int i, int i2, a1 a1Var) throws IOException {
        s1 s1Var = (s1) obj;
        if (s1Var.zzc == j3.e) {
            s1Var.zzc = j3.a();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final void e(Object obj, Object obj2) {
        Class cls = x2.a;
        i3 i3Var = this.b;
        i3Var.f(obj, i3Var.c(i3Var.b(obj), i3Var.b(obj2)));
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final boolean f(Object obj) {
        this.c.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.auth.w2
    public final s1 zzd() {
        l2 l2Var = this.a;
        if (l2Var instanceof s1) {
            return ((s1) l2Var).b();
        }
        q1 q1Var = (q1) ((s1) l2Var).h(5);
        if (!q1Var.b.g()) {
            return q1Var.b;
        }
        s1 s1Var = q1Var.b;
        s1Var.getClass();
        t2.c.a(s1Var.getClass()).a(s1Var);
        s1Var.d();
        return q1Var.b;
    }
}
