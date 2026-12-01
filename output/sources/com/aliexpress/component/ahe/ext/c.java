package com.aliexpress.component.ahe.ext;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f25394a = new c();

    public final long a(@NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434633647")) {
            return ((Long) iSurgeon.surgeon$dispatch("-434633647", new Object[]{this, key})).longValue();
        }
        i.f(key, "key");
        return ib0.a.c().i("dx_ext_cache_time", 0L);
    }

    public final void b(long j12, @NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528309458")) {
            iSurgeon.surgeon$dispatch("-528309458", new Object[]{this, key, Long.valueOf(j12)});
        } else {
            i.f(key, "key");
            ib0.a.c().x("dx_ext_cache_time", j12);
        }
    }
}
