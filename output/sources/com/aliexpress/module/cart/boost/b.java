package com.aliexpress.module.cart.boost;

import android.util.SparseIntArray;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(int i12, @Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170988582")) {
            iSurgeon.surgeon$dispatch("-170988582", new Object[]{this, Integer.valueOf(i12), view});
            return;
        }
        PreInflateManager.ViewCache viewCache = PreInflateManager.f29211b;
        viewCache.d(i12, view);
        SparseIntArray sparseIntArray = PreInflateManager.f29214e;
        sparseIntArray.put(i12, sparseIntArray.get(i12, 1) - 1);
        viewCache.c(i12);
    }
}
