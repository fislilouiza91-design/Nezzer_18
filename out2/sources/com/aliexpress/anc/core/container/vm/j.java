package com.aliexpress.anc.core.container.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.w.library.page.home.vm2.AStoreWalletHomeMyCardModel;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class j extends m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0 f;

    @NotNull
    public final d0 g;

    @NotNull
    public final d0<List<IAncItemModel>> h;

    @NotNull
    public final d0 i;

    @NotNull
    public final d0 j;

    @NotNull
    public final d0 k;

    @NotNull
    public final d0 l;

    @NotNull
    public final d0 m;

    @NotNull
    public final d0 n;

    public j(@NotNull e0 e0Var) {
        super(e0Var);
        this.f = e0Var;
        final ANCViewModel$state$1 aNCViewModel$state$1 = ANCViewModel$state$1.INSTANCE;
        this.g = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.a
            public final Object apply(Object obj) {
                return j.m1(aNCViewModel$state$1, (pt.g) obj);
            }
        });
        d0<List<IAncItemModel>> d0Var = new d0<>();
        this.h = d0Var;
        final ANCViewModel$singleFloorList$1 aNCViewModel$singleFloorList$1 = ANCViewModel$singleFloorList$1.INSTANCE;
        d0 d0VarC = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.b
            public final Object apply(Object obj) {
                return j.c1(aNCViewModel$singleFloorList$1, (pt.g) obj);
            }
        });
        this.i = d0VarC;
        final ANCViewModel$sectionFloorList$1 aNCViewModel$sectionFloorList$1 = ANCViewModel$sectionFloorList$1.INSTANCE;
        d0 d0VarC2 = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.c
            public final Object apply(Object obj) {
                return j.d1(aNCViewModel$sectionFloorList$1, (pt.g) obj);
            }
        });
        this.j = d0VarC2;
        final ANCViewModel$topSticky$1 aNCViewModel$topSticky$1 = ANCViewModel$topSticky$1.INSTANCE;
        final int i = 0;
        this.k = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.d
            public final Object apply(Object obj) {
                switch (i) {
                    case 0:
                        return j.j1((ANCViewModel$topSticky$1) aNCViewModel$topSticky$1, (pt.g) obj);
                    default:
                        return AStoreWalletHomeMyCardModel.g1((AStoreWalletHomeMyCardModel) aNCViewModel$topSticky$1, (yd1.e) obj);
                }
            }
        });
        final ANCViewModel$bottomSticky$1 aNCViewModel$bottomSticky$1 = ANCViewModel$bottomSticky$1.INSTANCE;
        this.l = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.e
            public final Object apply(Object obj) {
                switch (i) {
                    case 0:
                        return j.i1((ANCViewModel$bottomSticky$1) aNCViewModel$bottomSticky$1, (pt.g) obj);
                    default:
                        return BaseFloorContainerViewModel.W0((BaseFloorContainerViewModel) aNCViewModel$bottomSticky$1, (com.alibaba.arch.i) obj);
                }
            }
        });
        final ANCViewModel$uiTokenConfig$1 aNCViewModel$uiTokenConfig$1 = ANCViewModel$uiTokenConfig$1.INSTANCE;
        this.m = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.f
            public final Object apply(Object obj) {
                return j.h1(aNCViewModel$uiTokenConfig$1, (pt.g) obj);
            }
        });
        final ANCViewModel$canRefresh$1 aNCViewModel$canRefresh$1 = ANCViewModel$canRefresh$1.INSTANCE;
        this.n = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.anc.core.container.vm.g
            public final Object apply(Object obj) {
                return j.g1(aNCViewModel$canRefresh$1, (pt.g) obj);
            }
        });
        d0Var.n(d0VarC, new h(this, 0));
        d0Var.n(d0VarC2, new i(this, 0));
    }

    public static LiveData c1(ANCViewModel$singleFloorList$1 aNCViewModel$singleFloorList$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133437286")) {
            return (LiveData) iSurgeon.surgeon$dispatch("133437286", new Object[]{aNCViewModel$singleFloorList$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$singleFloorList$1, "$tmp0");
        return (LiveData) aNCViewModel$singleFloorList$1.invoke(gVar);
    }

    public static LiveData d1(ANCViewModel$sectionFloorList$1 aNCViewModel$sectionFloorList$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-108325142")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-108325142", new Object[]{aNCViewModel$sectionFloorList$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$sectionFloorList$1, "$tmp0");
        return (LiveData) aNCViewModel$sectionFloorList$1.invoke(gVar);
    }

    public static void e1(j jVar, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675971694")) {
            iSurgeon.surgeon$dispatch("-675971694", new Object[]{jVar, list});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll((List) it.next());
        }
        jVar.o1().m(arrayList);
    }

    public static void f1(j jVar, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-192296367")) {
            iSurgeon.surgeon$dispatch("-192296367", new Object[]{jVar, list});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        d0<List<IAncItemModel>> d0VarO1 = jVar.o1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        d0VarO1.m((InstrumentAPI.support(iSurgeon2, "1375031096") ? (LiveData) iSurgeon2.surgeon$dispatch("1375031096", new Object[]{jVar}) : jVar.i).d());
    }

    public static LiveData g1(ANCViewModel$canRefresh$1 aNCViewModel$canRefresh$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626928084")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1626928084", new Object[]{aNCViewModel$canRefresh$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$canRefresh$1, "$tmp0");
        return (LiveData) aNCViewModel$canRefresh$1.invoke(gVar);
    }

    public static LiveData h1(ANCViewModel$uiTokenConfig$1 aNCViewModel$uiTokenConfig$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521787751")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1521787751", new Object[]{aNCViewModel$uiTokenConfig$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$uiTokenConfig$1, "$tmp0");
        return (LiveData) aNCViewModel$uiTokenConfig$1.invoke(gVar);
    }

    public static LiveData i1(ANCViewModel$bottomSticky$1 aNCViewModel$bottomSticky$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741607049")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-741607049", new Object[]{aNCViewModel$bottomSticky$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$bottomSticky$1, "$tmp0");
        return (LiveData) aNCViewModel$bottomSticky$1.invoke(gVar);
    }

    public static LiveData j1(ANCViewModel$topSticky$1 aNCViewModel$topSticky$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827684320")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1827684320", new Object[]{aNCViewModel$topSticky$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$topSticky$1, "$tmp0");
        return (LiveData) aNCViewModel$topSticky$1.invoke(gVar);
    }

    public static LiveData m1(ANCViewModel$state$1 aNCViewModel$state$1, pt.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043582582")) {
            return (LiveData) iSurgeon.surgeon$dispatch("2043582582", new Object[]{aNCViewModel$state$1, gVar});
        }
        kotlin.jvm.internal.i.f(aNCViewModel$state$1, "$tmp0");
        return (LiveData) aNCViewModel$state$1.invoke(gVar);
    }

    @Override // com.aliexpress.anc.core.container.vm.m, com.aliexpress.anc.core.container.vm.o
    public void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1854323436")) {
            iSurgeon.surgeon$dispatch("-1854323436", new Object[]{this, aVar});
            return;
        }
        Object objD = getState().d();
        com.alibaba.arch.h hVar = com.alibaba.arch.h.e;
        if (kotlin.jvm.internal.i.a(objD, hVar) || kotlin.jvm.internal.i.a(c().d(), hVar) || kotlin.jvm.internal.i.a(b().d(), Boolean.FALSE)) {
            aVar.a(false);
            return;
        }
        aVar.a(true);
        pt.g gVar = (pt.g) this.f.d();
        if (gVar == null) {
            return;
        }
        gVar.a();
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "798696924") ? (LiveData) iSurgeon.surgeon$dispatch("798696924", new Object[]{this}) : this.l;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final /* bridge */ /* synthetic */ LiveData L() {
        return this.h;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<List<IAncItemModel>>> g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1413353675") ? (LiveData) iSurgeon.surgeon$dispatch("1413353675", new Object[]{this}) : this.j;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public LiveData<com.alibaba.arch.h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1781683607") ? (LiveData) iSurgeon.surgeon$dispatch("-1781683607", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1945790661") ? (LiveData) iSurgeon.surgeon$dispatch("1945790661", new Object[]{this}) : this.n;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065674195") ? (LiveData) iSurgeon.surgeon$dispatch("2065674195", new Object[]{this}) : this.m;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1536460558")) {
            iSurgeon.surgeon$dispatch("-1536460558", new Object[]{this, iVar});
            return;
        }
        Object objD = getState().d();
        com.alibaba.arch.h hVar = com.alibaba.arch.h.e;
        if (kotlin.jvm.internal.i.a(objD, hVar) || kotlin.jvm.internal.i.a(c().d(), hVar) || kotlin.jvm.internal.i.a(h().d(), Boolean.FALSE)) {
            if (iVar == null) {
                return;
            }
            iVar.a(false);
        } else {
            if (iVar != null) {
                iVar.a(true);
            }
            pt.g gVar = (pt.g) this.f.d();
            if (gVar == null) {
                return;
            }
            gVar.e();
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1039782084") ? (LiveData) iSurgeon.surgeon$dispatch("-1039782084", new Object[]{this}) : this.k;
    }

    @Nullable
    public final DataSourceCallbackManager n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224070412")) {
            return (DataSourceCallbackManager) iSurgeon.surgeon$dispatch("-1224070412", new Object[]{this});
        }
        Object objD = this.f.d();
        pt.e eVar = objD instanceof pt.e ? (pt.e) objD : null;
        if (eVar == null) {
            return null;
        }
        return eVar.u();
    }

    @NotNull
    public final d0<List<IAncItemModel>> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "549183965") ? (d0) iSurgeon.surgeon$dispatch("549183965", new Object[]{this}) : this.h;
    }
}
