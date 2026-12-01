package com.aliexpress.aepageflash.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long a;

    @Nullable
    public final Long b;

    @Nullable
    public final CacheLevelType c;

    @Nullable
    public final Integer d;

    @Nullable
    public final Integer e;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    @Nullable
    public final Long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "911169279") ? (Long) iSurgeon.surgeon$dispatch("911169279", new Object[]{this}) : this.b;
    }

    @Nullable
    public final CacheLevelType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-541040787") ? (CacheLevelType) iSurgeon.surgeon$dispatch("-541040787", new Object[]{this}) : this.c;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86021600") ? ((Long) iSurgeon.surgeon$dispatch("86021600", new Object[]{this})).longValue() : this.a;
    }

    @Nullable
    public final Integer d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-221080499") ? (Integer) iSurgeon.surgeon$dispatch("-221080499", new Object[]{this}) : this.e;
    }

    @Nullable
    public final Integer e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425697521") ? (Integer) iSurgeon.surgeon$dispatch("1425697521", new Object[]{this}) : this.d;
    }

    public final void f(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862619340")) {
            iSurgeon.surgeon$dispatch("1862619340", new Object[]{this, Long.valueOf(j)});
        } else {
            this.a = j;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304011360")) {
            return (String) iSurgeon.surgeon$dispatch("-304011360", new Object[]{this});
        }
        return "cacheExpires:" + this.b + ", cacheLevel:" + this.c + ", maxMemoryCacheSize:" + this.d + ", maxDiskCacheSize:" + this.e;
    }

    public a(@Nullable Long l, @Nullable CacheLevelType cacheLevelType, @Nullable Integer num, @Nullable Integer num2) {
        this.b = l;
        this.c = cacheLevelType;
        this.d = num;
        this.e = num2;
        this.a = 10485760L;
    }

    public /* synthetic */ a(Long l, CacheLevelType cacheLevelType, int i) {
        this((i & 1) != 0 ? 15L : l, (i & 2) != 0 ? CacheLevelType.JUST_MEM_CACHE : cacheLevelType, 10, 30);
    }
}
