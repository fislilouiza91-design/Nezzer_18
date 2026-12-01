package de0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ia.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ia.e, da.c
    @NotNull
    public final ca.h.a e(@NotNull Map<String, String> param) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225532578")) {
            return (ca.h.a) iSurgeon.surgeon$dispatch("225532578", new Object[]{this, param});
        }
        kotlin.jvm.internal.i.f(param, "param");
        return new ca.h.a("mtop.relationrecommend.aliexpressrecommend.recommend", "1.0", "AeRecommend");
    }
}
