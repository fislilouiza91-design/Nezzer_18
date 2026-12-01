package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements View.OnAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161397766")) {
            iSurgeon.surgeon$dispatch("1161397766", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "v");
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.h.c(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464740093")) {
            iSurgeon.surgeon$dispatch("-464740093", new Object[]{this, view});
        } else {
            kotlin.jvm.internal.i.f(view, "v");
        }
    }
}
