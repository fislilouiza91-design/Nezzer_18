package com.aliexpress.android.aehome.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final fw.a a(@NotNull sw.c.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121341387")) {
            return (fw.a) iSurgeon.surgeon$dispatch("-1121341387", new Object[]{fVar});
        }
        kotlin.jvm.internal.i.f(fVar, "<this>");
        fw.a aVar = new fw.a(fVar.b(), fVar.c());
        aVar.d(fVar.d());
        return aVar;
    }
}
