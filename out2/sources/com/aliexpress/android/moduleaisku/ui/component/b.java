package com.aliexpress.android.moduleaisku.ui.component;

import android.graphics.drawable.BitmapDrawable;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends DraweeSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int i;
    public final int j;

    public b(@Nullable String str, int i, int i2) {
        super(str, i, i2);
        this.i = i;
        this.j = i2;
    }

    public final void c(@Nullable BitmapDrawable bitmapDrawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713909771")) {
            iSurgeon.surgeon$dispatch("713909771", new Object[]{this, bitmapDrawable});
            return;
        }
        int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
        int i = this.j;
        d(intrinsicHeight > 0 ? (int) ((bitmapDrawable.getIntrinsicWidth() / bitmapDrawable.getIntrinsicHeight()) * i) : this.i, i);
        super.c(bitmapDrawable);
    }
}
