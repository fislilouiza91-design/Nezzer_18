package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0<T> implements androidx.lifecycle.f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final c0 a = new c0();

    public final void onChanged(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977831900")) {
            iSurgeon.surgeon$dispatch("-977831900", new Object[]{this, t});
        }
    }
}
