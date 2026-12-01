package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class t implements x70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.order.ui.c0 a;

    @Override // x70.c
    public final boolean I0(@NotNull x70.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1607112086")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1607112086", new Object[]{this, fVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "event");
        return false;
    }

    public final void a() {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941853805")) {
            iSurgeon.surgeon$dispatch("941853805", new Object[]{this});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.a;
        if (c0Var != null && (rVarB = c0Var.b()) != null) {
            rVarB.l(this);
        }
        this.a = null;
    }

    public final void b(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812505224")) {
            iSurgeon.surgeon$dispatch("-1812505224", new Object[]{this, c0Var});
            return;
        }
        kotlin.jvm.internal.i.f(c0Var, "ctx");
        this.a = c0Var;
        c0Var.b().f(this, this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1123470094")) {
            iSurgeon2.surgeon$dispatch("-1123470094", new Object[]{this, c0Var});
        }
    }
}
