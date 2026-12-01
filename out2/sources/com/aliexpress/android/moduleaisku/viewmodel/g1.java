package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g1<T> implements androidx.lifecycle.f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final g1 a = new g1();

    public final void onChanged(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-853230970")) {
            iSurgeon.surgeon$dispatch("-853230970", new Object[]{this, t});
        }
    }
}
