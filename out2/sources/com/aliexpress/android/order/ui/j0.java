package com.aliexpress.android.order.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j0 implements nz.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i0 a;

    public j0(i0 i0Var) {
        this.a = i0Var;
    }

    @Override // nz.c
    public final void b(int i, @NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53158315")) {
            iSurgeon.surgeon$dispatch("53158315", new Object[]{this, Integer.valueOf(i), str, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "errorMessage");
        boolean zB = k0.a.c(i).b();
        i0 i0Var = this.a;
        i0.s(i0Var, zB);
        i0Var.d.invoke();
    }

    @Override // nz.c
    public final void f(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715037373")) {
            iSurgeon.surgeon$dispatch("-1715037373", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
        }
    }

    @Override // nz.c
    public final boolean k(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940423846")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("940423846", new Object[]{this, str, Integer.valueOf(i)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "productId");
        return false;
    }

    @Override // nz.c
    public final void o(@NotNull nz.d dVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962832781")) {
            iSurgeon.surgeon$dispatch("-962832781", new Object[]{this, dVar, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "state");
        k0.a aVarB = k0.a.b(dVar.b(), dVar.d(), dVar.f());
        boolean zB = aVarB.b();
        i0 i0Var = this.a;
        i0.s(i0Var, zB);
        if (!aVarB.b()) {
            i0Var.d.invoke();
        }
        if (aVarB.a()) {
            i0.t(i0Var, dVar, z);
        }
    }
}
