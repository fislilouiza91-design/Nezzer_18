package com.aliexpress.aepageflash.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f16022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Long f16023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final CacheLevelType f16024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f16025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Integer f16026e;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    @Nullable
    public final Long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "911169279") ? (Long) iSurgeon.surgeon$dispatch("911169279", new Object[]{this}) : this.f16023b;
    }

    @Nullable
    public final CacheLevelType b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-541040787") ? (CacheLevelType) iSurgeon.surgeon$dispatch("-541040787", new Object[]{this}) : this.f16024c;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "86021600") ? ((Long) iSurgeon.surgeon$dispatch("86021600", new Object[]{this})).longValue() : this.f16022a;
    }

    @Nullable
    public final Integer d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-221080499") ? (Integer) iSurgeon.surgeon$dispatch("-221080499", new Object[]{this}) : this.f16026e;
    }

    @Nullable
    public final Integer e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1425697521") ? (Integer) iSurgeon.surgeon$dispatch("1425697521", new Object[]{this}) : this.f16025d;
    }

    public final void f(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862619340")) {
            iSurgeon.surgeon$dispatch("1862619340", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.f16022a = j12;
        }
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304011360")) {
            return (String) iSurgeon.surgeon$dispatch("-304011360", new Object[]{this});
        }
        return "cacheExpires:" + this.f16023b + ", cacheLevel:" + this.f16024c + ", maxMemoryCacheSize:" + this.f16025d + ", maxDiskCacheSize:" + this.f16026e;
    }

    public a(@Nullable Long l12, @Nullable CacheLevelType cacheLevelType, @Nullable Integer num, @Nullable Integer num2) {
        this.f16023b = l12;
        this.f16024c = cacheLevelType;
        this.f16025d = num;
        this.f16026e = num2;
        this.f16022a = 10485760L;
    }

    public /* synthetic */ a(Long l12, CacheLevelType cacheLevelType, int i12) {
        this((i12 & 1) != 0 ? 15L : l12, (i12 & 2) != 0 ? CacheLevelType.JUST_MEM_CACHE : cacheLevelType, 10, 30);
    }
}
