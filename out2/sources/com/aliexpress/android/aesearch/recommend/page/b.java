package com.aliexpress.android.aesearch.recommend.page;

import android.content.Context;
import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import bz.d;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.types.TabSelectSource;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.m1;
import kotlinx.coroutines.flow.n1;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.q1;
import kotlinx.coroutines.flow.r1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/page/b;", "Landroidx/lifecycle/v0;", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class b extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final m1 A;

    @NotNull
    public final q1 B;

    @NotNull
    public final m1 C;

    @NotNull
    public final q1 D;

    @NotNull
    public final m1 E;

    @Nullable
    public Object F;

    @Nullable
    public Object G;
    public boolean H;
    public boolean I;

    @NotNull
    public final StateFlowImpl J;

    @NotNull
    public final n1 K;
    public float L;
    public boolean M;

    @NotNull
    public final iz.a a;

    @NotNull
    public final iz.b b;

    @NotNull
    public final String c;

    @NotNull
    public final e d;

    @NotNull
    public String e;

    @NotNull
    public String f;

    @NotNull
    public String g;

    @NotNull
    public String h;

    @NotNull
    public final StateFlowImpl i;

    @NotNull
    public final n1 j;

    @NotNull
    public final q1 k;

    @NotNull
    public final m1 l;

    @NotNull
    public final StateFlowImpl m;

    @NotNull
    public final n1 n;

    @NotNull
    public final q1 o;

    @NotNull
    public final m1 p;

    @NotNull
    public final q1 q;

    @NotNull
    public final m1 r;

    @NotNull
    public final StateFlowImpl s;

    @NotNull
    public final n1 t;

    @NotNull
    public Map<String, ? extends JSONObject> u;

    @NotNull
    public final q1 v;

    @NotNull
    public final m1 w;

    @NotNull
    public final q1 x;

    @NotNull
    public final m1 y;

    @NotNull
    public final q1 z;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iz.a a;

        @NotNull
        public final iz.b b;

        @NotNull
        public final String c;

        @NotNull
        public final kv1.a<com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a> d;

        public a(final String str) {
            iz.a aVar = new iz.a();
            iz.b bVar = new iz.b();
            kv1.a<com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a> aVar2 = new kv1.a<com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a>() { // from class: com.aliexpress.android.aesearch.recommend.page.RecommendPageViewModel$Factory$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a m467invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1074453226") ? (com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a) iSurgeon.surgeon$dispatch("1074453226", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a(new d(str));
                }
            };
            this.a = aVar;
            this.b = bVar;
            this.c = str;
            this.d = aVar2;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1028501537")) {
                return (T) iSurgeon.surgeon$dispatch("-1028501537", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            return new b(this.a, this.b, this.c, this.d);
        }
    }

    public b() {
        iz.a aVar = new iz.a();
        iz.b bVar = new iz.b();
        final String str = InitSecurityBridge.BLANK_STRING;
        this(aVar, bVar, InitSecurityBridge.BLANK_STRING, new kv1.a<com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a>() { // from class: com.aliexpress.android.aesearch.recommend.page.RecommendPageViewModel$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a m466invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "164417648") ? (com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a) iSurgeon.surgeon$dispatch("164417648", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a(new d(str));
            }
        });
    }

    public final void A1(int i, @NotNull TabSelectSource tabSelectSource) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1747310382")) {
            iSurgeon.surgeon$dispatch("1747310382", new Object[]{this, Integer.valueOf(i), tabSelectSource});
            return;
        }
        i.f(tabSelectSource, "source");
        StateFlowImpl stateFlowImpl = this.i;
        if (i != ((Number) stateFlowImpl.getValue()).intValue() && i >= 0 && i < ((List) this.m.getValue()).size()) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("RcmdPageVM"));
                sb.append(": ");
                sb.append("selectTab: index=" + i + ", source=" + tabSelectSource + ", prev=" + ((Number) stateFlowImpl.getValue()).intValue());
                System.out.println((Object) sb.toString());
            }
            stateFlowImpl.setValue(Integer.valueOf(i));
            this.k.a(new kz.c(i, tabSelectSource));
        }
    }

    public final void B1(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002048334")) {
            iSurgeon.surgeon$dispatch("1002048334", new Object[]{this, jSONObject});
        } else {
            this.J.setValue(jSONObject);
        }
    }

    public final void C1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127034327")) {
            iSurgeon.surgeon$dispatch("-127034327", new Object[]{this, str});
        } else {
            i.f(str, "value");
            this.e = str;
        }
    }

    public final void D1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934136541")) {
            iSurgeon.surgeon$dispatch("-1934136541", new Object[]{this, Boolean.TRUE});
        } else {
            this.M = true;
        }
    }

    public final void E1(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878507301")) {
            iSurgeon.surgeon$dispatch("1878507301", new Object[]{this, jSONObject});
        } else {
            this.s.setValue(jSONObject);
        }
    }

    public final void F1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-125735529")) {
            iSurgeon.surgeon$dispatch("-125735529", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.I = z;
        }
    }

    public final void G1(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1255635229")) {
            iSurgeon.surgeon$dispatch("1255635229", new Object[]{this, Float.valueOf(f)});
        } else {
            this.L = f;
        }
    }

    public final void H1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-420347162")) {
            iSurgeon.surgeon$dispatch("-420347162", new Object[]{this, str});
            return;
        }
        i.f(str, "value");
        if (this.h.length() == 0) {
            this.h = str;
        }
    }

    public final void I1(@NotNull List<com.aliexpress.android.aesearch.common.floor.product.d> list, @NotNull Map<String, ? extends JSONObject> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "737991500")) {
            iSurgeon.surgeon$dispatch("737991500", new Object[]{this, list, map});
            return;
        }
        i.f(list, "vms");
        this.F = list;
        this.G = map;
        this.H = true;
    }

    public final void J1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728298610")) {
            iSurgeon.surgeon$dispatch("-728298610", new Object[]{this, str});
            return;
        }
        i.f(str, "value");
        if (this.f.length() == 0) {
            this.f = str;
        }
    }

    public final void K1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272271263")) {
            iSurgeon.surgeon$dispatch("-272271263", new Object[]{this, str});
            return;
        }
        i.f(str, "value");
        if (this.g.length() == 0) {
            this.g = str;
        }
    }

    public final void L1(@NotNull List<kz.b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-61262519")) {
            iSurgeon.surgeon$dispatch("-61262519", new Object[]{this, list});
            return;
        }
        i.f(list, "tabs");
        this.m.setValue(list);
        this.i.setValue(0);
        this.o.a(l.a);
    }

    @NotNull
    public final Map N0(@Nullable JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894490352")) {
            return (Map) iSurgeon.surgeon$dispatch("1894490352", new Object[]{this, str, jSONObject});
        }
        boolean zEquals = str.equals("recommendThemeTab");
        String str2 = zEquals ? this.c : "appJfyCategoryRecommend";
        if (zEquals) {
            jSONObject = null;
        }
        return this.b.a(str2, str, this.g, jSONObject);
    }

    @Nullable
    public final Object O0(@NotNull Context context, @NotNull JSONArray jSONArray, @NotNull RecommendCoordinator$cacheComponentsAsync$1 recommendCoordinator$cacheComponentsAsync$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "395211344")) {
            return iSurgeon.surgeon$dispatch("395211344", new Object[]{this, context, jSONArray, recommendCoordinator$cacheComponentsAsync$1});
        }
        Object objA = V0().a(context, jSONArray, recommendCoordinator$cacheComponentsAsync$1);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : l.a;
    }

    @Nullable
    public final Pair<List<com.aliexpress.android.aesearch.common.floor.product.d>, Map<String, JSONObject>> P0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492993493")) {
            return (Pair) iSurgeon.surgeon$dispatch("-492993493", new Object[]{this});
        }
        Object obj2 = this.F;
        if (obj2 == null || (obj = this.G) == null) {
            return null;
        }
        this.F = null;
        this.G = null;
        return new Pair<>(obj2, obj);
    }

    public final void S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711700014")) {
            iSurgeon.surgeon$dispatch("-1711700014", new Object[]{this});
        } else {
            this.q.a(l.a);
        }
    }

    public final void T0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1494234172")) {
            iSurgeon.surgeon$dispatch("-1494234172", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.D.a(Boolean.valueOf(z));
        }
    }

    public final void U0(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1886065157")) {
            iSurgeon.surgeon$dispatch("-1886065157", new Object[]{this, cVar});
        } else {
            this.z.a(cVar);
        }
    }

    public final com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369327472") ? (com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a) iSurgeon.surgeon$dispatch("369327472", new Object[]{this}) : (com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a) this.d.getValue();
    }

    @NotNull
    public final w1<JSONObject> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-647625275") ? (w1) iSurgeon.surgeon$dispatch("-647625275", new Object[]{this}) : this.K;
    }

    @NotNull
    public final p1<l> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767822630") ? (p1) iSurgeon.surgeon$dispatch("1767822630", new Object[]{this}) : this.r;
    }

    @NotNull
    public final w1<JSONObject> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1666556618") ? (w1) iSurgeon.surgeon$dispatch("-1666556618", new Object[]{this}) : this.t;
    }

    public final float Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1246362137") ? ((Float) iSurgeon.surgeon$dispatch("-1246362137", new Object[]{this})).floatValue() : this.L;
    }

    @NotNull
    public final p1<com.aliexpress.android.aesearch.recommend.page.a> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-857821422") ? (p1) iSurgeon.surgeon$dispatch("-857821422", new Object[]{this}) : this.y;
    }

    @NotNull
    public final p1<com.aliexpress.android.aesearch.recommend.page.a> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-115462340") ? (p1) iSurgeon.surgeon$dispatch("-115462340", new Object[]{this}) : this.w;
    }

    @NotNull
    public final String c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2060854520") ? (String) iSurgeon.surgeon$dispatch("2060854520", new Object[]{this}) : this.h;
    }

    @NotNull
    public final p1<Boolean> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-985429374") ? (p1) iSurgeon.surgeon$dispatch("-985429374", new Object[]{this}) : this.E;
    }

    @NotNull
    public final p1<l> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-903605773") ? (p1) iSurgeon.surgeon$dispatch("-903605773", new Object[]{this}) : this.C;
    }

    @NotNull
    public final w1<Integer> f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "641234088") ? (w1) iSurgeon.surgeon$dispatch("641234088", new Object[]{this}) : this.j;
    }

    @NotNull
    public final String g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "554805028") ? (String) iSurgeon.surgeon$dispatch("554805028", new Object[]{this}) : this.e;
    }

    public final boolean h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1309683864") ? ((Boolean) iSurgeon.surgeon$dispatch("-1309683864", new Object[]{this})).booleanValue() : this.H;
    }

    @NotNull
    public final p1<l> i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "369848670") ? (p1) iSurgeon.surgeon$dispatch("369848670", new Object[]{this}) : this.p;
    }

    @NotNull
    public final String j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "817234256") ? (String) iSurgeon.surgeon$dispatch("817234256", new Object[]{this}) : this.f;
    }

    @NotNull
    public final p1<kz.c> m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1876674548") ? (p1) iSurgeon.surgeon$dispatch("1876674548", new Object[]{this}) : this.l;
    }

    @NotNull
    public final w1<List<kz.b>> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-32440645") ? (w1) iSurgeon.surgeon$dispatch("-32440645", new Object[]{this}) : this.n;
    }

    @NotNull
    public final p1<c> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1003607007") ? (p1) iSurgeon.surgeon$dispatch("-1003607007", new Object[]{this}) : this.A;
    }

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1453075533")) {
            iSurgeon.surgeon$dispatch("-1453075533", new Object[]{this});
        } else {
            this.u = N0(null, "recommendThemeTab");
        }
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "420813861") ? ((Boolean) iSurgeon.surgeon$dispatch("420813861", new Object[]{this})).booleanValue() : V0().b();
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "856297331") ? ((Boolean) iSurgeon.surgeon$dispatch("856297331", new Object[]{this})).booleanValue() : this.I;
    }

    @Nullable
    public final Object s1(@NotNull Context context, @NotNull RecommendCoordinator$loadCachedFloorData$floors$1 recommendCoordinator$loadCachedFloorData$floors$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1469783163") ? iSurgeon.surgeon$dispatch("1469783163", new Object[]{this, context, recommendCoordinator$loadCachedFloorData$floors$1}) : V0().c(context, recommendCoordinator$loadCachedFloorData$floors$1);
    }

    @Nullable
    public final Object t1(@NotNull Context context, @NotNull RecommendCoordinator$loadCachedTabFloorData$1 recommendCoordinator$loadCachedTabFloorData$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215532644") ? iSurgeon.surgeon$dispatch("-1215532644", new Object[]{this, context, recommendCoordinator$loadCachedTabFloorData$1}) : V0().d(context, recommendCoordinator$loadCachedTabFloorData$1);
    }

    @Nullable
    public final JSONObject u1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817355619")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1817355619", new Object[]{this, Integer.valueOf(i)});
        }
        boolean z = this.M;
        StateFlowImpl stateFlowImpl = this.s;
        if (z) {
            if (i == 0) {
                return (JSONObject) stateFlowImpl.getValue();
            }
            return null;
        }
        kz.b bVar = (kz.b) y.J(i, (List) this.m.getValue());
        if (bVar != null && i.a(bVar.d(), "recommendThemeTab")) {
            return (JSONObject) stateFlowImpl.getValue();
        }
        return null;
    }

    @NotNull
    public final List<wx.a> v1(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774166704")) {
            return (List) iSurgeon.surgeon$dispatch("-1774166704", new Object[]{this, jSONArray});
        }
        i.f(jSONArray, "componentsJson");
        return this.a.a(jSONArray);
    }

    public final void x1(int i, @NotNull Map<String, ? extends JSONObject> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2021461912")) {
            iSurgeon.surgeon$dispatch("-2021461912", new Object[]{this, Integer.valueOf(i), map});
        } else {
            i.f(map, "params");
            this.x.a(new com.aliexpress.android.aesearch.recommend.page.a(i, map));
        }
    }

    public final void y1(int i, @NotNull Map<String, ? extends JSONObject> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "897489232")) {
            iSurgeon.surgeon$dispatch("897489232", new Object[]{this, Integer.valueOf(i), map});
        } else {
            i.f(map, "params");
            this.v.a(new com.aliexpress.android.aesearch.recommend.page.a(i, map));
        }
    }

    public final void z1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289453128")) {
            iSurgeon.surgeon$dispatch("1289453128", new Object[]{this});
        } else {
            this.B.a(l.a);
        }
    }

    public b(@NotNull iz.a aVar, @NotNull iz.b bVar, @NotNull String str, @NotNull kv1.a<com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.a> aVar2) {
        i.f(aVar, "parseUseCase");
        i.f(bVar, "requestParamsUseCase");
        i.f(str, "forYouScenario");
        i.f(aVar2, "cacheUseCaseProvider");
        this.a = aVar;
        this.b = bVar;
        this.c = str;
        this.d = f.b(aVar2);
        this.e = InitSecurityBridge.BLANK_STRING;
        this.f = InitSecurityBridge.BLANK_STRING;
        this.g = InitSecurityBridge.BLANK_STRING;
        this.h = InitSecurityBridge.BLANK_STRING;
        StateFlowImpl stateFlowImplA = x1.a(0);
        this.i = stateFlowImplA;
        this.j = new n1(stateFlowImplA);
        q1 q1VarA = r1.a(1, 5);
        this.k = q1VarA;
        this.l = new m1(q1VarA);
        StateFlowImpl stateFlowImplA2 = x1.a(EmptyList.INSTANCE);
        this.m = stateFlowImplA2;
        this.n = new n1(stateFlowImplA2);
        new m1(r1.a(1, 5));
        q1 q1VarA2 = r1.a(1, 5);
        this.o = q1VarA2;
        this.p = new m1(q1VarA2);
        q1 q1VarA3 = r1.a(0, 6);
        this.q = q1VarA3;
        this.r = new m1(q1VarA3);
        StateFlowImpl stateFlowImplA3 = x1.a((Object) null);
        this.s = stateFlowImplA3;
        this.t = new n1(stateFlowImplA3);
        this.u = i0.e();
        q1 q1VarA4 = r1.a(16, 5);
        this.v = q1VarA4;
        this.w = new m1(q1VarA4);
        q1 q1VarA5 = r1.a(16, 5);
        this.x = q1VarA5;
        this.y = new m1(q1VarA5);
        q1 q1VarA6 = r1.a(16, 5);
        this.z = q1VarA6;
        this.A = new m1(q1VarA6);
        q1 q1VarA7 = r1.a(1, 5);
        this.B = q1VarA7;
        this.C = new m1(q1VarA7);
        q1 q1VarA8 = r1.a(1, 5);
        this.D = q1VarA8;
        this.E = new m1(q1VarA8);
        StateFlowImpl stateFlowImplA4 = x1.a((Object) null);
        this.J = stateFlowImplA4;
        this.K = new n1(stateFlowImplA4);
    }
}
