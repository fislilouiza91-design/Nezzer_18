package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RapidFilterDelegate$callbacks$1 a;

    @NotNull
    public final RapidFilterDelegate$callbacks$2 b;

    @NotNull
    public final RapidFilterDelegate$callbacks$3 c;

    public f(@NotNull RapidFilterDelegate$callbacks$1 rapidFilterDelegate$callbacks$1, @NotNull RapidFilterDelegate$callbacks$2 rapidFilterDelegate$callbacks$2, @NotNull RapidFilterDelegate$callbacks$3 rapidFilterDelegate$callbacks$3) {
        this.a = rapidFilterDelegate$callbacks$1;
        this.b = rapidFilterDelegate$callbacks$2;
        this.c = rapidFilterDelegate$callbacks$3;
    }

    @NotNull
    public final kv1.a<l> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1046200812") ? (kv1.a) iSurgeon.surgeon$dispatch("-1046200812", new Object[]{this}) : this.c;
    }

    @NotNull
    public final kv1.l<n00.a, l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "267702173") ? (kv1.l) iSurgeon.surgeon$dispatch("267702173", new Object[]{this}) : this.b;
    }

    @NotNull
    public final kv1.l<d00.d, l> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-783154152") ? (kv1.l) iSurgeon.surgeon$dispatch("-783154152", new Object[]{this}) : this.a;
    }
}
