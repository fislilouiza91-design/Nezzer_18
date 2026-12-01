package com.aliexpress.adc.ui.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.d;
import com.facebook.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();
    public static long b;

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1840345443")) {
            iSurgeon.surgeon$dispatch("1840345443", new Object[]{this, str});
        } else {
            d.c("StagePerfLog", m.a(System.currentTimeMillis(), b, androidx.appcompat.view.a.a("stage: ", str, ", cost: ")));
            b = System.currentTimeMillis();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1344747282")) {
            iSurgeon.surgeon$dispatch("1344747282", new Object[]{this});
        } else {
            b = System.currentTimeMillis();
        }
    }
}
