package com.aliexpress.module.cart.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l extends ViewOutlineProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(@NotNull View view, @NotNull Outline outline) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1662656652")) {
            iSurgeon.surgeon$dispatch("1662656652", new Object[]{this, view, outline});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        kotlin.jvm.internal.i.f(outline, "outline");
        int iA = com.aliexpress.service.utils.a.a(view.getContext(), 12.0f);
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight() + iA, iA);
    }
}
