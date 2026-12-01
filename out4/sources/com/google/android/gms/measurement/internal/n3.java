package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n3 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final /* synthetic */ p3 d;

    public n3(p3 p3Var, int i, boolean z, boolean z2) {
        this.d = p3Var;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final void a(String str) {
        this.d.s(this.a, this.b, this.c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.d.s(this.a, this.b, this.c, str, obj, null, null);
    }

    public final void c(Object obj, Object obj2, String str) {
        this.d.s(this.a, this.b, this.c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.d.s(this.a, this.b, this.c, str, obj, obj2, obj3);
    }
}
