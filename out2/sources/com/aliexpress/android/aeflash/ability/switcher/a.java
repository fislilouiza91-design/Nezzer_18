package com.aliexpress.android.aeflash.ability.switcher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public final String a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "612864159")) {
            return (String) iSurgeon.surgeon$dispatch("612864159", new Object[]{this, "ae_sre_switcher", str, str2});
        }
        i.f(str, "key");
        i.f(str2, "defaultValue");
        return d.a.a(str, b.a.b(str, str2));
    }
}
