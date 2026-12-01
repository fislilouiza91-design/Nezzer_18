package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final r a = new r();

    @NotNull
    public static final LinkedHashMap b = new LinkedHashMap();

    public final boolean a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201962092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1201962092", new Object[]{this, str, str2})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str2, "value");
        return !kotlin.jvm.internal.i.a(b.get(str), str2);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664579272")) {
            iSurgeon.surgeon$dispatch("664579272", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "value");
        b.put(str, str2);
    }
}
