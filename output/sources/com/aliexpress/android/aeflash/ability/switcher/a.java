package com.aliexpress.android.aeflash.ability.switcher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f17354a = new a();

    @NotNull
    public final String a(@NotNull String key, @NotNull String defaultValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612864159")) {
            return (String) iSurgeon.surgeon$dispatch("612864159", new Object[]{this, "ae_sre_switcher", key, defaultValue});
        }
        i.f(key, "key");
        i.f(defaultValue, "defaultValue");
        return d.f17359a.a(key, b.f17355a.b(key, defaultValue));
    }
}
