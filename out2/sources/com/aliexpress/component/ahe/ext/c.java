package com.aliexpress.component.ahe.ext;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final long a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434633647")) {
            return ((Long) iSurgeon.surgeon$dispatch("-434633647", new Object[]{this, str})).longValue();
        }
        i.f(str, "key");
        return ib0.a.c().i("dx_ext_cache_time", 0L);
    }

    public final void b(long j, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528309458")) {
            iSurgeon.surgeon$dispatch("-528309458", new Object[]{this, str, Long.valueOf(j)});
        } else {
            i.f(str, "key");
            ib0.a.c().x("dx_ext_cache_time", j);
        }
    }
}
