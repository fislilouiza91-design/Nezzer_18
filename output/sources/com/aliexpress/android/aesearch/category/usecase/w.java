package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f18605a = new LinkedHashMap();

    public final void a(@NotNull String modelType, @NotNull kv1.a<? extends T> factory) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567951482")) {
            iSurgeon.surgeon$dispatch("1567951482", new Object[]{this, modelType, factory});
            return;
        }
        kotlin.jvm.internal.i.f(modelType, "modelType");
        kotlin.jvm.internal.i.f(factory, "factory");
        this.f18605a.put(modelType, factory);
    }

    @Nullable
    public final T b(@NotNull String modelType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239700950")) {
            return (T) iSurgeon.surgeon$dispatch("239700950", new Object[]{this, modelType});
        }
        kotlin.jvm.internal.i.f(modelType, "modelType");
        kv1.a aVar = (kv1.a) this.f18605a.get(modelType);
        if (aVar != null) {
            return (T) aVar.invoke();
        }
        return null;
    }
}
