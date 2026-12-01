package com.aliexpress.android.aesearch.category.page;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.CategoryPreRequestManager;
import com.aliexpress.android.aesearch.category.usecase.c0;
import com.aliexpress.android.aesearch.category.usecase.d0;
import com.aliexpress.android.aesearch.category.usecase.n0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class m implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c0 a;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.h b;

    @NotNull
    public final gx.a c;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.j d;

    @NotNull
    public final CategoryPreRequestManager e;

    @NotNull
    public final mx.c f;

    @Nullable
    public CategoryPageViewModel$startRequest$3 g;

    @Nullable
    public JSONObject h;

    @NotNull
    public final kotlin.e i;

    public m(int i) {
        c0 c0Var = new c0(0);
        com.aliexpress.android.aesearch.category.usecase.h hVar = new com.aliexpress.android.aesearch.category.usecase.h();
        gx.a aVar = new gx.a(0);
        com.aliexpress.android.aesearch.category.usecase.j jVar = new com.aliexpress.android.aesearch.category.usecase.j();
        CategoryPreRequestManager categoryPreRequestManagerA = CategoryPreRequestManager.h.a();
        mx.c cVar = new mx.c(null);
        kotlin.jvm.internal.i.f(categoryPreRequestManagerA, "preRequestManager");
        this.a = c0Var;
        this.b = hVar;
        this.c = aVar;
        this.d = jVar;
        this.e = categoryPreRequestManagerA;
        this.f = cVar;
        this.i = kotlin.f.b(new kv1.a<Handler>() { // from class: com.aliexpress.android.aesearch.category.page.DefaultCategoryFirstScreenLoader$mainHandler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Handler m352invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1573293096") ? (Handler) iSurgeon.surgeon$dispatch("1573293096", new Object[]{this}) : new Handler(Looper.getMainLooper());
            }
        });
    }

    public static void d(CategoryPageViewModel$startRequest$3 categoryPageViewModel$startRequest$3, final m mVar, final String str, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832713359")) {
            iSurgeon.surgeon$dispatch("-832713359", new Object[]{categoryPageViewModel$startRequest$3, mVar, str, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(categoryPageViewModel$startRequest$3, "$callback");
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$selectedTab");
        gx.g.b bVar = gVar instanceof gx.g.b ? (gx.g.b) gVar : null;
        JSONObject jSONObjectA = bVar != null ? bVar.a() : null;
        categoryPageViewModel$startRequest$3.invoke(jSONObjectA);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-484718873")) {
            iSurgeon2.surgeon$dispatch("-484718873", new Object[]{mVar, str, jSONObjectA});
            return;
        }
        final String strB = mVar.d.b(jSONObjectA);
        if (strB == null) {
            return;
        }
        d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.android.aesearch.category.page.k
            public final Object run(d61.f.b bVar2) {
                String str2 = strB;
                return m.e(this.a, str, str2, (d61.f.e) bVar2);
            }
        });
    }

    public static kotlin.l e(m mVar, String str, String str2, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905523754")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("905523754", new Object[]{mVar, str, str2, eVar});
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$selectedTab");
        mVar.c.g(str, str2);
        return kotlin.l.a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    public static Boolean f(m mVar, String str, String str2, CategoryPageViewModel$startRequest$1 categoryPageViewModel$startRequest$1, d61.f.e eVar) {
        JSONObject jSONObjectA;
        Object obj;
        Object obj2;
        JSONObject jSONObjectB;
        hx.b bVarA;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "411661018")) {
            return (Boolean) iSurgeon.surgeon$dispatch("411661018", new Object[]{mVar, str, str2, categoryPageViewModel$startRequest$1, eVar});
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$pageKey");
        kotlin.jvm.internal.i.f(str2, "$selectedTab");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "295121194")) {
            bVarA = (hx.b) iSurgeon2.surgeon$dispatch("295121194", new Object[]{mVar, str, str2});
        } else {
            CategoryPreRequestManager categoryPreRequestManager = mVar.e;
            if (categoryPreRequestManager.e(str) == null) {
                n0 n0VarF = categoryPreRequestManager.f(str);
                gx.a aVar = mVar.c;
                if (n0VarF == null || (jSONObjectA = n0VarF.a()) == null) {
                    String strC = aVar.c(str, str2);
                    if (strC == null) {
                        jSONObjectA = null;
                    } else {
                        if (strC.length() <= 0) {
                            strC = null;
                        }
                        if (strC != null) {
                            try {
                                obj = Result.constructor-impl(JSON.parseObject(strC));
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(kotlin.g.a(th));
                            }
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            jSONObjectA = (JSONObject) obj;
                        } else {
                            jSONObjectA = null;
                        }
                    }
                }
                if (n0VarF == null || (jSONObjectB = n0VarF.b()) == null) {
                    String strE = aVar.e(str2);
                    if (strE != null) {
                        try {
                            obj2 = Result.constructor-impl(JSON.parseObject(strE));
                        } catch (Throwable th2) {
                            obj2 = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = null;
                        }
                        jSONObjectB = (JSONObject) obj2;
                    } else {
                        jSONObjectB = null;
                    }
                }
                if (jSONObjectA != null) {
                    bVarA = mVar.b.a(jSONObjectA);
                    bVarA.q(jSONObjectB);
                    bVarA.n(jSONObjectB != null);
                    bVarA.o(jSONObjectB == null);
                    if (ky.b.a.b()) {
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("CategoryNav", ": ", "[loader/cache] hit, items=", sb);
                        sbA.append(bVarA.e().size());
                        sbA.append(" isEmpty=");
                        sbA.append(bVarA.l());
                        sbA.append(" hasRcmd=");
                        System.out.println((Object) a8.a.b(sbA, jSONObjectB != null, sb));
                    }
                } else if (ky.b.a.b()) {
                    System.out.println((Object) (ky.b.a("CategoryNav") + ": " + "[loader/cache] no cached config for pageKey=".concat(str)));
                }
            } else if (ky.b.a.b()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ky.b.a("CategoryNav"));
                sb2.append(": ");
                sb2.append("[loader/cache] preloaded data ready for " + str + ", leave it to requestConfig");
                System.out.println((Object) sb2.toString());
            }
            bVarA = null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        return Boolean.valueOf((InstrumentAPI.support(iSurgeon3, "-1248549360") ? (Handler) iSurgeon3.surgeon$dispatch("-1248549360", new Object[]{mVar}) : (Handler) mVar.i.getValue()).post(new com.aliexpress.anc.adapter.multitype.g(categoryPageViewModel$startRequest$1, bVarA, i)));
    }

    public static void g(CategoryPageViewModel$startRequest$2 categoryPageViewModel$startRequest$2, final m mVar, final String str, final String str2, Map map, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-907618933")) {
            iSurgeon.surgeon$dispatch("-907618933", new Object[]{categoryPageViewModel$startRequest$2, mVar, str, str2, map, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$pageKey");
        kotlin.jvm.internal.i.f(str2, "$selectedTab");
        kotlin.jvm.internal.i.f(map, "$extraParams");
        if (!(gVar instanceof gx.g.b)) {
            if (ky.b.a.b()) {
                ky.b.a("CategoryNav");
                gVar.toString();
            }
            categoryPageViewModel$startRequest$2.invoke((Object) null);
            return;
        }
        gx.g.b bVar = (gx.g.b) gVar;
        hx.b bVarA = mVar.b.a(bVar.a());
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("CategoryNav", ": ", "[loader/config] parsed items=", sb);
            sbA.append(bVarA.e().size());
            sbA.append(" isEmpty=");
            sbA.append(bVarA.l());
            sbA.append(" selectedTab=");
            sbA.append(bVarA.j());
            sbA.append(" themeStyle=");
            sbA.append(bVarA.k());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        categoryPageViewModel$startRequest$2.invoke(bVarA);
        if (mVar.m()) {
            JSONObject jSONObjectA = bVar.a();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1060788022")) {
                iSurgeon2.surgeon$dispatch("-1060788022", new Object[]{mVar, str, str2, jSONObjectA});
            } else {
                final String strA = mVar.d.a(jSONObjectA);
                if (strA != null) {
                    d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.android.aesearch.category.page.l
                        public final Object run(d61.f.b bVar2) {
                            String str3 = strA;
                            return m.i(this.a, str, str2, str3, (d61.f.e) bVar2);
                        }
                    });
                }
            }
        }
        if (mVar.n()) {
            mVar.k(bVarA.b(), str2, map);
        }
    }

    public static void h(CategoryPageViewModel$startRequest$1 categoryPageViewModel$startRequest$1, hx.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397355622")) {
            iSurgeon.surgeon$dispatch("397355622", new Object[]{categoryPageViewModel$startRequest$1, bVar});
        } else {
            categoryPageViewModel$startRequest$1.invoke(bVar);
        }
    }

    public static kotlin.l i(m mVar, String str, String str2, String str3, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478396424")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("1478396424", new Object[]{mVar, str, str2, str3, eVar});
        }
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$pageKey");
        kotlin.jvm.internal.i.f(str2, "$selectedTab");
        mVar.c.f(str, str2, str3);
        return kotlin.l.a;
    }

    public static void j(n0 n0Var, CategoryPageViewModel$startRequest$2 categoryPageViewModel$startRequest$2, hx.b bVar, m mVar, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1865433184")) {
            iSurgeon.surgeon$dispatch("-1865433184", new Object[]{n0Var, categoryPageViewModel$startRequest$2, bVar, mVar, str, map});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "$configData");
        kotlin.jvm.internal.i.f(mVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$selectedTab");
        kotlin.jvm.internal.i.f(map, "$extraParams");
        JSONObject jSONObjectB = n0Var.b();
        if (jSONObjectB != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1607929014")) {
                iSurgeon2.surgeon$dispatch("1607929014", new Object[]{mVar, jSONObjectB});
            } else {
                CategoryPageViewModel$startRequest$3 categoryPageViewModel$startRequest$3 = mVar.g;
                if (categoryPageViewModel$startRequest$3 != null) {
                    categoryPageViewModel$startRequest$3.invoke(jSONObjectB);
                } else {
                    mVar.h = jSONObjectB;
                }
            }
        }
        categoryPageViewModel$startRequest$2.invoke(bVar);
        if (n0Var.b() == null && mVar.n()) {
            mVar.k(bVar.b(), str, map);
        }
    }

    @Override // com.aliexpress.android.aesearch.category.page.a
    public void a(@NotNull String str, @NotNull CategoryPageViewModel$startRequest$3 categoryPageViewModel$startRequest$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "353857140")) {
            iSurgeon.surgeon$dispatch("353857140", new Object[]{this, str, categoryPageViewModel$startRequest$3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        this.g = categoryPageViewModel$startRequest$3;
        JSONObject jSONObject = this.h;
        if (jSONObject != null) {
            this.h = null;
            categoryPageViewModel$startRequest$3.invoke(jSONObject);
        }
    }

    @Override // com.aliexpress.android.aesearch.category.page.a
    public final void b(@NotNull final String str, @NotNull final String str2, @NotNull final Map map, @Nullable String str3, @NotNull final CategoryPageViewModel$startRequest$2 categoryPageViewModel$startRequest$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575119847")) {
            iSurgeon.surgeon$dispatch("-1575119847", new Object[]{this, str, str2, map, str3, categoryPageViewModel$startRequest$2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        kotlin.jvm.internal.i.f(map, "extraParams");
        n0 n0VarO = o(str);
        if ((n0VarO != null ? n0VarO.a() : null) != null) {
            if (ky.b.a.b()) {
                System.out.println((Object) (ky.b.a("CategoryNav") + ": " + "[loader/config] consume preloaded data for ".concat(str)));
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "321753767")) {
                iSurgeon2.surgeon$dispatch("321753767", new Object[]{this, n0VarO, str2, map, categoryPageViewModel$startRequest$2});
                return;
            }
            JSONObject jSONObjectA = n0VarO.a();
            kotlin.jvm.internal.i.c(jSONObjectA);
            hx.b bVarA = this.b.a(jSONObjectA);
            ISurgeon iSurgeon3 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon3, "-1248549360") ? (Handler) iSurgeon3.surgeon$dispatch("-1248549360", new Object[]{this}) : (Handler) this.i.getValue()).post(new h(n0VarO, categoryPageViewModel$startRequest$2, bVarA, this, str2, map, 0));
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-750963864")) {
            iSurgeon4.surgeon$dispatch("-750963864", new Object[]{this, str, str2, map, str3, categoryPageViewModel$startRequest$2});
            return;
        }
        String strL = l();
        String str4 = str2.length() == 0 ? null : str2;
        String strB = com.aliexpress.android.aesearch.category.usecase.f.a.b();
        int iA = this.f.a();
        Integer numValueOf = Integer.valueOf(iA);
        if (iA <= 0) {
            numValueOf = null;
        }
        d0 d0VarA = this.a.a(strL, str4, str3, strB, numValueOf != null ? numValueOf.toString() : null, map);
        if (!(d0VarA instanceof d0.b)) {
            if (ky.b.a.b()) {
                ky.b.a("CategoryNav");
            }
            categoryPageViewModel$startRequest$2.invoke((Object) null);
            return;
        }
        if (ky.b.a.b()) {
            System.out.println((Object) (ky.b.a("CategoryNav") + ": " + "[loader/config] request start, selectedTab=".concat(str2)));
        }
        new gx.e().c(new gx.f(7, ((d0.b) d0VarA).a()), new gx.h() { // from class: com.aliexpress.android.aesearch.category.page.i
            @Override // gx.h
            public final void c(gx.g gVar) {
                m.g(categoryPageViewModel$startRequest$2, this, str, str2, map, gVar);
            }
        });
    }

    @Override // com.aliexpress.android.aesearch.category.page.a
    public void c(@NotNull final String str, @NotNull final String str2, @NotNull final CategoryPageViewModel$startRequest$1 categoryPageViewModel$startRequest$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1971152047")) {
            iSurgeon.surgeon$dispatch("-1971152047", new Object[]{this, str, str2, categoryPageViewModel$startRequest$1});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        d61.e.b().b(new d61.f.a() { // from class: com.aliexpress.android.aesearch.category.page.g
            public final Object run(d61.f.b bVar) {
                CategoryPageViewModel$startRequest$1 categoryPageViewModel$startRequest$2 = categoryPageViewModel$startRequest$1;
                return m.f(this.a, str, str2, categoryPageViewModel$startRequest$2, (d61.f.e) bVar);
            }
        });
    }

    public final void k(JSONObject jSONObject, final String str, Map map) {
        Map mapE;
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618171147")) {
            iSurgeon.surgeon$dispatch("-1618171147", new Object[]{this, str, jSONObject, map});
            return;
        }
        final CategoryPageViewModel$startRequest$3 categoryPageViewModel$startRequest$3 = this.g;
        if (categoryPageViewModel$startRequest$3 == null) {
            return;
        }
        int iA = this.f.a();
        Integer numValueOf = Integer.valueOf(iA);
        if (iA <= 0) {
            numValueOf = null;
        }
        String string = numValueOf != null ? numValueOf.toString() : null;
        d0 d0VarC = this.a.c(jSONObject != null ? jSONObject.getString("osf") : null, string);
        if (!(d0VarC instanceof d0.b)) {
            categoryPageViewModel$startRequest$3.invoke((Object) null);
            return;
        }
        if (jSONObject == null || (setEntrySet = jSONObject.entrySet()) == null) {
            mapE = null;
        } else {
            int iA2 = h0.a(s.m(setEntrySet));
            if (iA2 < 16) {
                iA2 = 16;
            }
            mapE = new LinkedHashMap(iA2);
            for (Map.Entry entry : setEntrySet) {
                Pair pair = new Pair(entry.getKey(), entry.getValue().toString());
                mapE.put(pair.getFirst(), pair.getSecond());
            }
        }
        if (mapE == null) {
            mapE = i0.e();
        }
        LinkedHashMap linkedHashMapM = i0.m(i0.m(((d0.b) d0VarC).a(), i0.j("dayFloorFatigue", mapE)), i0.j("dayFloorFatigue", map));
        Map mapA = string != null ? com.alibaba.global.payment.cards.d.a("dayFloorFatigue", string) : null;
        if (mapA == null) {
            mapA = i0.e();
        }
        new gx.e().c(new gx.f(7, i0.m(linkedHashMapM, mapA)), new gx.h() { // from class: com.aliexpress.android.aesearch.category.page.j
            @Override // gx.h
            public final void c(gx.g gVar) {
                m.d(categoryPageViewModel$startRequest$3, this, str, gVar);
            }
        });
    }

    @NotNull
    public String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1985249750") ? (String) iSurgeon.surgeon$dispatch("1985249750", new Object[]{this}) : "categoryPageMain";
    }

    public boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1638020697")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1638020697", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386774753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1386774753", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Nullable
    public n0 o(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565983872")) {
            return (n0) iSurgeon.surgeon$dispatch("565983872", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        return this.e.g(str);
    }
}
