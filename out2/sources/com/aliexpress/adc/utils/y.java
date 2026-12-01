package com.aliexpress.adc.utils;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final <T extends v0> T a(@NotNull Fragment fragment, @NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214126995")) {
            return (T) iSurgeon.surgeon$dispatch("-214126995", new Object[]{fragment, cls});
        }
        kotlin.jvm.internal.i.f(fragment, "<this>");
        if (fragment.isDetached() || !fragment.isAdded()) {
            return null;
        }
        return (T) new z0(fragment).a(cls);
    }
}
