package com.aliexpress.android.aesearch.category.module.promisebar;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.o0;
import hx.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/promisebar/c;", "Ley/a;", "<init>", "()V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class c extends ey.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String b = "category_promise_bar";

    @NotNull
    public final o0 c = new o0();

    @NotNull
    public final j N0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1984722862") ? (j) iSurgeon.surgeon$dispatch("-1984722862", new Object[]{this, jSONObject}) : this.c.a(jSONObject);
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "858830956") ? (String) iSurgeon.surgeon$dispatch("858830956", new Object[]{this}) : this.b;
    }
}
