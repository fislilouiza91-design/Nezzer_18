package com.aliexpress.w.library.page.home.rep;

import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f40556a;

    public WalletHomeCardRepository(@NotNull a dataSource) {
        i.f(dataSource, "dataSource");
        this.f40556a = dataSource;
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
        return InstrumentAPI.support(iSurgeon, "-594486115") ? (e) iSurgeon.surgeon$dispatch("-594486115", new Object[]{this}) : this.f40556a.c();
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<c>> d(@NotNull IDMComponent component, @NotNull Map<String, String> params) {
        int i12 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596554587")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-596554587", new Object[]{this, component, params});
        }
        i.f(component, "component");
        i.f(params, "params");
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.f11432e, null));
        d0Var.n(this.f40556a.b(component, params), new com.aliexpress.anc.core.container.i(new l<yd1.a<? extends c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository$removeCard$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(yd1.a<? extends c> aVar) {
                invoke2((yd1.a<c>) aVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(yd1.a<c> aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1872369322")) {
                    iSurgeon2.surgeon$dispatch("1872369322", new Object[]{this, aVar});
                } else {
                    d0Var.m(aVar.a());
                }
            }
        }, i12));
        return d0Var;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<c>> e(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227680049")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1227680049", new Object[]{this, map});
        }
        final d0 d0Var = new d0();
        d0Var.m(new com.alibaba.arch.i(h.f11432e, null));
        d0Var.n(this.f40556a.a(map), new com.aliexpress.anc.core.container.h(new l<yd1.a<? extends c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository$renderMyCard$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(yd1.a<? extends c> aVar) {
                invoke2((yd1.a<c>) aVar);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(yd1.a<c> aVar) {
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
