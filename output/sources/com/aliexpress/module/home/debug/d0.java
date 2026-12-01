package com.aliexpress.module.home.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31214d;

    public d0(@NotNull String str, @NotNull String str2, @NotNull String str3, long j12) {
        this.f31211a = str;
        this.f31212b = str2;
        this.f31213c = str3;
        this.f31214d = j12;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1127026977") ? (String) iSurgeon.surgeon$dispatch("-1127026977", new Object[]{this}) : this.f31213c;
    }

    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "819310983") ? (String) iSurgeon.surgeon$dispatch("819310983", new Object[]{this}) : this.f31211a;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1069210816") ? ((Long) iSurgeon.surgeon$dispatch("1069210816", new Object[]{this})).longValue() : this.f31214d;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "851103418") ? (String) iSurgeon.surgeon$dispatch("851103418", new Object[]{this}) : this.f31212b;
    }
}
