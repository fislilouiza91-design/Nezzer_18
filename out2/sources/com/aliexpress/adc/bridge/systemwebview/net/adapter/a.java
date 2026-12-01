package com.aliexpress.adc.bridge.systemwebview.net.adapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public abstract void a(@NotNull String str, @Nullable Map map, @NotNull zp.a aVar, @NotNull WebResponseFuture$1 webResponseFuture$1);

    @NotNull
    public final b b(@NotNull String str, @Nullable Map<String, String> map, @NotNull zp.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "592692169")) {
            return (b) iSurgeon.surgeon$dispatch("592692169", new Object[]{this, str, map, aVar});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1037410591") ? (b) iSurgeon2.surgeon$dispatch("-1037410591", new Object[]{this, str, map, aVar}) : new b(this, str, map, aVar);
    }
}
