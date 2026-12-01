package com.aliexpress.android.aesearch.category.page;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$refresh$5;
import com.aliexpress.android.aesearch.category.usecase.c0;
import com.aliexpress.android.aesearch.category.usecase.d0;
import com.aliexpress.android.aesearch.category.usecase.u0;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r implements u0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final c0 b;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.h c;

    @NotNull
    public final gx.a d;

    @NotNull
    public final mx.c e;

    public r(String str, int i) {
        str = (i & 1) != 0 ? "categoryPageMain" : str;
        c0 c0Var = new c0(0);
        com.aliexpress.android.aesearch.category.usecase.h hVar = new com.aliexpress.android.aesearch.category.usecase.h();
        gx.a aVar = new gx.a(0);
        mx.c cVar = new mx.c(null);
        kotlin.jvm.internal.i.f(str, "categoryRequest");
        this.a = str;
        this.b = c0Var;
        this.c = hVar;
        this.d = aVar;
        this.e = cVar;
    }

    public static void d(kv1.l lVar, r rVar, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127957512")) {
            iSurgeon.surgeon$dispatch("-1127957512", new Object[]{lVar, rVar, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(rVar, "this$0");
        gx.g.b bVar = gVar instanceof gx.g.b ? (gx.g.b) gVar : null;
        lVar.invoke(bVar != null ? rVar.c.a(bVar.a()) : null);
    }

    public static void e(CategorySubPageViewModel$refresh$5 categorySubPageViewModel$refresh$5, r rVar, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1464731343")) {
            iSurgeon.surgeon$dispatch("-1464731343", new Object[]{categorySubPageViewModel$refresh$5, rVar, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(rVar, "this$0");
        gx.g.b bVar = gVar instanceof gx.g.b ? (gx.g.b) gVar : null;
        categorySubPageViewModel$refresh$5.invoke(bVar != null ? rVar.c.a(bVar.a()) : null);
    }

    @Override // com.aliexpress.android.aesearch.category.usecase.u0
    public final void a(@NotNull String str, @NotNull String str2, @NotNull Map map, @NotNull Map map2, @NotNull CategorySubPageViewModel$refresh$5 categorySubPageViewModel$refresh$5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082751500")) {
            iSurgeon.surgeon$dispatch("1082751500", new Object[]{this, str, str2, map, map2, categorySubPageViewModel$refresh$5});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        kotlin.jvm.internal.i.f(map, "filterParams");
        d0 d0VarB = c0.b(this.b, this.a, str2.length() == 0 ? null : str2, com.aliexpress.android.aesearch.category.usecase.f.a.b(), f(), 16);
        if (d0VarB instanceof d0.b) {
            new gx.e().c(new gx.f(7, i0.m(i0.m(((d0.b) d0VarB).a(), i0.j("dayFloorFatigue", map2)), i0.j("dayFloorFatigue", map))), new q(categorySubPageViewModel$refresh$5, this));
        } else {
            categorySubPageViewModel$refresh$5.invoke((Object) null);
        }
    }

    @Override // com.aliexpress.android.aesearch.category.usecase.u0
    public final void b(@NotNull String str, @NotNull String str2, @NotNull final kv1.l<? super hx.b, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-727398313")) {
            iSurgeon.surgeon$dispatch("-727398313", new Object[]{this, str, str2, lVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        d0 d0VarB = c0.b(this.b, this.a, str2.length() == 0 ? null : str2, com.aliexpress.android.aesearch.category.usecase.f.a.b(), f(), 16);
        if (d0VarB instanceof d0.b) {
            new gx.e().c(new gx.f(7, ((d0.b) d0VarB).a()), new gx.h(lVar, this) { // from class: com.aliexpress.android.aesearch.category.page.p
                public final /* synthetic */ Lambda a;
                public final /* synthetic */ r b;

                {
                    this.a = (Lambda) lVar;
                    this.b = this;
                }

                @Override // gx.h
                public final void c(gx.g gVar) {
                    r.d(this.a, this.b, gVar);
                }
            });
        } else {
            lVar.invoke((Object) null);
        }
    }

    @Override // com.aliexpress.android.aesearch.category.usecase.u0
    @Nullable
    public final hx.b c(@NotNull String str, @NotNull String str2) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574018649")) {
            return (hx.b) iSurgeon.surgeon$dispatch("1574018649", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        gx.a aVar = this.d;
        String strC = aVar.c(str, str2);
        JSONObject jSONObject = null;
        if (strC != null) {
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
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 != null) {
                    String strE = aVar.e(str2);
                    if (strE != null) {
                        try {
                            obj2 = Result.constructor-impl(JSON.parseObject(strE));
                        } catch (Throwable th2) {
                            obj2 = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        jSONObject = (JSONObject) (Result.isFailure-impl(obj2) ? null : obj2);
                    }
                    hx.b bVarA = this.c.a(jSONObject2);
                    bVarA.q(jSONObject);
                    bVarA.n(jSONObject != null);
                    return bVarA;
                }
            }
        }
        return null;
    }

    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-354865534")) {
            return (String) iSurgeon.surgeon$dispatch("-354865534", new Object[]{this});
        }
        Integer numValueOf = Integer.valueOf(this.e.a());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.toString();
        }
        return null;
    }
}
