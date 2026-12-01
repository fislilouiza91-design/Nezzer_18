package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f9 implements Runnable {
    public final /* synthetic */ m9 a;

    public f9(m9 m9Var, n9 n9Var) {
        this.a = m9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.a;
        m9Var.f().g();
        m9Var.k = new g4(m9Var);
        j jVar = new j(m9Var);
        jVar.i();
        m9Var.c = jVar;
        f fVarK = m9Var.K();
        q4 q4Var = m9Var.a;
        com.google.android.gms.common.internal.g.i(q4Var);
        fVarK.c = q4Var;
        j8 j8Var = new j8(m9Var);
        j8Var.i();
        m9Var.i = j8Var;
        b bVar = new b(m9Var);
        bVar.i();
        m9Var.f = bVar;
        e7 e7Var = new e7(m9Var);
        e7Var.i();
        m9Var.h = e7Var;
        a9 a9Var = new a9(m9Var);
        a9Var.i();
        m9Var.e = a9Var;
        m9Var.d = new x3(m9Var);
        if (m9Var.q != m9Var.r) {
            p3 p3VarD = m9Var.d();
            p3VarD.f.c(Integer.valueOf(m9Var.q), Integer.valueOf(m9Var.r), "Not all upload components initialized");
        }
        m9Var.m = true;
        m9Var.f().g();
        j jVar2 = m9Var.c;
        m9.I(jVar2);
        jVar2.N();
        if (m9Var.i.g.a() == 0) {
            a4 a4Var = m9Var.i.g;
            ((ei1.c) m9Var.a()).getClass();
            a4Var.b(System.currentTimeMillis());
        }
        m9Var.D();
    }
}
