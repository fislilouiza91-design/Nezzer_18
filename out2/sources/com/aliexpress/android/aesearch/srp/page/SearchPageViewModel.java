package com.aliexpress.android.aesearch.srp.page;

import android.os.Bundle;
import androidx.lifecycle.a1;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.couponfloor.repo.CouponFloorFatigueRepoImpl;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchPageViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean A;

    @NotNull
    public String B;

    @NotNull
    public String C;

    @NotNull
    public com.aliexpress.android.aesearch.srp.page.a.C0050a D;

    @NotNull
    public final g a;

    @NotNull
    public final j b;

    @NotNull
    public final com.aliexpress.android.aesearch.srp.page.a c;

    @NotNull
    public final UserBehaviorUseCase d;

    @NotNull
    public final c e;

    @NotNull
    public final b f;

    @NotNull
    public final px.a g;

    @NotNull
    public final sx.a h;

    @NotNull
    public final y10.a i;

    @NotNull
    public final c00.a j;

    @NotNull
    public final kotlinx.coroutines.internal.f k;

    @NotNull
    public final e0<Boolean> l;

    @NotNull
    public final e0<a20.b> m;

    @NotNull
    public final e0<Boolean> n;

    @NotNull
    public final e0<k> o;
    public boolean p;

    @NotNull
    public z10.i q;

    @NotNull
    public c.a r;
    public int s;

    @Nullable
    public fy.a t;

    @Nullable
    public JSONObject u;
    public boolean v;
    public boolean w;
    public long x;

    @NotNull
    public String y;
    public boolean z;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g a;

        @NotNull
        public final j b;

        @NotNull
        public final com.aliexpress.android.aesearch.srp.page.a c;

        @NotNull
        public final UserBehaviorUseCase d;

        @NotNull
        public final c e;

        @NotNull
        public final b f;

        @NotNull
        public final px.a g;

        @NotNull
        public final sx.a h;

        @NotNull
        public final y10.a i;

        public a(kx.b bVar, SearchResultFragment.AnonymousClass1 anonymousClass1, SearchResultFragment.AnonymousClass2 anonymousClass2, SearchResultFragment.AnonymousClass3 anonymousClass3, SearchResultFragment.AnonymousClass4 anonymousClass4, SearchResultFragment.AnonymousClass5 anonymousClass5) {
            g gVar = new g(new l(0), bVar, anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4, anonymousClass5);
            j jVar = new j();
            com.aliexpress.android.aesearch.srp.page.a aVar = new com.aliexpress.android.aesearch.srp.page.a();
            UserBehaviorUseCase userBehaviorUseCase = new UserBehaviorUseCase();
            c cVar = new c();
            b bVar2 = new b();
            px.a aVar2 = new px.a(new nx.a(), new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchPageViewModel$Factory$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m566invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "951667127") ? (Boolean) iSurgeon.surgeon$dispatch("951667127", new Object[]{this}) : Boolean.valueOf(y51.c.b().a().isDebug());
                }
            });
            sx.a aVar3 = new sx.a();
            y10.a aVar4 = new y10.a();
            this.a = gVar;
            this.b = jVar;
            this.c = aVar;
            this.d = userBehaviorUseCase;
            this.e = cVar;
            this.f = bVar2;
            this.g = aVar2;
            this.h = aVar3;
            this.i = aVar4;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1775867154")) {
                return (T) iSurgeon.surgeon$dispatch("1775867154", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            if (cls.isAssignableFrom(SearchPageViewModel.class)) {
                return new SearchPageViewModel(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
            }
            throw new IllegalArgumentException("Unknown ViewModel class: ".concat(cls.getName()));
        }
    }

    public SearchPageViewModel(g gVar, j jVar, com.aliexpress.android.aesearch.srp.page.a aVar, UserBehaviorUseCase userBehaviorUseCase, c cVar, b bVar, px.a aVar2, sx.a aVar3, y10.a aVar4) {
        c00.a aVar5 = new c00.a(new c00.b(new CouponFloorFatigueRepoImpl(), new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchPageViewModel.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1468595616")) {
                    return (String) iSurgeon.surgeon$dispatch("-1468595616", new Object[]{this});
                }
                String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
                kotlin.jvm.internal.i.e(str, "SimpleDateFormat(\"yyyyMM…Locale.US).format(Date())");
                return str;
            }
        }));
        kotlin.jvm.internal.i.f(gVar, "useCase");
        kotlin.jvm.internal.i.f(jVar, "renderUseCase");
        kotlin.jvm.internal.i.f(aVar, "pageArgsUseCase");
        kotlin.jvm.internal.i.f(userBehaviorUseCase, "behaviorUseCase");
        kotlin.jvm.internal.i.f(cVar, "responseParamsUseCase");
        kotlin.jvm.internal.i.f(bVar, "pagePvTrackUseCase");
        kotlin.jvm.internal.i.f(aVar2, "debugParamUseCase");
        kotlin.jvm.internal.i.f(aVar3, "exceptionTrackUseCase");
        kotlin.jvm.internal.i.f(aVar4, "pvFeatureUseCase");
        this.a = gVar;
        this.b = jVar;
        this.c = aVar;
        this.d = userBehaviorUseCase;
        this.e = cVar;
        this.f = bVar;
        this.g = aVar2;
        this.h = aVar3;
        this.i = aVar4;
        this.j = aVar5;
        a2 a2VarA = am1.d.a();
        ax1.b bVar2 = q0.a;
        this.k = f0.a(kotlin.coroutines.h.a.a.b(u.a.m0(), a2VarA));
        Boolean bool = Boolean.FALSE;
        this.l = new e0<>(bool);
        this.m = new e0<>();
        this.n = new e0<>(bool);
        this.o = new e0<>();
        this.q = new z10.i();
        this.r = new c.a(0);
        this.s = 1;
        this.v = true;
        this.y = InitSecurityBridge.BLANK_STRING;
        this.B = InitSecurityBridge.BLANK_STRING;
        this.C = InitSecurityBridge.BLANK_STRING;
        this.D = new com.aliexpress.android.aesearch.srp.page.a.C0050a(null, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, i0.e());
    }

    public static void D1(SearchPageViewModel searchPageViewModel) {
        z10.i iVar = new z10.i();
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-253872532")) {
            iSurgeon.surgeon$dispatch("-253872532", new Object[]{searchPageViewModel, iVar});
            return;
        }
        if (searchPageViewModel.g.b()) {
            searchPageViewModel.B1(iVar);
            return;
        }
        searchPageViewModel.s = 1;
        z10.i iVarU0 = searchPageViewModel.U0(iVar, 1, false, true);
        searchPageViewModel.q = iVarU0;
        iVarU0.h("isStream", "true");
        e0<Boolean> e0Var = searchPageViewModel.l;
        Boolean bool = Boolean.TRUE;
        e0Var.m(bool);
        if (searchPageViewModel.p) {
            searchPageViewModel.n.m(bool);
        }
        searchPageViewModel.m.m((Object) null);
        kotlinx.coroutines.f.a(searchPageViewModel.k, q0.b, (CoroutineStart) null, new SearchPageViewModel$requestStream$1(searchPageViewModel, iVarU0, null), 2);
    }

    public static final k N0(SearchPageViewModel searchPageViewModel, k kVar, String str) {
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699931585")) {
            return (k) iSurgeon.surgeon$dispatch("-1699931585", new Object[]{searchPageViewModel, kVar, str});
        }
        return kVar instanceof k.b ? k.b.a((k.b) kVar, str) : kVar;
    }

    public static final k O0(SearchPageViewModel searchPageViewModel, k kVar) {
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512613630")) {
            return (k) iSurgeon.surgeon$dispatch("512613630", new Object[]{searchPageViewModel, kVar});
        }
        return kVar instanceof k.c ? k.c.a((k.c) kVar) : kVar;
    }

    public static final void P0(SearchPageViewModel searchPageViewModel, Exception exc, String str) {
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300002729")) {
            iSurgeon.surgeon$dispatch("300002729", new Object[]{searchPageViewModel, exc, str});
            return;
        }
        try {
            qx.a aVar = qx.a.a;
            String message = exc.getMessage();
            if (message == null) {
                message = "unknown render error";
            }
            aVar.a("ProductList", "30002", message, i0.i(new Pair[]{new Pair("renderType", "loadData"), new Pair("renderOperate", str), new Pair("scenario", "productList")}));
        } catch (Exception unused) {
        }
    }

    public static final void S0(SearchPageViewModel searchPageViewModel, a20.c cVar) {
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45922181")) {
            iSurgeon.surgeon$dispatch("45922181", new Object[]{searchPageViewModel, cVar});
            return;
        }
        if (!cVar.h()) {
            searchPageViewModel.z = true;
            searchPageViewModel.A = false;
            return;
        }
        c.a aVar = searchPageViewModel.r;
        fy.a aVarG = cVar.g();
        searchPageViewModel.r = searchPageViewModel.e.b(aVar, aVarG != null ? aVarG.e() : null);
        fy.a aVarG2 = cVar.g();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1757877976")) {
            iSurgeon2.surgeon$dispatch("-1757877976", new Object[]{searchPageViewModel, aVarG2});
        } else {
            searchPageViewModel.t = aVarG2;
            if (searchPageViewModel.u == null) {
                searchPageViewModel.u = aVarG2 != null ? aVarG2.d() : null;
            }
        }
        searchPageViewModel.x = System.currentTimeMillis();
        fy.a aVarG3 = cVar.g();
        String strG = aVarG3 != null ? aVarG3.g() : null;
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        searchPageViewModel.y = strG;
        searchPageViewModel.z = false;
        searchPageViewModel.A = cVar.a().isEmpty();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void T0(SearchPageViewModel searchPageViewModel, a20.c cVar) {
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173772277")) {
            iSurgeon.surgeon$dispatch("1173772277", new Object[]{searchPageViewModel, cVar});
            return;
        }
        try {
            a20.b bVarB = cVar.b();
            qx.a aVar = qx.a.a;
            JSONObject jSONObject = InitSecurityBridge.BLANK_STRING;
            if (bVarB != null && bVarB.d()) {
                z10.b bVarC = cVar.b().c();
                StringBuilder sb = new StringBuilder("code = ");
                sb.append(bVarC != null ? Integer.valueOf(bVarC.a()) : null);
                sb.append(", msg = ");
                sb.append(bVarC != null ? bVarC.c() : null);
                String string = sb.toString();
                Pair pair = new Pair("scenario", "productList");
                String strB = bVarC != null ? bVarC.b() : null;
                if (strB == null) {
                    strB = InitSecurityBridge.BLANK_STRING;
                }
                Pair pair2 = new Pair("exceptionName", strB);
                JSONObject jSONObjectD = bVarC != null ? bVarC.d() : null;
                if (jSONObjectD != null) {
                    jSONObject = jSONObjectD;
                }
                aVar.a("ProductList", "10000", string, i0.i(new Pair[]{pair, pair2, new Pair("retCode", jSONObject)}));
                return;
            }
            fy.a aVarG = cVar.g();
            String strG = aVarG != null ? aVarG.g() : null;
            String str = strG == null ? InitSecurityBridge.BLANK_STRING : strG;
            boolean zContainsKey = cVar.c().containsKey("direct");
            sx.a aVar2 = searchPageViewModel.h;
            JSONObject jSONObjectF = cVar.f();
            JSONObject jSONObjectF2 = cVar.f();
            JSONObject jSONObject2 = jSONObjectF2 != null ? jSONObjectF2.getJSONObject("mods") : null;
            JSONObject jSONObjectF3 = cVar.f();
            JSONObject jSONObject3 = jSONObjectF3 != null ? jSONObjectF3.getJSONObject("pageInfo") : null;
            JSONObject jSONObjectF4 = cVar.f();
            JSONArray jSONArray = jSONObjectF4 != null ? jSONObjectF4.getJSONArray("templates") : null;
            JSONObject jSONObjectF5 = cVar.f();
            aVar.d("ProductList", aVar2.f(jSONObjectF, jSONObject2, jSONObject3, jSONArray, jSONObjectF5 != null ? jSONObjectF5.getJSONObject("layoutInfo") : null, zContainsKey, str));
            searchPageViewModel.H1(cVar);
            searchPageViewModel.I1(cVar);
        } catch (Exception unused) {
        }
    }

    public static void v1(SearchPageViewModel searchPageViewModel) {
        z10.i iVar = new z10.i();
        searchPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177636896")) {
            iSurgeon.surgeon$dispatch("-1177636896", new Object[]{searchPageViewModel, iVar});
            return;
        }
        int i = searchPageViewModel.s + 1;
        z10.i iVarU0 = searchPageViewModel.U0(iVar, i, true, false);
        searchPageViewModel.q = iVarU0;
        iVarU0.g("isStream");
        iVarU0.d("pinPids");
        kotlinx.coroutines.f.a(searchPageViewModel.k, q0.b, (CoroutineStart) null, new SearchPageViewModel$loadMore$1(searchPageViewModel, iVarU0, i, null), 2);
    }

    public final void A1(@NotNull String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2064586756")) {
            iSurgeon.surgeon$dispatch("2064586756", new Object[]{this, strArr});
        } else {
            this.q.g((String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    public final void B1(@NotNull z10.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586678476")) {
            iSurgeon.surgeon$dispatch("1586678476", new Object[]{this, iVar});
            return;
        }
        this.s = 1;
        z10.i iVarU0 = U0(iVar, 1, false, true);
        this.q = iVarU0;
        iVarU0.g("isStream");
        Y0(iVarU0);
    }

    public final void C1(@NotNull z10.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982136330")) {
            iSurgeon.surgeon$dispatch("1982136330", new Object[]{this, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(iVar, "dynamicParams");
        this.s = 1;
        z10.i iVarU0 = U0(iVar, 1, false, true);
        iVarU0.g("isStream");
        Y0(iVarU0);
    }

    public final void E1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1242957783")) {
            iSurgeon.surgeon$dispatch("1242957783", new Object[]{this, Boolean.FALSE});
        } else {
            this.A = false;
        }
    }

    public final void F1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784751573")) {
            iSurgeon.surgeon$dispatch("-784751573", new Object[]{this, Boolean.TRUE});
        } else {
            this.z = true;
        }
    }

    public final void G1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058560726")) {
            iSurgeon.surgeon$dispatch("-2058560726", new Object[]{this, Boolean.TRUE});
        } else {
            this.w = true;
        }
    }

    public final void H1(a20.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607810066")) {
            iSurgeon.surgeon$dispatch("-1607810066", new Object[]{this, cVar});
            return;
        }
        String str = this.q.i().get("aiRecWords");
        if (str == null || str.length() == 0 || cVar.c().containsKey("deepInsight")) {
            return;
        }
        qx.a.a.a("ProductList", "40001", str, this.q.i());
    }

    public final void I1(a20.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340704586")) {
            iSurgeon.surgeon$dispatch("-1340704586", new Object[]{this, cVar});
            return;
        }
        fy.a aVarG = cVar.g();
        if (aVarG != null && cVar.h() && cVar.a().isEmpty() && aVarG.c()) {
            qx.a.a.a("ProductList", "40002", "LoadMoreState=empty_cells,finished=" + (true ^ aVarG.c()) + ",position=" + this.s, null);
        }
    }

    public final z10.i U0(z10.i iVar, int i, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104229477")) {
            return (z10.i) iSurgeon.surgeon$dispatch("2104229477", new Object[]{this, iVar, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        z10.i iVarF = iVar.f(this.q);
        iVarF.h("page", String.valueOf(i));
        this.r = this.e.a(this.r, iVarF, z);
        UserBehaviorUseCase userBehaviorUseCase = this.d;
        iVarF.e(userBehaviorUseCase.a());
        String strA = iVarF.a("q");
        if (strA == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        iVarF.e(this.i.a(strA, userBehaviorUseCase.b()));
        for (Map.Entry<String, String> entry : this.g.a("999").entrySet()) {
            iVarF.h(entry.getKey(), entry.getValue());
        }
        iVarF.g("dayFloorFatigue");
        for (Map.Entry<String, String> entry2 : this.j.a(z2).entrySet()) {
            iVarF.h(entry2.getKey(), entry2.getValue());
        }
        return iVarF;
    }

    @NotNull
    public final Map<String, String> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1431789776") ? (Map) iSurgeon.surgeon$dispatch("-1431789776", new Object[]{this}) : this.d.a();
    }

    @NotNull
    public final Map W0(@NotNull SearchResultFragment searchResultFragment, @Nullable fy.a aVar, @NotNull Map map, @NotNull Map map2, int i, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573603167")) {
            return (Map) iSurgeon.surgeon$dispatch("1573603167", new Object[]{this, searchResultFragment, aVar, map, map2, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        kotlin.jvm.internal.i.f(map, "searchParams");
        kotlin.jvm.internal.i.f(map2, "pageArgs");
        return this.f.a(searchResultFragment, aVar, i0.m(map, z10.j.a.a("mainSearch")), map2, i, z, z2);
    }

    public final boolean X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616988369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-616988369", new Object[]{this})).booleanValue();
        }
        boolean z = this.v;
        this.v = false;
        return z;
    }

    public final void Y0(z10.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984183466")) {
            iSurgeon.surgeon$dispatch("-1984183466", new Object[]{this, iVar});
            return;
        }
        e0<Boolean> e0Var = this.l;
        Boolean bool = Boolean.TRUE;
        e0Var.m(bool);
        if (this.p) {
            this.n.m(bool);
        }
        this.m.m((Object) null);
        kotlinx.coroutines.f.a(this.k, q0.b, (CoroutineStart) null, new SearchPageViewModel$executeFirstPageRequest$1(this, iVar, null), 2);
    }

    public final int Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255819034") ? ((Integer) iSurgeon.surgeon$dispatch("-1255819034", new Object[]{this})).intValue() : this.s;
    }

    @NotNull
    public final String a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2014472532") ? (String) iSurgeon.surgeon$dispatch("2014472532", new Object[]{this}) : this.C;
    }

    @NotNull
    public final e0<a20.b> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1539435041") ? (e0) iSurgeon.surgeon$dispatch("1539435041", new Object[]{this}) : this.m;
    }

    @Nullable
    public final JSONObject c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1466405211") ? (JSONObject) iSurgeon.surgeon$dispatch("1466405211", new Object[]{this}) : this.u;
    }

    @NotNull
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135523122")) {
            return (String) iSurgeon.surgeon$dispatch("-2135523122", new Object[]{this});
        }
        String strA = this.q.a("q");
        return strA == null ? InitSecurityBridge.BLANK_STRING : strA;
    }

    public final long e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-514438417") ? ((Long) iSurgeon.surgeon$dispatch("-514438417", new Object[]{this})).longValue() : this.x;
    }

    public final boolean f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-488157291") ? ((Boolean) iSurgeon.surgeon$dispatch("-488157291", new Object[]{this})).booleanValue() : this.A;
    }

    public final boolean g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1471501657") ? ((Boolean) iSurgeon.surgeon$dispatch("1471501657", new Object[]{this})).booleanValue() : this.z;
    }

    @Nullable
    public final fy.a h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1142239436") ? (fy.a) iSurgeon.surgeon$dispatch("1142239436", new Object[]{this}) : this.t;
    }

    @NotNull
    public final String i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2090526417") ? (String) iSurgeon.surgeon$dispatch("-2090526417", new Object[]{this}) : this.y;
    }

    @NotNull
    public final com.aliexpress.android.aesearch.srp.page.a.C0050a j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-489799519") ? (com.aliexpress.android.aesearch.srp.page.a.C0050a) iSurgeon.surgeon$dispatch("-489799519", new Object[]{this}) : this.D;
    }

    public final int m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280693202")) {
            return ((Integer) iSurgeon.surgeon$dispatch("280693202", new Object[]{this})).intValue();
        }
        return 20;
    }

    @NotNull
    public final String n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2071253263") ? (String) iSurgeon.surgeon$dispatch("-2071253263", new Object[]{this}) : this.B;
    }

    @NotNull
    public final e0<k> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-185116655") ? (e0) iSurgeon.surgeon$dispatch("-185116655", new Object[]{this}) : this.o;
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "985950296")) {
            iSurgeon.surgeon$dispatch("985950296", new Object[]{this});
            return;
        }
        super.onCleared();
        this.i.b();
        f0.b(this.k);
    }

    @NotNull
    public final Map<String, String> p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-852560622") ? (Map) iSurgeon.surgeon$dispatch("-852560622", new Object[]{this}) : this.q.i();
    }

    public final boolean q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1138160354") ? ((Boolean) iSurgeon.surgeon$dispatch("1138160354", new Object[]{this})).booleanValue() : this.w;
    }

    public final void r1(@Nullable String str, @Nullable Bundle bundle, @Nullable Bundle bundle2) {
        Map mapE;
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223676787")) {
            iSurgeon.surgeon$dispatch("1223676787", new Object[]{this, bundle, bundle2, str});
            return;
        }
        String str2 = null;
        if (bundle == null || (setKeySet = bundle.keySet()) == null) {
            mapE = i0.e();
        } else {
            int iA = h0.a(s.m(setKeySet));
            if (iA < 16) {
                iA = 16;
            }
            mapE = new LinkedHashMap(iA);
            for (Object obj : setKeySet) {
                Object obj2 = bundle.get((String) obj);
                mapE.put(obj, obj2 != null ? obj2.toString() : null);
            }
        }
        String string = bundle2 != null ? bundle2.getString("keywords") : null;
        try {
            HashMap map = ke.i.e;
            if (map != null) {
                str2 = (String) map.get("TmUrl");
            }
        } catch (Throwable unused) {
        }
        com.aliexpress.android.aesearch.srp.page.a.b bVarD = this.c.d(string, str2, str, mapE);
        this.D = bVarD.b();
        this.q = bVarD.a();
        this.B = bVarD.b().c();
        this.C = bVarD.b().a();
    }

    public final boolean s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "420631268") ? ((Boolean) iSurgeon.surgeon$dispatch("420631268", new Object[]{this})).booleanValue() : this.v;
    }

    @NotNull
    public final e0<Boolean> t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "444289761") ? (e0) iSurgeon.surgeon$dispatch("444289761", new Object[]{this}) : this.l;
    }

    @NotNull
    public final e0<Boolean> u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-360109440") ? (e0) iSurgeon.surgeon$dispatch("-360109440", new Object[]{this}) : this.n;
    }

    public final void x1(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090567549")) {
            iSurgeon.surgeon$dispatch("2090567549", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        UserBehaviorUseCase userBehaviorUseCase = this.d;
        userBehaviorUseCase.e(i, str);
        userBehaviorUseCase.d(i, str);
    }

    public final void y1(int i, @NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724991160")) {
            iSurgeon.surgeon$dispatch("-724991160", new Object[]{this, str, Integer.valueOf(i), Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(str, "productId");
            this.d.c(i, str, z);
        }
    }

    public final void z1(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722693109")) {
            iSurgeon.surgeon$dispatch("-1722693109", new Object[]{this, str, Integer.valueOf(i)});
            return;
        }
        this.d.d(i, str);
        String strD1 = d1();
        if (strD1.length() > 0) {
            this.i.d(strD1, str);
        }
    }
}
