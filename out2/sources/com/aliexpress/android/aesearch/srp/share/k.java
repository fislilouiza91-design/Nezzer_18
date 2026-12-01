package com.aliexpress.android.aesearch.srp.share;

import androidx.lifecycle.Lifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lifecycle a;

    @NotNull
    public final e b;
    public final boolean c;

    @NotNull
    public final SearchListCoordinator$buildViewSpec$1 d;

    @NotNull
    public final SearchListCoordinator$buildViewSpec$2 e;

    public k(@NotNull Lifecycle lifecycle, @NotNull e eVar, boolean z, @NotNull SearchListCoordinator$buildViewSpec$1 searchListCoordinator$buildViewSpec$1, @NotNull SearchListCoordinator$buildViewSpec$2 searchListCoordinator$buildViewSpec$2) {
        kotlin.jvm.internal.i.f(lifecycle, "lifecycle");
        kotlin.jvm.internal.i.f(eVar, "itemDelegate");
        this.a = lifecycle;
        this.b = eVar;
        this.c = z;
        this.d = searchListCoordinator$buildViewSpec$1;
        this.e = searchListCoordinator$buildViewSpec$2;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1214498815") ? ((Boolean) iSurgeon.surgeon$dispatch("-1214498815", new Object[]{this})).booleanValue() : this.c;
    }

    @NotNull
    public final e b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-944077945") ? (e) iSurgeon.surgeon$dispatch("-944077945", new Object[]{this}) : this.b;
    }

    @NotNull
    public final Lifecycle c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1166576188") ? (Lifecycle) iSurgeon.surgeon$dispatch("1166576188", new Object[]{this}) : this.a;
    }

    @NotNull
    public final kv1.a<l> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-722008442") ? (kv1.a) iSurgeon.surgeon$dispatch("-722008442", new Object[]{this}) : this.d;
    }

    @NotNull
    public final p<Integer, Boolean, l> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1069377328") ? (p) iSurgeon.surgeon$dispatch("1069377328", new Object[]{this}) : this.e;
    }
}
