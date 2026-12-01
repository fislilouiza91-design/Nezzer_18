package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.recommend.CommonRecommendDataSource;
import com.aliexpress.android.aesearch.service.recommend.CommonRecommendRefreshPolicy;
import i2.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.m1;
import kotlinx.coroutines.flow.n1;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.r1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import oy.d;
import oy.e;
import oy.g;
import oy.h;
import oy.i;
import py.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CommonRecommendViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final String b;
    public final int c;

    @NotNull
    public final i d;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.b e;

    @NotNull
    public final LinkedHashMap f;

    @NotNull
    public Map<String, String> g;

    @NotNull
    public h h;

    @NotNull
    public d i;
    public long j;
    public boolean k;

    @NotNull
    public final StateFlowImpl l;

    @NotNull
    public final n1 m;

    @NotNull
    public final q1 n;

    @NotNull
    public final m1 o;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a;

        @NotNull
        public final String b;

        @NotNull
        public final Map<String, String> c;
        public final int d;

        @NotNull
        public final i e;

        @NotNull
        public final com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.b f;

        public a(@NotNull b bVar, @NotNull String str, @NotNull Map map, int i, @NotNull i iVar, @NotNull com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.b bVar2) {
            kotlin.jvm.internal.i.f(bVar, "loader");
            kotlin.jvm.internal.i.f(str, "bizType");
            kotlin.jvm.internal.i.f(map, "requestParams");
            kotlin.jvm.internal.i.f(iVar, "requestContextProvider");
            this.a = bVar;
            this.b = str;
            this.c = map;
            this.d = i;
            this.e = iVar;
            this.f = bVar2;
        }

        public final /* synthetic */ v0 a(Class cls, c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-684013903")) {
                return (T) iSurgeon.surgeon$dispatch("-684013903", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            return new CommonRecommendViewModel(this.a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    public CommonRecommendViewModel(@NotNull b bVar, @NotNull String str, @NotNull Map map, int i, @NotNull i iVar, @NotNull com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.b bVar2) {
        kotlin.jvm.internal.i.f(bVar, "loader");
        kotlin.jvm.internal.i.f(str, "bizType");
        kotlin.jvm.internal.i.f(map, "requestParams");
        kotlin.jvm.internal.i.f(iVar, "requestContextProvider");
        this.a = bVar;
        this.b = str;
        this.c = i;
        this.d = iVar;
        this.e = bVar2;
        this.f = i0.s(map);
        this.g = i0.q(map);
        this.h = new h(0);
        this.i = new d(0);
        StateFlowImpl stateFlowImplA = x1.a(new lz.d(0, false, false, (CommonRecommendDataSource) null, 31));
        this.l = stateFlowImplA;
        this.m = new n1(stateFlowImplA);
        q1 q1VarA = r1.a(2, 5);
        this.n = q1VarA;
        this.o = new m1(q1VarA);
    }

    public static final void N0(CommonRecommendViewModel commonRecommendViewModel, long j, oy.b bVar) {
        commonRecommendViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1520866522")) {
            iSurgeon.surgeon$dispatch("-1520866522", new Object[]{commonRecommendViewModel, Long.valueOf(j), bVar});
            return;
        }
        if (!commonRecommendViewModel.k && j == commonRecommendViewModel.j && bVar.c()) {
            e eVarB = bVar.b();
            if (eVarB == null) {
                throw new IllegalStateException("Required value was null.");
            }
            commonRecommendViewModel.Z0(eVarB);
            commonRecommendViewModel.l.setValue(new lz.d(1, eVarB.c(), true, CommonRecommendDataSource.CACHE, 16));
            commonRecommendViewModel.n.a(new oy.a(eVarB, true, true));
        }
    }

    public static final void O0(CommonRecommendViewModel commonRecommendViewModel, int i, oy.b bVar) {
        commonRecommendViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980284904")) {
            iSurgeon.surgeon$dispatch("-1980284904", new Object[]{commonRecommendViewModel, Integer.valueOf(i), bVar});
            return;
        }
        if (commonRecommendViewModel.k) {
            return;
        }
        boolean zC = bVar.c();
        StateFlowImpl stateFlowImpl = commonRecommendViewModel.l;
        if (!zC) {
            stateFlowImpl.setValue(lz.d.a((lz.d) stateFlowImpl.getValue(), false, bVar.a()));
            return;
        }
        e eVarB = bVar.b();
        if (eVarB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        commonRecommendViewModel.Z0(eVarB);
        stateFlowImpl.setValue(new lz.d(i, eVarB.c(), false, CommonRecommendDataSource.NETWORK, 16));
        commonRecommendViewModel.n.a(new oy.a(eVarB, false, false));
    }

    public static final void P0(CommonRecommendViewModel commonRecommendViewModel, long j, oy.b bVar) {
        commonRecommendViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277835713")) {
            iSurgeon.surgeon$dispatch("-277835713", new Object[]{commonRecommendViewModel, Long.valueOf(j), bVar});
            return;
        }
        if (commonRecommendViewModel.k || j != commonRecommendViewModel.j) {
            return;
        }
        boolean zC = bVar.c();
        StateFlowImpl stateFlowImpl = commonRecommendViewModel.l;
        if (!zC) {
            stateFlowImpl.setValue(lz.d.a((lz.d) stateFlowImpl.getValue(), false, bVar.a()));
            return;
        }
        e eVarB = bVar.b();
        if (eVarB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        commonRecommendViewModel.Z0(eVarB);
        stateFlowImpl.setValue(new lz.d(1, eVarB.c(), false, CommonRecommendDataSource.NETWORK, 16));
        commonRecommendViewModel.n.a(new oy.a(eVarB, true, false));
    }

    @NotNull
    public final d S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-150929691")) {
            return (d) iSurgeon.surgeon$dispatch("-150929691", new Object[]{this});
        }
        d dVar = this.i;
        return d.a(dVar, i0.q(dVar.c()));
    }

    public final void T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358766860")) {
            iSurgeon.surgeon$dispatch("1358766860", new Object[]{this});
        } else {
            if (this.k) {
                return;
            }
            this.k = true;
            this.j++;
            this.l.setValue(lz.d.f.a());
        }
    }

    @NotNull
    public final p1<oy.a> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1242713148") ? (p1) iSurgeon.surgeon$dispatch("1242713148", new Object[]{this}) : this.o;
    }

    @NotNull
    public final w1<lz.d> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-176324192") ? (w1) iSurgeon.surgeon$dispatch("-176324192", new Object[]{this}) : this.m;
    }

    public final boolean W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882923149")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1882923149", new Object[]{this})).booleanValue();
        }
        StateFlowImpl stateFlowImpl = this.l;
        lz.d dVar = (lz.d) stateFlowImpl.getValue();
        if (this.k || dVar.e() || !dVar.c()) {
            return false;
        }
        final long j = this.j;
        final int iD = dVar.d() + 1;
        stateFlowImpl.setValue(lz.d.a(dVar, true, null));
        this.a.c(Y0(iD), new l<oy.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$loadMore$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((oy.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull oy.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1191474293")) {
                    iSurgeon2.surgeon$dispatch("1191474293", new Object[]{this, bVar});
                    return;
                }
                kotlin.jvm.internal.i.f(bVar, "result");
                long j2 = j;
                CommonRecommendViewModel commonRecommendViewModel = this;
                if (j2 == commonRecommendViewModel.j) {
                    CommonRecommendViewModel.O0(commonRecommendViewModel, iD, bVar);
                }
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$2] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean X0(@NotNull CommonRecommendRefreshPolicy commonRecommendRefreshPolicy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386411841")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1386411841", new Object[]{this, commonRecommendRefreshPolicy})).booleanValue();
        }
        kotlin.jvm.internal.i.f(commonRecommendRefreshPolicy, "policy");
        if (this.k) {
            return false;
        }
        final long j = this.j + 1;
        this.j = j;
        this.g = i0.q(this.f);
        this.h = this.d.a();
        this.i = new d(0);
        g gVarY0 = Y0(1);
        StateFlowImpl stateFlowImpl = this.l;
        stateFlowImpl.setValue(lz.d.a((lz.d) stateFlowImpl.getValue(), true, null));
        CommonRecommendRefreshPolicy commonRecommendRefreshPolicy2 = CommonRecommendRefreshPolicy.CACHE_THEN_NETWORK;
        b bVar = this.a;
        if (commonRecommendRefreshPolicy == commonRecommendRefreshPolicy2) {
            bVar.a(gVarY0, new l<oy.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((oy.b) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull oy.b bVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2046213635")) {
                        iSurgeon2.surgeon$dispatch("-2046213635", new Object[]{this, bVar2});
                    } else {
                        kotlin.jvm.internal.i.f(bVar2, "result");
                        CommonRecommendViewModel.N0(this.this$0, j, bVar2);
                    }
                }
            }, new l<oy.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((oy.b) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull oy.b bVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-964405348")) {
                        iSurgeon2.surgeon$dispatch("-964405348", new Object[]{this, bVar2});
                    } else {
                        kotlin.jvm.internal.i.f(bVar2, "result");
                        CommonRecommendViewModel.P0(this.this$0, j, bVar2);
                    }
                }
            });
            return true;
        }
        bVar.c(gVarY0, new l<oy.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel$refresh$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((oy.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull oy.b bVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "117402939")) {
                    iSurgeon2.surgeon$dispatch("117402939", new Object[]{this, bVar2});
                } else {
                    kotlin.jvm.internal.i.f(bVar2, "result");
                    CommonRecommendViewModel.P0(this.this$0, j, bVar2);
                }
            }
        });
        return true;
    }

    public final g Y0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865880530") ? (g) iSurgeon.surgeon$dispatch("865880530", new Object[]{this, Integer.valueOf(i)}) : new g(this.b, this.g, i, this.c, this.h, this.e.a(), this.i);
    }

    public final void Z0(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457351175")) {
            iSurgeon.surgeon$dispatch("1457351175", new Object[]{this, eVar});
        } else {
            this.i = new d(eVar.a().size(), eVar.b());
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-209610471")) {
            iSurgeon.surgeon$dispatch("-209610471", new Object[]{this});
        } else {
            T0();
        }
    }
}
