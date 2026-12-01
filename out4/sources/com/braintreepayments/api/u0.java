package com.braintreepayments.api;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 {
    public final z a;
    public final s1 b;

    public u0(@NonNull z zVar) {
        s1 s1Var = new s1();
        this.a = zVar;
        this.b = s1Var;
    }

    @Deprecated
    public final void a(@NonNull FragmentActivity fragmentActivity, @NonNull v0 v0Var) {
        t0 t0Var = new t0(this, fragmentActivity.getApplicationContext(), new w0(), v0Var);
        z zVar = this.a;
        zVar.getClass();
        zVar.b(new u(zVar, t0Var));
    }
}
