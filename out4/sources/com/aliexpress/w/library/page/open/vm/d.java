package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends SimpleViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<ne1.c> j;

    @NotNull
    public final e0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull SimpleRepository simpleRepository, @NotNull io.reactivex.disposables.a aVar) {
        super(simpleRepository);
        kotlin.jvm.internal.i.f(aVar, "mDisposable");
        e0<ne1.c> e0Var = new e0<>();
        e0Var.m((Object) null);
        this.j = e0Var;
        this.k = e0Var;
    }

    @NotNull
    public final LiveData<ne1.c> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "869699454") ? (LiveData) iSurgeon.surgeon$dispatch("869699454", new Object[]{this}) : this.k;
    }

    public final void X0(@Nullable ne1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037513784")) {
            iSurgeon.surgeon$dispatch("1037513784", new Object[]{this, cVar});
            return;
        }
        if (cVar != null) {
            cVar.k();
        }
        this.j.m(cVar);
    }
}
