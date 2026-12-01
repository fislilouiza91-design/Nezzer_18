package com.aliexpress.adc.ssr.chunk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();

    @NotNull
    public static final wr.a b = new wr.a("ssrVersion");

    @Nullable
    public final String a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904049233")) {
            return (String) iSurgeon.surgeon$dispatch("-904049233", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "cacheKey");
        return b.a(str);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490383018")) {
            iSurgeon.surgeon$dispatch("-490383018", new Object[]{this, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str2, "value");
            b.b(a.a.a(str), str2);
        }
    }

    public final void c(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-928097918")) {
            iSurgeon.surgeon$dispatch("-928097918", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "cacheKey");
        kotlin.jvm.internal.i.f(str2, "value");
        b.b(str, str2);
    }
}
