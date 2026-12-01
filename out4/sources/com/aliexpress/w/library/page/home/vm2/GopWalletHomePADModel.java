package com.aliexpress.w.library.page.home.vm2;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.rep.WalletHomePADRepository;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class GopWalletHomePADModel extends BaseFloorContainerViewModel<Map<String, ? extends String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<Map<String, String>> s;

    @NotNull
    public final WalletHomePADRepository t;

    /* JADX WARN: Illegal instructions before constructor call */
    public GopWalletHomePADModel(@NotNull e0<Map<String, String>> e0Var, @NotNull final WalletHomePADRepository walletHomePADRepository) {
        d0 d0VarB = com.aliexpress.android.ktx.arch.c.b(e0Var, new l<Map<String, ? extends String>, LiveData<i<? extends lt.c>>>() { // from class: com.aliexpress.w.library.page.home.vm2.GopWalletHomePADModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final LiveData<i<lt.c>> invoke(Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-499065136")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("-499065136", new Object[]{this, map});
                }
                WalletHomePADRepository walletHomePADRepository2 = walletHomePADRepository;
                kotlin.jvm.internal.i.e(map, "it");
                return walletHomePADRepository2.c(map);
            }
        });
        kotlin.jvm.internal.i.d(d0VarB, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.alibaba.arch.Resource<com.aliexpress.anc.core.container.protocol.ultron.UltronData>>");
        super(e0Var, d0VarB);
        this.s = e0Var;
        this.t = walletHomePADRepository;
    }

    @Override // com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel
    @NotNull
    public final lt.e c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "444175403") ? (lt.e) iSurgeon.surgeon$dispatch("444175403", new Object[]{this}) : this.t.b();
    }

    @NotNull
    public final e0<Map<String, String>> g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-647531504") ? (e0) iSurgeon.surgeon$dispatch("-647531504", new Object[]{this}) : this.s;
    }
}
