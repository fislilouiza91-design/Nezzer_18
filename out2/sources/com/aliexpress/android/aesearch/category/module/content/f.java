package com.aliexpress.android.aesearch.category.module.content;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.v0;
import com.aliexpress.android.aesearch.category.usecase.w0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/f;", "Ley/a;", "<init>", "()V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class f extends ey.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String b = "searchList";

    @NotNull
    public final v0 c = new v0(0);

    @NotNull
    public final w0 d = new w0(0);

    @Nullable
    public x0 e;

    @Nullable
    public yw.a f;

    @Nullable
    public d g;

    @Nullable
    public CategoryContentModule$onCreate$1 h;

    @NotNull
    public final e0<kotlin.l> i;

    @NotNull
    public final e0 j;

    @NotNull
    public final e0<hx.n> k;

    @NotNull
    public final e0 l;

    @NotNull
    public final e0<JSONObject> m;

    @NotNull
    public final e0 n;

    @NotNull
    public final e0<hx.k> o;

    @NotNull
    public final e0 p;

    public f() {
        e0<kotlin.l> e0Var = new e0<>();
        this.i = e0Var;
        this.j = e0Var;
        e0<hx.n> e0Var2 = new e0<>();
        this.k = e0Var2;
        this.l = e0Var2;
        e0<JSONObject> e0Var3 = new e0<>();
        this.m = e0Var3;
        this.n = e0Var3;
        e0<hx.k> e0Var4 = new e0<>();
        this.o = e0Var4;
        this.p = e0Var4;
    }

    @Nullable
    public final x0 N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "582611386") ? (x0) iSurgeon.surgeon$dispatch("582611386", new Object[]{this}) : this.e;
    }

    @Nullable
    public final yw.a O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1855350262") ? (yw.a) iSurgeon.surgeon$dispatch("-1855350262", new Object[]{this}) : this.f;
    }

    @Nullable
    public final com.aliexpress.android.aesearch.category.module.content.floor.filter.c P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1339517093") ? (com.aliexpress.android.aesearch.category.module.content.floor.filter.c) iSurgeon.surgeon$dispatch("1339517093", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LiveData<kotlin.l> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1493266425") ? (LiveData) iSurgeon.surgeon$dispatch("-1493266425", new Object[]{this}) : this.j;
    }

    @NotNull
    public final LiveData<hx.n> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-330803961") ? (LiveData) iSurgeon.surgeon$dispatch("-330803961", new Object[]{this}) : this.l;
    }

    @NotNull
    public final LiveData<JSONObject> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-866951838") ? (LiveData) iSurgeon.surgeon$dispatch("-866951838", new Object[]{this}) : this.n;
    }

    @NotNull
    public final LiveData<hx.k> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-328327788") ? (LiveData) iSurgeon.surgeon$dispatch("-328327788", new Object[]{this}) : this.p;
    }

    @NotNull
    public final v0 W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "547316578") ? (v0) iSurgeon.surgeon$dispatch("547316578", new Object[]{this}) : this.c;
    }

    @NotNull
    public final w0 X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86232094") ? (w0) iSurgeon.surgeon$dispatch("86232094", new Object[]{this}) : this.d;
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "548943556")) {
            iSurgeon.surgeon$dispatch("548943556", new Object[]{this});
        } else {
            this.i.m(kotlin.l.a);
        }
    }

    public final void Z0(@NotNull hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257130033")) {
            iSurgeon.surgeon$dispatch("-1257130033", new Object[]{this, nVar});
        } else {
            kotlin.jvm.internal.i.f(nVar, "pkg");
            this.k.m(nVar);
        }
    }

    public final void a1(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782533258")) {
            iSurgeon.surgeon$dispatch("1782533258", new Object[]{this, jSONObject});
        } else {
            this.m.m(jSONObject);
        }
    }

    public final void b1(@NotNull hx.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1205485424")) {
            iSurgeon.surgeon$dispatch("-1205485424", new Object[]{this, kVar});
        } else {
            this.o.m(kVar);
        }
    }

    public final void c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032017281")) {
            iSurgeon.surgeon$dispatch("2032017281", new Object[]{this});
            return;
        }
        CategoryContentModule$onCreate$1 categoryContentModule$onCreate$1 = this.h;
        if (categoryContentModule$onCreate$1 != null) {
            categoryContentModule$onCreate$1.invoke();
        }
    }

    public final void d1(@Nullable x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1126135876")) {
            iSurgeon.surgeon$dispatch("1126135876", new Object[]{this, x0Var});
        } else {
            this.e = x0Var;
        }
    }

    public final void e1(@Nullable yw.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391471552")) {
            iSurgeon.surgeon$dispatch("1391471552", new Object[]{this, aVar});
        } else {
            this.f = aVar;
        }
    }

    public final void f1(@Nullable CategoryContentModule$onCreate$1 categoryContentModule$onCreate$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-97858617")) {
            iSurgeon.surgeon$dispatch("-97858617", new Object[]{this, categoryContentModule$onCreate$1});
        } else {
            this.h = categoryContentModule$onCreate$1;
        }
    }

    public final void g1(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295462013")) {
            iSurgeon.surgeon$dispatch("295462013", new Object[]{this, dVar});
        } else {
            this.g = dVar;
        }
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1890647642") ? (String) iSurgeon.surgeon$dispatch("-1890647642", new Object[]{this}) : this.b;
    }
}
