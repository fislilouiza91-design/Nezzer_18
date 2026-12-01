package com.aliexpress.w.library.page.home.rep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.source.a;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import kotlin.jvm.internal.i;
import kv1.l;
import lt.c;
import lt.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletHomeCardRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    public WalletHomeCardRepository(@NotNull a aVar) {
        i.f(aVar, "dataSource");
        this.a = aVar;
    }

    public static void a(WalletHomeCardRepository$removeCard$1$1 walletHomeCardRepository$removeCard$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1141996647")) {
            iSurgeon.surgeon$dispatch("1141996647", new Object[]{walletHomeCardRepository$removeCard$1$1, obj});
        } else {
            walletHomeCardRepository$removeCard$1$1.invoke(obj);
        }
    }

    public static void b(WalletHomeCardRepository$renderMyCard$1$1 walletHomeCardRepository$renderMyCard$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1214201289")) {
            iSurgeon.surgeon$dispatch("1214201289", new Object[]{walletHomeCardRepository$renderMyCard$1$1, obj});
        } else {
            walletHomeCardRepository$renderMyCard$1$1.invoke(obj);
        }
    }

    @NotNull
    public final e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-594486115") ? (e) iSurgeon.surgeon$dispatch("-594486115", new Object[]{this}) : this.a.c();
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<c>> d(@NotNull IDMComponent iDMComponent, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596554587")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-596554587", new Object[]{this, iDMComponent, map});
        }
        i.f(iDMComponent, "component");
        i.f(map, "params");
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.e, (Object) null));
        d0Var.n(this.a.b(iDMComponent, map), new com.aliexpress.anc.core.container.i(new l<yd1.a<? extends c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository$removeCard$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((yd1.a<c>) obj);
                return kotlin.l.a;
            }

            public final void invoke(yd1.a<c> aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1872369322")) {
                    iSurgeon2.surgeon$dispatch("1872369322", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, 3));
        return d0Var;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<c>> e(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227680049")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1227680049", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.e, (Object) null));
        d0Var.n(this.a.a(map), new com.aliexpress.anc.core.container.h(new l<yd1.a<? extends c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository$renderMyCard$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((yd1.a<c>) obj);
                return kotlin.l.a;
            }

            public final void invoke(yd1.a<c> aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "676493448")) {
                    iSurgeon2.surgeon$dispatch("676493448", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, 3));
        return d0Var;
    }
}
