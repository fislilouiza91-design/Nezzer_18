package com.google.android.gms.measurement.internal;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m8 implements Runnable {
    public final /* synthetic */ m9 a;
    public final /* synthetic */ Runnable b;

    public m8(m9 m9Var, Runnable runnable) {
        this.a = m9Var;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m9 m9Var = this.a;
        m9Var.e();
        m9Var.f().g();
        if (m9Var.p == null) {
            m9Var.p = new ArrayList();
        }
        m9Var.p.add(this.b);
        m9Var.u();
    }
}
