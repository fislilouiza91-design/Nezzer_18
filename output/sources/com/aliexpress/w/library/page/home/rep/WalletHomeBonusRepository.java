package com.aliexpress.w.library.page.home.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.global.payment.ui.viewholder2.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.source.WalletHomeBonusDataSource;
import java.util.Map;
import kotlin.jvm.internal.i;
import kv1.l;
import lt.c;
import lt.e;
import org.jetbrains.annotations.NotNull;
import yd1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletHomeBonusRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WalletHomeBonusDataSource f40555a;

    public WalletHomeBonusRepository(@NotNull WalletHomeBonusDataSource dataSource) {
        i.f(dataSource, "dataSource");
        this.f40555a = dataSource;
    }

    public static void a(WalletHomeBonusRepository$renderBonus$1$1 walletHomeBonusRepository$renderBonus$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377158377")) {
            iSurgeon.surgeon$dispatch("-1377158377", new Object[]{walletHomeBonusRepository$renderBonus$1$1, obj});
        } else {
            walletHomeBonusRepository$renderBonus$1$1.invoke(obj);
        }
    }

    @NotNull
    public final e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1438063608") ? (e) iSurgeon.surgeon$dispatch("-1438063608", new Object[]{this}) : this.f40555a.c();
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<c>> c(@NotNull Map<String, String> map) {
        int i12 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793420737")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1793420737", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.f11432e, null));
        d0Var.n(this.f40555a.h(map), new f0(new l<a<? extends c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomeBonusRepository$renderBonus$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(a<? extends c> aVar) {
                invoke2((a<c>) aVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(a<c> aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1998075430")) {
                    iSurgeon2.surgeon$dispatch("-1998075430", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, i12));
        return d0Var;
    }
}
