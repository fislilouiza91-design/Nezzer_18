package com.aliexpress.module.cart.engine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f29357a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f29358b = new LinkedHashMap();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709446513")) {
            iSurgeon.surgeon$dispatch("-1709446513", new Object[]{this});
        } else {
            f29358b.clear();
        }
    }

    public final boolean b(@NotNull String key, @NotNull String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741398758")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-741398758", new Object[]{this, key, value})).booleanValue();
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(value, "value");
        return !kotlin.jvm.internal.i.a(f29358b.get(key), value);
    }

    public final void c(@NotNull String key, @NotNull String value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374100814")) {
            iSurgeon.surgeon$dispatch("1374100814", new Object[]{this, key, value});
            return;
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(value, "value");
        f29358b.put(key, value);
    }
}
