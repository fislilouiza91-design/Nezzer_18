package com.aliexpress.android.moduleaisku.ui.component;

import android.graphics.drawable.BitmapDrawable;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends DraweeSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f22476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f22477j;

    public b(@Nullable String str, int i12, int i13) {
        super(str, i12, i13);
        this.f22476i = i12;
        this.f22477j = i13;
    }

    @Override // com.alibaba.felin.optional.draweetext.DraweeSpan
    public final void c(@Nullable BitmapDrawable bitmapDrawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713909771")) {
            iSurgeon.surgeon$dispatch("713909771", new Object[]{this, bitmapDrawable});
            return;
        }
        int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
        int i12 = this.f22477j;
        d(intrinsicHeight > 0 ? (int) ((bitmapDrawable.getIntrinsicWidth() / bitmapDrawable.getIntrinsicHeight()) * i12) : this.f22476i, i12);
        super.c(bitmapDrawable);
    }
}
