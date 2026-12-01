package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final o a;
    public int b;

    public q(@NotNull o oVar) {
        kotlin.jvm.internal.i.f(oVar, "seam");
        this.a = oVar;
        this.b = 1;
    }

    public static void a(q qVar, int i, com.aliexpress.android.aesearch.category.module.content.o oVar, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298808472")) {
            iSurgeon.surgeon$dispatch("-298808472", new Object[]{qVar, Integer.valueOf(i), oVar, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(qVar, "this$0");
        if (gVar instanceof gx.g.b) {
            qVar.b = i;
        }
        oVar.c(gVar);
    }

    public final void b(Map<String, String> map, int i, gx.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731675242")) {
            iSurgeon.surgeon$dispatch("1731675242", new Object[]{this, map, Integer.valueOf(i), hVar});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put("page", String.valueOf(i));
        this.a.a(new gx.f(3, linkedHashMap), hVar);
    }

    public final void c(@NotNull Map<String, String> map, @NotNull gx.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-430299443")) {
            iSurgeon.surgeon$dispatch("-430299443", new Object[]{this, map, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(map, "feedParams");
        this.b = 1;
        b(map, 1, hVar);
    }

    public final void d(@NotNull Map map, @NotNull final com.aliexpress.android.aesearch.category.module.content.o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879620846")) {
            iSurgeon.surgeon$dispatch("-1879620846", new Object[]{this, map, oVar});
            return;
        }
        kotlin.jvm.internal.i.f(map, "feedParams");
        final int i = this.b + 1;
        b(map, i, new gx.h() { // from class: com.aliexpress.android.aesearch.category.usecase.p
            @Override // gx.h
            public final void c(gx.g gVar) {
                q.a(this.a, i, oVar, gVar);
            }
        });
    }
}
