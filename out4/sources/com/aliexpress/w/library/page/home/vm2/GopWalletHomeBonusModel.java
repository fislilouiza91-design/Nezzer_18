package com.aliexpress.w.library.page.home.vm2;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.rep.WalletHomeBonusRepository;
import java.util.Map;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class GopWalletHomeBonusModel extends BaseFloorContainerViewModel<Map<String, ? extends String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<Map<String, String>> s;

    @NotNull
    public final WalletHomeBonusRepository t;

    /* JADX WARN: Illegal instructions before constructor call */
    public GopWalletHomeBonusModel(@NotNull e0<Map<String, String>> e0Var, @NotNull final WalletHomeBonusRepository walletHomeBonusRepository) {
        d0 d0VarB = com.aliexpress.android.ktx.arch.c.b(e0Var, new l<Map<String, ? extends String>, LiveData<i<? extends lt.c>>>() { // from class: com.aliexpress.w.library.page.home.vm2.GopWalletHomeBonusModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final LiveData<i<lt.c>> invoke(Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1500784068")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("1500784068", new Object[]{this, map});
                }
                WalletHomeBonusRepository walletHomeBonusRepository2 = walletHomeBonusRepository;
                kotlin.jvm.internal.i.e(map, "it");
                return walletHomeBonusRepository2.c(map);
            }
        });
        kotlin.jvm.internal.i.d(d0VarB, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.alibaba.arch.Resource<com.aliexpress.anc.core.container.protocol.ultron.UltronData>>");
        super(e0Var, d0VarB);
        this.s = e0Var;
        this.t = walletHomeBonusRepository;
    }

    @Override // com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel
    @NotNull
    public final lt.e c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-820520673") ? (lt.e) iSurgeon.surgeon$dispatch("-820520673", new Object[]{this}) : this.t.b();
    }

    @NotNull
    public final e0<Map<String, String>> g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "264460188") ? (e0) iSurgeon.surgeon$dispatch("264460188", new Object[]{this}) : this.s;
    }
}
