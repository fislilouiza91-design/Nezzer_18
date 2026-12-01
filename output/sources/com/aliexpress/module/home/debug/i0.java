package com.aliexpress.module.home.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f31242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31244c;

    public i0(@NotNull String text, @NotNull List sizes, boolean z12) {
        kotlin.jvm.internal.i.f(sizes, "sizes");
        kotlin.jvm.internal.i.f(text, "text");
        this.f31242a = sizes;
        this.f31243b = text;
        this.f31244c = z12;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-625926342") ? ((Boolean) iSurgeon.surgeon$dispatch("-625926342", new Object[]{this})).booleanValue() : this.f31244c;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<java.lang.Integer>] */
    @NotNull
    public final List<Integer> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "116283436") ? (List) iSurgeon.surgeon$dispatch("116283436", new Object[]{this}) : this.f31242a;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "954007952") ? (String) iSurgeon.surgeon$dispatch("954007952", new Object[]{this}) : this.f31243b;
    }
}
