package com.aliexpress.module.home.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31293b;

    public z(@NotNull String str, @NotNull String content) {
        kotlin.jvm.internal.i.f(content, "content");
        this.f31292a = str;
        this.f31293b = content;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1767531911") ? (String) iSurgeon.surgeon$dispatch("1767531911", new Object[]{this}) : this.f31293b;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "217272819") ? (String) iSurgeon.surgeon$dispatch("217272819", new Object[]{this}) : this.f31292a;
    }
}
