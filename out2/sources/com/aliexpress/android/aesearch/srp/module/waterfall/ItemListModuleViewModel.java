package com.aliexpress.android.aesearch.srp.module.waterfall;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.repo.CardModalFeedbackRepoImpl;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase;
import com.aliexpress.android.aesearch.srp.module.waterfall.types.LoadMoreState;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.l;
import kotlinx.coroutines.flow.m1;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.r1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ItemListModuleViewModel extends j00.a<s10.a, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final t10.a e;

    @NotNull
    public final cy.a f;

    @NotNull
    public final cy.b g;

    @NotNull
    public final P4PUseCase h;

    @NotNull
    public final ay.c i;

    @NotNull
    public final zx.a j;

    @NotNull
    public final ArrayList k;

    @NotNull
    public final ArrayList l;

    @NotNull
    public final ArrayList m;

    @NotNull
    public final q1 n;

    @NotNull
    public final m1 o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;
    public boolean u;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final t10.a a;

        @NotNull
        public final cy.a b;

        @NotNull
        public final cy.b c;

        @NotNull
        public final ay.c d;

        @NotNull
        public final P4PUseCase e;

        @NotNull
        public final zx.a f;

        @NotNull
        public final t10.b g;

        public a() {
            t10.a aVar = new t10.a();
            cy.a aVar2 = new cy.a(new CardModalFeedbackRepoImpl());
            cy.b bVar = new cy.b();
            ay.c cVar = new ay.c();
            P4PUseCase p4PUseCase = new P4PUseCase(cVar);
            zx.a aVar3 = new zx.a();
            t10.b bVar2 = new t10.b();
            this.a = aVar;
            this.b = aVar2;
            this.c = bVar;
            this.d = cVar;
            this.e = p4PUseCase;
            this.f = aVar3;
            this.g = bVar2;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "65526135")) {
                return (T) iSurgeon.surgeon$dispatch("65526135", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            return new ItemListModuleViewModel(this.a, this.b, this.c, this.e, this.d, this.f, this.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemListModuleViewModel(@NotNull t10.a aVar, @NotNull cy.a aVar2, @NotNull cy.b bVar, @NotNull P4PUseCase p4PUseCase, @NotNull ay.c cVar, @NotNull zx.a aVar3, @NotNull t10.b bVar2) {
        super(new s10.a(0));
        kotlin.jvm.internal.i.f(aVar, "useCase");
        kotlin.jvm.internal.i.f(aVar2, "cardFeedbackUseCase");
        kotlin.jvm.internal.i.f(bVar, "itemClickUseCase");
        kotlin.jvm.internal.i.f(p4PUseCase, "p4pUseCase");
        kotlin.jvm.internal.i.f(cVar, "p4pRepo");
        kotlin.jvm.internal.i.f(aVar3, "detailPreloadUseCase");
        kotlin.jvm.internal.i.f(bVar2, "videoAutoPlayUseCase");
        this.e = aVar;
        this.f = aVar2;
        this.g = bVar;
        this.h = p4PUseCase;
        this.i = cVar;
        this.j = aVar3;
        new m1(r1.a(16, 5));
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        q1 q1VarA = r1.a(64, 5);
        this.n = q1VarA;
        this.o = new m1(q1VarA);
    }

    public final void A1(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244420119")) {
            iSurgeon.surgeon$dispatch("1244420119", new Object[]{this, Long.valueOf(j)});
        } else {
            this.s = j;
        }
    }

    public final void B1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967942396")) {
            iSurgeon.surgeon$dispatch("1967942396", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.r = z;
        }
    }

    public final boolean C1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-827007403") ? ((Boolean) iSurgeon.surgeon$dispatch("-827007403", new Object[]{this, str})).booleanValue() : this.g.e(str);
    }

    public final void T0(@NotNull List<? extends wx.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103803095")) {
            iSurgeon.surgeon$dispatch("2103803095", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "cells");
        this.l.addAll(list);
        o1();
        P0();
    }

    public final void U0(@NotNull List<? extends wx.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166910729")) {
            iSurgeon.surgeon$dispatch("-166910729", new Object[]{this, list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "cells");
        this.l.addAll(list);
        o1();
        this.n.a(l.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void V0(@NotNull LoadMoreAction loadMoreAction) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "519901345")) {
            iSurgeon.surgeon$dispatch("519901345", new Object[]{this, loadMoreAction});
            return;
        }
        kotlin.jvm.internal.i.f(loadMoreAction, "action");
        final LoadMoreState loadMoreStateA = this.e.a(loadMoreAction);
        S0(new kv1.l<s10.a, s10.a>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModuleViewModel$applyLoadMoreAction$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final s10.a invoke(@NotNull s10.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-191287668")) {
                    return (s10.a) iSurgeon2.surgeon$dispatch("-191287668", new Object[]{this, aVar});
                }
                kotlin.jvm.internal.i.f(aVar, "$this$updateState");
                return aVar.a(loadMoreStateA);
            }
        });
    }

    @NotNull
    public final String W0(@Nullable JSONObject jSONObject, @NotNull String str, @Nullable String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-362659648") ? (String) iSurgeon.surgeon$dispatch("-362659648", new Object[]{this, str, Boolean.valueOf(z), "https://m.aliexpress.com/app/aff_product_detail.html", jSONObject, str2}) : this.g.a(jSONObject, str, str2, z);
    }

    @NotNull
    public final JSONObject X0(@Nullable JSONObject jSONObject, @Nullable String str, long j, int i, @NotNull String str2, int i2, @NotNull String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98451773")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-98451773", new Object[]{this, jSONObject, str, Long.valueOf(j), Integer.valueOf(i), str2, Integer.valueOf(i2), str3, str4, str5, str6, str7, jSONObject2});
        }
        kotlin.jvm.internal.i.f(str2, "productId");
        kotlin.jvm.internal.i.f(str3, "pagePos");
        kotlin.jvm.internal.i.f(str5, "xObjectType");
        return this.g.b(jSONObject, str, j, i, str2, i2, str3, str4, str5, str6, str7, jSONObject2);
    }

    public final void Y0(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2147474285")) {
            iSurgeon.surgeon$dispatch("-2147474285", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            this.j.a(this.l, i, i2, "index");
        }
    }

    public final void Z0(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull final wx.a aVar, @NotNull final kv1.l<? super String, l> lVar, @NotNull final kv1.a<l> aVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77530360")) {
            iSurgeon.surgeon$dispatch("-77530360", new Object[]{this, str, jSONObject, aVar, lVar, aVar2});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "onSuccess");
        kotlin.jvm.internal.i.f(aVar2, "onError");
        this.f.a(jSONObject, str, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModuleViewModel$executeFeedback$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m559invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m559invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1185360590")) {
                    iSurgeon2.surgeon$dispatch("1185360590", new Object[]{this});
                } else {
                    this.this$0.q1(aVar);
                    aVar2.invoke();
                }
            }
        }, new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModuleViewModel$executeFeedback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2145136263")) {
                    iSurgeon2.surgeon$dispatch("-2145136263", new Object[]{this, str2});
                } else {
                    this.this$0.q1(aVar);
                    lVar.invoke(str2);
                }
            }
        });
    }

    @NotNull
    public final LoadMoreState a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1449057306") ? (LoadMoreState) iSurgeon.surgeon$dispatch("-1449057306", new Object[]{this}) : ((s10.a) O0().getValue()).b();
    }

    @NotNull
    public final List<wx.a> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "469957092") ? (List) iSurgeon.surgeon$dispatch("469957092", new Object[]{this}) : this.l;
    }

    public final boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24749323") ? ((Boolean) iSurgeon.surgeon$dispatch("24749323", new Object[]{this})).booleanValue() : this.t;
    }

    public final long d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-626656971") ? ((Long) iSurgeon.surgeon$dispatch("-626656971", new Object[]{this})).longValue() : this.s;
    }

    @NotNull
    public final List<List<wx.a>> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1956913237") ? (List) iSurgeon.surgeon$dispatch("-1956913237", new Object[]{this}) : this.m;
    }

    @NotNull
    public final p1<l> f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "312558140") ? (p1) iSurgeon.surgeon$dispatch("312558140", new Object[]{this}) : this.o;
    }

    public final void g1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585367750")) {
            iSurgeon.surgeon$dispatch("-1585367750", new Object[]{this, str, str2});
        } else {
            this.h.a(str, str2);
        }
    }

    public final void h1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458440820")) {
            iSurgeon.surgeon$dispatch("-1458440820", new Object[]{this, str, str2});
        } else {
            this.h.b(str, str2);
        }
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1993995289") ? ((Boolean) iSurgeon.surgeon$dispatch("1993995289", new Object[]{this})).booleanValue() : this.u;
    }

    public final boolean j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840729044") ? ((Boolean) iSurgeon.surgeon$dispatch("-1840729044", new Object[]{this})).booleanValue() : this.q;
    }

    public final boolean m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1040712614") ? ((Boolean) iSurgeon.surgeon$dispatch("-1040712614", new Object[]{this})).booleanValue() : this.r;
    }

    public final boolean n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119371310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1119371310", new Object[]{this})).booleanValue();
        }
        if (this.p) {
            return false;
        }
        this.p = true;
        return true;
    }

    public final void o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1273342903")) {
            iSurgeon.surgeon$dispatch("1273342903", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.m;
        arrayList.clear();
        ArrayList arrayList2 = this.k;
        if (!arrayList2.isEmpty()) {
            arrayList.add(y.i0(arrayList2));
        }
        arrayList.add(y.i0(this.l));
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-752842733")) {
            iSurgeon.surgeon$dispatch("-752842733", new Object[]{this});
        } else {
            super.onCleared();
            this.i.b();
        }
    }

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378021575")) {
            iSurgeon.surgeon$dispatch("378021575", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.l;
        if (y.Q(arrayList) instanceof tx.b) {
            v.v(arrayList);
            o1();
            P0();
        }
    }

    public final void q1(@NotNull wx.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-985963789")) {
            iSurgeon.surgeon$dispatch("-985963789", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "floor");
        if (this.l.remove(aVar)) {
            o1();
            this.n.a(l.a);
        }
    }

    public final void r1(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231990685")) {
            iSurgeon.surgeon$dispatch("-231990685", new Object[]{this, jSONObject, str, str2});
        } else {
            this.h.c(jSONObject, str, str2);
        }
    }

    @NotNull
    public final String s1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823320672")) {
            return (String) iSurgeon.surgeon$dispatch("-823320672", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str2, "productId");
        return this.g.c(str, str2);
    }

    @NotNull
    public final String t1(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1921050733") ? (String) iSurgeon.surgeon$dispatch("-1921050733", new Object[]{this, jSONObject, str}) : this.g.d(jSONObject, str);
    }

    public final void u1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911211037")) {
            iSurgeon.surgeon$dispatch("911211037", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.u = z;
        }
    }

    public final void v1(@NotNull List<? extends wx.a> list, @NotNull List<? extends wx.a> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90013992")) {
            iSurgeon.surgeon$dispatch("-90013992", new Object[]{this, list, list2});
            return;
        }
        kotlin.jvm.internal.i.f(list, "cells");
        kotlin.jvm.internal.i.f(list2, "listHeaderCells");
        ArrayList arrayList = this.k;
        arrayList.clear();
        arrayList.addAll(list2);
        ArrayList arrayList2 = this.l;
        arrayList2.clear();
        arrayList2.addAll(list);
        o1();
        P0();
    }

    public final void x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1577104534")) {
            iSurgeon.surgeon$dispatch("-1577104534", new Object[]{this, Boolean.TRUE});
        } else {
            this.q = true;
        }
    }

    public final void y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671051189")) {
            iSurgeon.surgeon$dispatch("-1671051189", new Object[]{this});
        } else {
            S0(new kv1.l<s10.a, s10.a>() { // from class: com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModuleViewModel$setLoadMoreLoading$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final s10.a invoke(@NotNull s10.a aVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2118835584")) {
                        return (s10.a) iSurgeon2.surgeon$dispatch("2118835584", new Object[]{this, aVar});
                    }
                    kotlin.jvm.internal.i.f(aVar, "$this$updateState");
                    return aVar.a(LoadMoreState.LOADING);
                }
            });
        }
    }

    public final void z1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475420743")) {
            iSurgeon.surgeon$dispatch("-1475420743", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.t = z;
        }
    }
}
