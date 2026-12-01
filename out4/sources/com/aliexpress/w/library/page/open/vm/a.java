package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends SimpleViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<me1.a> j;

    @NotNull
    public final e0 k;

    public a(@NotNull SimpleRepository simpleRepository, @NotNull io.reactivex.disposables.a aVar) {
        super(simpleRepository);
        e0<me1.a> e0Var = new e0<>();
        e0Var.m((Object) null);
        this.j = e0Var;
        this.k = e0Var;
    }

    @NotNull
    public final LiveData<me1.a> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "946142252") ? (LiveData) iSurgeon.surgeon$dispatch("946142252", new Object[]{this}) : this.k;
    }

    public final void X0(@Nullable me1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703949386")) {
            iSurgeon.surgeon$dispatch("1703949386", new Object[]{this, aVar});
            return;
        }
        if (aVar != null) {
            aVar.g();
        }
        this.j.m(aVar);
    }
}
