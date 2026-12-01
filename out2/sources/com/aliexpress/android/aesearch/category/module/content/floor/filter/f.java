package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.v;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final v a = new v();

    public f(int i) {
    }

    public final void a(@NotNull hx.d dVar, int i, @NotNull String str, @Nullable JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546202107")) {
            iSurgeon.surgeon$dispatch("1546202107", new Object[]{this, dVar, Integer.valueOf(i), str, jSONObject, Boolean.valueOf(z)});
            return;
        }
        i.f(dVar, "item");
        i.f(str, "categoryId");
        v.a aVarB = this.a.b(dVar, i, str, jSONObject, z);
        try {
            ke.i.F("Page_Category_MainPage", aVarB.b(), aVarB.a());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b(@NotNull hx.d dVar, int i, @NotNull String str, @Nullable JSONObject jSONObject, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990794163")) {
            iSurgeon.surgeon$dispatch("-1990794163", new Object[]{this, dVar, Integer.valueOf(i), str, jSONObject, Boolean.valueOf(z)});
            return;
        }
        i.f(str, "categoryId");
        v.a aVarC = this.a.c(dVar, i, str, jSONObject, z);
        try {
            ke.i.f("Page_Category_MainPage", aVarC.b(), aVarC.a());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
