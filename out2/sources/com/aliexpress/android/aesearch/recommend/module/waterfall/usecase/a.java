package com.aliexpress.android.aesearch.recommend.module.waterfall.usecase;

import android.content.Context;
import bz.d;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$cacheComponentsAsync$1;
import com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$loadCachedFloorData$floors$1;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.f;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    public a(@NotNull d dVar) {
        this.a = dVar;
    }

    @Nullable
    public final Object a(@NotNull Context context, @NotNull JSONArray jSONArray, @NotNull RecommendCoordinator$cacheComponentsAsync$1 recommendCoordinator$cacheComponentsAsync$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914861002")) {
            return iSurgeon.surgeon$dispatch("1914861002", new Object[]{this, context, jSONArray, recommendCoordinator$cacheComponentsAsync$1});
        }
        Object objC = f.c(q0.b, new RcmdCacheUseCase$cacheComponents$2(this, context, jSONArray, null), recommendCoordinator$cacheComponentsAsync$1);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : l.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1900613193") ? ((Boolean) iSurgeon.surgeon$dispatch("-1900613193", new Object[]{this})).booleanValue() : this.a.a();
    }

    @Nullable
    public final Object c(@NotNull Context context, @NotNull RecommendCoordinator$loadCachedFloorData$floors$1 recommendCoordinator$loadCachedFloorData$floors$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "662184001") ? iSurgeon.surgeon$dispatch("662184001", new Object[]{this, context, recommendCoordinator$loadCachedFloorData$floors$1}) : f.c(q0.b, new RcmdCacheUseCase$loadCachedFloors$2(this, context, null), recommendCoordinator$loadCachedFloorData$floors$1);
    }

    @Nullable
    public final Object d(@NotNull Context context, @NotNull SuspendLambda suspendLambda) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "4624406") ? iSurgeon.surgeon$dispatch("4624406", new Object[]{this, context, suspendLambda}) : f.c(q0.b, new RcmdCacheUseCase$loadCachedTabFloors$2(this, context, null), suspendLambda);
    }
}
