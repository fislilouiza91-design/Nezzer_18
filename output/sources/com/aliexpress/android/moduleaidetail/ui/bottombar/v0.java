package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a1 f21215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public u0 f21216b;

    public v0(@NotNull a1 a1Var) {
        this.f21215a = a1Var;
    }

    public static void a(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-943809746")) {
            iSurgeon.surgeon$dispatch("-943809746", new Object[]{aVar});
        } else {
            aVar.invoke();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439821124")) {
            iSurgeon.surgeon$dispatch("1439821124", new Object[]{this});
            return;
        }
        u0 u0Var = this.f21216b;
        if (u0Var != null) {
            this.f21215a.b(u0Var);
        }
        this.f21216b = null;
    }

    public final void c(@NotNull kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363867652")) {
            iSurgeon.surgeon$dispatch("-1363867652", new Object[]{this, aVar});
            return;
        }
        u0 u0Var = this.f21216b;
        a1 a1Var = this.f21215a;
        if (u0Var != null) {
            a1Var.b(u0Var);
        }
        u0 u0Var2 = new u0(aVar);
        this.f21216b = u0Var2;
        a1Var.a(u0Var2, 500L);
    }
}
