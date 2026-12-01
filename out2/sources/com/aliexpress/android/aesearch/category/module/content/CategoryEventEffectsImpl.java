package com.aliexpress.android.aesearch.category.module.content;

import android.content.Context;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Result;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryEventEffectsImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final x0 b;

    @Nullable
    public final cx.c c;

    @NotNull
    public final f d;

    @NotNull
    public final CategoryContentModule$assembleEventCoordinator$effects$1 e;

    @NotNull
    public final SearchEventBus f;

    @Nullable
    public dx.c g;

    public CategoryEventEffectsImpl(@NotNull Context context, @Nullable x0 x0Var, @Nullable cx.c cVar, @NotNull f fVar, @NotNull CategoryContentModule$assembleEventCoordinator$effects$1 categoryContentModule$assembleEventCoordinator$effects$1, @NotNull SearchEventBus searchEventBus) {
        kotlin.jvm.internal.i.f(searchEventBus, "eventBus");
        this.a = context;
        this.b = x0Var;
        this.c = cVar;
        this.d = fVar;
        this.e = categoryContentModule$assembleEventCoordinator$effects$1;
        this.f = searchEventBus;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1320584017")) {
            iSurgeon.surgeon$dispatch("-1320584017", new Object[]{this});
            return;
        }
        cx.c cVar = this.c;
        if (cVar != null) {
            cVar.f();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993677350")) {
            iSurgeon.surgeon$dispatch("-1993677350", new Object[]{this});
            return;
        }
        dx.c cVar = this.g;
        if (cVar != null) {
            cVar.d();
        }
    }

    public final void c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-796419614")) {
            iSurgeon.surgeon$dispatch("-796419614", new Object[]{this, jSONObject});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("CategoryEventEffects"));
            sb.append(": ");
            sb.append("[dsa] refreshDsaList no-op (TD-DSA, 承接方缺失) params=" + jSONObject);
            System.out.println((Object) sb.toString());
        }
    }

    public final void d(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361788910")) {
            iSurgeon.surgeon$dispatch("1361788910", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "recommendParams");
        cx.c cVar = this.c;
        if (cVar != null) {
            cVar.f();
        }
        this.f.c(new xw.b(2, null, map, false), "category_page_force_refresh");
    }

    public final void e(@Nullable JSONObject jSONObject, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525629582")) {
            iSurgeon.surgeon$dispatch("-1525629582", new Object[]{this, jSONObject, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "recommendParams");
        cx.c cVar = this.c;
        if (cVar != null) {
            cVar.f();
        }
        int iIntValue = ((Number) invoke()).intValue();
        f fVar = this.d;
        fVar.W0().a(iIntValue);
        fVar.b1(new hx.k(iIntValue, jSONObject, map, 8));
    }

    public final void f(int i, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37444525")) {
            iSurgeon.surgeon$dispatch("37444525", new Object[]{this, Integer.valueOf(i), map});
        } else {
            kotlin.jvm.internal.i.f(map, "recommendParams");
            this.d.b1(new hx.k(i, null, map, 10));
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659456069")) {
            iSurgeon.surgeon$dispatch("1659456069", new Object[]{this, str});
            return;
        }
        cx.c cVar = this.c;
        if (cVar != null) {
            cVar.f();
        }
        if (str == null || w.E(str)) {
            str = null;
        }
        this.f.c(new xw.b(4, str, null, true), "category_page_force_refresh");
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242113940")) {
            iSurgeon.surgeon$dispatch("242113940", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        cx.c cVar = this.c;
        if (cVar != null) {
            cVar.f();
        }
        this.d.b1(new hx.k(((Number) invoke()).intValue(), null, null, 6));
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(this.a).z(str)));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "24493784")) {
            iSurgeon.surgeon$dispatch("24493784", new Object[]{this, jSONObject});
            return;
        }
        cx.c cVar = this.c;
        if (cVar != null) {
            cVar.i(jSONObject);
        }
    }

    public final void j(@NotNull xw.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36962061")) {
            iSurgeon.surgeon$dispatch("-36962061", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "event");
        dx.c cVar = this.g;
        if (cVar == null) {
            cVar = new dx.c(this.a, this.b, CategoryEventEffectsImpl$showPopWindow$window$1.INSTANCE);
            this.g = cVar;
        }
        cVar.j(dVar);
    }
}
