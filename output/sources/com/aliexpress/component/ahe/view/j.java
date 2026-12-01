package com.aliexpress.component.ahe.view;

import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends BitmapDrawable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public Drawable f25615a;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1075398610")) {
            iSurgeon.surgeon$dispatch("1075398610", new Object[]{this, canvas});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        Drawable drawable = this.f25615a;
        if (drawable == null) {
            return;
        }
        drawable.draw(canvas);
    }

    public final void setDrawable(@NotNull Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376874103")) {
            iSurgeon.surgeon$dispatch("1376874103", new Object[]{this, drawable});
        } else {
            kotlin.jvm.internal.i.f(drawable, "drawable");
            this.f25615a = drawable;
        }
    }
}
