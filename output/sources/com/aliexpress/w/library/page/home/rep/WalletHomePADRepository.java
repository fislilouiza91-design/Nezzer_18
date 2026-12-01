package com.aliexpress.w.library.page.home.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.global.verifysdk.card.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.source.WalletHomePADDataSource;
import java.util.Map;
import kotlin.jvm.internal.i;
import kv1.l;
import lt.c;
import lt.e;
import org.jetbrains.annotations.NotNull;
import yd1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletHomePADRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WalletHomePADDataSource f40557a;

    public WalletHomePADRepository(@NotNull WalletHomePADDataSource dataSource) {
        i.f(dataSource, "dataSource");
        this.f40557a = dataSource;
    }

    public static void a(WalletHomePADRepository$renderPAD$1$1 walletHomePADRepository$renderPAD$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "457448855")) {
            iSurgeon.surgeon$dispatch("457448855", new Object[]{walletHomePADRepository$renderPAD$1$1, obj});
        } else {
            walletHomePADRepository$renderPAD$1$1.invoke(obj);
        }
    }

    @NotNull
    public final e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1745134844") ? (e) iSurgeon.surgeon$dispatch("1745134844", new Object[]{this}) : this.f40557a.c();
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<c>> c(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "573946689")) {
            return (LiveData) iSurgeon.surgeon$dispatch("573946689", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.f11432e, null));
        d0Var.n(this.f40557a.h(map), new d(new l<a<? extends c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomePADRepository$renderPAD$1$1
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
                if (InstrumentAPI.support(iSurgeon2, "793053570")) {
                    iSurgeon2.surgeon$dispatch("793053570", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, 3));
        return d0Var;
    }
}
