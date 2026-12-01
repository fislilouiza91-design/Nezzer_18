package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WeakReference<lu.b> a;

    public c(@NotNull lu.b bVar) {
        kotlin.jvm.internal.i.f(bVar, "sharedData");
        this.a = new WeakReference<>(bVar);
    }

    @Nullable
    public final lu.b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1789416138") ? (lu.b) iSurgeon.surgeon$dispatch("1789416138", new Object[]{this}) : this.a.get();
    }
}
