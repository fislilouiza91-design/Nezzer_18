package com.aliexpress.android.placeorder.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.repo.j;
import com.aliexpress.android.placeorder.types.AsyncRefreshParams;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$3;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.placeorder.repo.b a;

    public a(@NotNull com.aliexpress.android.placeorder.repo.b bVar) {
        i.f(bVar, "repository");
        this.a = bVar;
    }

    public final void a(@NotNull AsyncRefreshParams asyncRefreshParams, @NotNull l<? super Result<j<JSONObject>>, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958179866")) {
            iSurgeon.surgeon$dispatch("1958179866", new Object[]{this, asyncRefreshParams, lVar});
        } else {
            i.f(asyncRefreshParams, "params");
            this.a.f(asyncRefreshParams, lVar);
        }
    }

    public final void b(@NotNull AsyncRefreshParams asyncRefreshParams, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$1 placeOrderViewModel$handleAsyncRefreshStream$1, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$2 placeOrderViewModel$handleAsyncRefreshStream$2, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$3 placeOrderViewModel$handleAsyncRefreshStream$3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714472186")) {
            iSurgeon.surgeon$dispatch("-714472186", new Object[]{this, asyncRefreshParams, placeOrderViewModel$handleAsyncRefreshStream$1, placeOrderViewModel$handleAsyncRefreshStream$2, placeOrderViewModel$handleAsyncRefreshStream$3});
        } else {
            i.f(asyncRefreshParams, "params");
            this.a.e(asyncRefreshParams, placeOrderViewModel$handleAsyncRefreshStream$1, placeOrderViewModel$handleAsyncRefreshStream$2, placeOrderViewModel$handleAsyncRefreshStream$3);
        }
    }
}
