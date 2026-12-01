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

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @Nullable
    public final a c;

    public c(@NotNull String str, @NotNull String str2, @Nullable a aVar) {
        i.f(str, "pageId");
        i.f(str2, "manifestKey");
        this.a = str;
        this.b = str2;
        this.c = aVar;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739160206")) {
            return (String) iSurgeon.surgeon$dispatch("1739160206", new Object[]{this});
        }
        return this.a + '_' + this.b;
    }

    @Nullable
    public final a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1509795284") ? (a) iSurgeon.surgeon$dispatch("-1509795284", new Object[]{this}) : this.c;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820469416") ? (String) iSurgeon.surgeon$dispatch("1820469416", new Object[]{this}) : this.b;
    }

    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463200648") ? (String) iSurgeon.surgeon$dispatch("1463200648", new Object[]{this}) : this.a;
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
        return i.a(this.a, cVar.a) && i.a(this.b, cVar.b) && i.a(this.c, cVar.c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222062742")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1222062742", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.a.hashCode() * 31, 31, this.b);
        a aVar = this.c;
        return iA + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037318106")) {
            return (String) iSurgeon.surgeon$dispatch("1037318106", new Object[]{this});
        }
        return "RequestPage(pageId=" + this.a + ", manifestKey=" + this.b + ", jsServiceFetcher=" + this.c + ')';
    }
}
