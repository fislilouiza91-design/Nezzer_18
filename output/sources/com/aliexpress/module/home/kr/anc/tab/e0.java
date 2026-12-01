package com.aliexpress.module.home.kr.anc.tab;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e0 implements xt.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // xt.b
    public final int a(int i12, @NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1829578263")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1829578263", new Object[]{this, view, Integer.valueOf(i12)})).intValue();
        }
        kotlin.jvm.internal.i.f(view, "view");
        return i12;
    }
}
