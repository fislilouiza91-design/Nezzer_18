package com.aliexpress.module.shippingmethod.v2.ui;

import android.graphics.drawable.BitmapDrawable;
import com.alibaba.felin.optional.draweetext.DraweeSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a extends DraweeSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f37203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f37204j;

    public a(@Nullable String str, int i12, int i13) {
        super(str, i12, i13);
        this.f37203i = i12;
        this.f37204j = i13;
    }

    @Override // com.alibaba.felin.optional.draweetext.DraweeSpan
    public final void c(@Nullable BitmapDrawable bitmapDrawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2077593220")) {
            iSurgeon.surgeon$dispatch("-2077593220", new Object[]{this, bitmapDrawable});
            return;
        }
        int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
        int i12 = this.f37204j;
        d(intrinsicHeight > 0 ? (int) ((bitmapDrawable.getIntrinsicWidth() / bitmapDrawable.getIntrinsicHeight()) * i12) : this.f37203i, i12);
        super.c(bitmapDrawable);
    }
}
