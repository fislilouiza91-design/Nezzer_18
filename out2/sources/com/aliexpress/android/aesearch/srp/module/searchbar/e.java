package com.aliexpress.android.aesearch.srp.module.searchbar;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends androidx.core.view.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040991496")) {
            iSurgeon.surgeon$dispatch("-2040991496", new Object[]{this, view, wVar});
            return;
        }
        i.f(view, "host");
        i.f(wVar, "info");
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        wVar.j("android.widget.Button");
    }
}
