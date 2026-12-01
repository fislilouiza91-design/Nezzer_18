package com.aliexpress.w.library.page.home.vm2;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import com.alibaba.arch.i;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nAStoreWalletHomeMyCardModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AStoreWalletHomeMyCardModel.kt\ncom/aliexpress/w/library/page/home/vm2/AStoreWalletHomeMyCardModel\n+ 2 Actions.kt\ncom/aliexpress/w/library/page/home/component/action/ActionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n45#2:57\n46#2:72\n47#2,6:74\n53#2,4:81\n57#2,3:86\n800#3,11:58\n1549#3:69\n1620#3,2:70\n1622#3:73\n1855#3:80\n1856#3:85\n*S KotlinDebug\n*F\n+ 1 AStoreWalletHomeMyCardModel.kt\ncom/aliexpress/w/library/page/home/vm2/AStoreWalletHomeMyCardModel\n*L\n40#1:57\n40#1:72\n40#1:74,6\n40#1:81,4\n40#1:86,3\n40#1:58,11\n40#1:69\n40#1:70,2\n40#1:73\n40#1:80\n40#1:85\n*E\n"})
public final class AStoreWalletHomeMyCardModel extends BaseFloorContainerViewModel<Map<String, ? extends String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<Map<String, String>> s;

    @NotNull
    public final WalletHomeCardRepository t;

    @NotNull
    public final d0 u;

    @NotNull
    public final e0<yd1.e> v;

    @NotNull
    public final d0 w;

    /* JADX WARN: Illegal instructions before constructor call */
    public AStoreWalletHomeMyCardModel(@NotNull e0<Map<String, String>> e0Var, @NotNull final WalletHomeCardRepository walletHomeCardRepository) {
        d0 d0VarB = com.aliexpress.android.ktx.arch.c.b(e0Var, new l<Map<String, ? extends String>, LiveData<i<? extends lt.c>>>() { // from class: com.aliexpress.w.library.page.home.vm2.AStoreWalletHomeMyCardModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final LiveData<i<lt.c>> invoke(Map<String, String> map) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1733879343")) {
                    return (LiveData) iSurgeon.surgeon$dispatch("1733879343", new Object[]{this, map});
                }
                WalletHomeCardRepository walletHomeCardRepository2 = walletHomeCardRepository;
                kotlin.jvm.internal.i.e(map, "par");
                return walletHomeCardRepository2.e(map);
            }
        });
        kotlin.jvm.internal.i.d(d0VarB, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.alibaba.arch.Resource<com.aliexpress.anc.core.container.protocol.ultron.UltronData>>");
        super(e0Var, d0VarB);
        this.s = e0Var;
        this.t = walletHomeCardRepository;
        this.u = u0.c(Z0(), new a());
        e0<yd1.e> e0Var2 = new e0<>();
        this.v = e0Var2;
        this.w = u0.c(e0Var2, new com.aliexpress.anc.core.container.vm.d(this, 1));
    }

    public static LiveData g1(AStoreWalletHomeMyCardModel aStoreWalletHomeMyCardModel, yd1.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "42285751")) {
            return (LiveData) iSurgeon.surgeon$dispatch("42285751", new Object[]{aStoreWalletHomeMyCardModel, eVar});
        }
        kotlin.jvm.internal.i.f(aStoreWalletHomeMyCardModel, "this$0");
        return aStoreWalletHomeMyCardModel.t.d(eVar.a(), eVar.b());
    }

    public static LiveData h1(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087349734")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1087349734", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof com.aliexpress.w.library.page.home.component.action.d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.aliexpress.w.library.page.home.component.action.d) ((com.aliexpress.w.library.page.home.component.action.a) it.next())).R());
        }
        int size = arrayList2.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (LiveData) arrayList2.get(0);
        }
        final d0 d0Var = new d0();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            d0Var.n((LiveData) it2.next(), new com.aliexpress.w.library.page.home.component.action.f(new l<com.alibaba.arch.lifecycle.b<? extends yd1.e>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.vm2.AStoreWalletHomeMyCardModel$removeCardEvent$lambda$1$$inlined$mergeEvent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((com.alibaba.arch.lifecycle.b<? extends yd1.e>) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(com.alibaba.arch.lifecycle.b<? extends yd1.e> bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-474783751")) {
                        iSurgeon2.surgeon$dispatch("-474783751", new Object[]{this, bVar});
                    } else {
                        d0Var.m(bVar);
                    }
                }
            }));
        }
        return d0Var;
    }

    @Override // com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel
    @NotNull
    public final lt.e c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-16042486") ? (lt.e) iSurgeon.surgeon$dispatch("-16042486", new Object[]{this}) : this.t.c();
    }

    @NotNull
    public final e0<Map<String, String>> i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2087097967") ? (e0) iSurgeon.surgeon$dispatch("-2087097967", new Object[]{this}) : this.s;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<yd1.e>> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1818488181") ? (LiveData) iSurgeon.surgeon$dispatch("-1818488181", new Object[]{this}) : this.u;
    }

    @NotNull
    public final LiveData<i<lt.c>> m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "352463658") ? (LiveData) iSurgeon.surgeon$dispatch("352463658", new Object[]{this}) : this.w;
    }

    @NotNull
    public final e0<yd1.e> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "556532871") ? (e0) iSurgeon.surgeon$dispatch("556532871", new Object[]{this}) : this.v;
    }
}
