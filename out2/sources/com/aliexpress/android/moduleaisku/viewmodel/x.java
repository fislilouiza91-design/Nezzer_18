package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x<T> implements androidx.lifecycle.f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final x a = new x();

    public final void onChanged(@Nullable T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339316678")) {
            iSurgeon.surgeon$dispatch("-1339316678", new Object[]{this, t});
        }
    }
}
