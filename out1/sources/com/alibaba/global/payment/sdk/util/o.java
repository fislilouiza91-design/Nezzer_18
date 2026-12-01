package com.alibaba.global.payment.sdk.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final o f11170a = new o();

    @Nullable
    public final Map<String, Object> a(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055330606")) {
            return (Map) iSurgeon.surgeon$dispatch("1055330606", new Object[]{this, str});
        }
        try {
            Object obj2 = sj.f.f15909a.b().get(str);
            kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            obj = Result.constructor-impl((Map) obj2);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Map) obj;
    }

    public final void b(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683954669")) {
            iSurgeon.surgeon$dispatch("-683954669", new Object[]{this, str, map});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(map, "cardData");
        sj.f.f15909a.b().put(str, map);
    }
}
