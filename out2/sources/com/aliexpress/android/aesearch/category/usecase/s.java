package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e1 a(int i, int i2, int i3, int i4, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196169618")) {
            return (e1) iSurgeon.surgeon$dispatch("196169618", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Boolean.valueOf(z)});
        }
        if (z) {
            i = i4 - i2;
        }
        if (i < 0) {
            i = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        return new e1(i, i3);
    }
}
