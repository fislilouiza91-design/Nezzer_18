package com.aliexpress.module.home.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f31286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f31287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f31288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31289e;

    public x(String str, String str2, int i12, boolean z12, String message) {
        str = (i12 & 2) != 0 ? null : str;
        str2 = (i12 & 4) != 0 ? null : str2;
        boolean z13 = (i12 & 16) == 0;
        kotlin.jvm.internal.i.f(message, "message");
        this.f31285a = z12;
        this.f31286b = str;
        this.f31287c = str2;
        this.f31288d = message;
        this.f31289e = z13;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "558872972") ? (String) iSurgeon.surgeon$dispatch("558872972", new Object[]{this}) : this.f31288d;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "693241588") ? ((Boolean) iSurgeon.surgeon$dispatch("693241588", new Object[]{this})).booleanValue() : this.f31289e;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "394888220") ? ((Boolean) iSurgeon.surgeon$dispatch("394888220", new Object[]{this})).booleanValue() : this.f31285a;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "119489233") ? (String) iSurgeon.surgeon$dispatch("119489233", new Object[]{this}) : this.f31286b;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-821396560") ? (String) iSurgeon.surgeon$dispatch("-821396560", new Object[]{this}) : this.f31287c;
    }
}
