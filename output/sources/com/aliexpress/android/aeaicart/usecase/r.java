package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f17218a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f17219b = new LinkedHashMap();

    public final boolean a(@NotNull String str, @NotNull String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201962092")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1201962092", new Object[]{this, str, value})).booleanValue();
        }
        kotlin.jvm.internal.i.f(value, "value");
        return !kotlin.jvm.internal.i.a(f17219b.get(str), value);
    }

    public final void b(@NotNull String key, @NotNull String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664579272")) {
            iSurgeon.surgeon$dispatch("664579272", new Object[]{this, key, value});
            return;
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(value, "value");
        f17219b.put(key, value);
    }
}
