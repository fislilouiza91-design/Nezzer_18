package com.aliexpress.adc.cache.upr.config;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f15460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final a f15462c;

    public c(@NotNull String pageId, @NotNull String manifestKey, @Nullable a aVar) {
        i.f(pageId, "pageId");
        i.f(manifestKey, "manifestKey");
        this.f15460a = pageId;
        this.f15461b = manifestKey;
        this.f15462c = aVar;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739160206")) {
            return (String) iSurgeon.surgeon$dispatch("1739160206", new Object[]{this});
        }
        return this.f15460a + '_' + this.f15461b;
    }

    @Nullable
    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1509795284") ? (a) iSurgeon.surgeon$dispatch("-1509795284", new Object[]{this}) : this.f15462c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820469416") ? (String) iSurgeon.surgeon$dispatch("1820469416", new Object[]{this}) : this.f15461b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463200648") ? (String) iSurgeon.surgeon$dispatch("1463200648", new Object[]{this}) : this.f15460a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695135309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-695135309", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f15460a, cVar.f15460a) && i.a(this.f15461b, cVar.f15461b) && i.a(this.f15462c, cVar.f15462c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222062742")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1222062742", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.f15460a.hashCode() * 31, 31, this.f15461b);
        a aVar = this.f15462c;
        return iA + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037318106")) {
            return (String) iSurgeon.surgeon$dispatch("1037318106", new Object[]{this});
        }
        return "RequestPage(pageId=" + this.f15460a + ", manifestKey=" + this.f15461b + ", jsServiceFetcher=" + this.f15462c + ')';
    }
}
