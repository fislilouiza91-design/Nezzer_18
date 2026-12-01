package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e1 a(int i12, int i13, int i14, int i15, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196169618")) {
            return (e1) iSurgeon.surgeon$dispatch("196169618", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Boolean.valueOf(z12)});
        }
        if (z12) {
            i12 = i15 - i13;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i14 < 0) {
            i14 = 0;
        }
        return new e1(i12, i14);
    }
}
