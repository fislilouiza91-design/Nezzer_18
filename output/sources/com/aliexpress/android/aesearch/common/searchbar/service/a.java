package com.aliexpress.android.aesearch.common.searchbar.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final mz.b f18835a;

    public a(@NotNull mz.b hostCallback) {
        i.f(hostCallback, "hostCallback");
        this.f18835a = hostCallback;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2088476235") ? ((Boolean) iSurgeon.surgeon$dispatch("-2088476235", new Object[]{this})).booleanValue() : this.f18835a.a();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1351501491") ? ((Boolean) iSurgeon.surgeon$dispatch("1351501491", new Object[]{this})).booleanValue() : this.f18835a.e();
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1231550424") ? ((Boolean) iSurgeon.surgeon$dispatch("1231550424", new Object[]{this})).booleanValue() : this.f18835a.d();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1530518075") ? ((Boolean) iSurgeon.surgeon$dispatch("1530518075", new Object[]{this})).booleanValue() : this.f18835a.b();
    }

    public final boolean e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1768130688") ? ((Boolean) iSurgeon.surgeon$dispatch("-1768130688", new Object[]{this, str})).booleanValue() : this.f18835a.c(str);
    }
}
