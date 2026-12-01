package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(@NotNull String str, @NotNull kv1.a<? extends T> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567951482")) {
            iSurgeon.surgeon$dispatch("1567951482", new Object[]{this, str, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "modelType");
        kotlin.jvm.internal.i.f(aVar, "factory");
        this.a.put(str, aVar);
    }

    @Nullable
    public final T b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239700950")) {
            return (T) iSurgeon.surgeon$dispatch("239700950", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "modelType");
        kv1.a aVar = (kv1.a) this.a.get(str);
        if (aVar != null) {
            return (T) aVar.invoke();
        }
        return null;
    }
}
