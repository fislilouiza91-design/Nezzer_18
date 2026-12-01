package com.aliexpress.component.ahe.view.widgets;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ReplacementSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;
    public final int c = c1.c.a(7.5f);

    public c(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(@NotNull Canvas canvas, @Nullable CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058728132")) {
            iSurgeon.surgeon$dispatch("2058728132", new Object[]{this, canvas, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), paint});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        kotlin.jvm.internal.i.f(paint, "paint");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        paint.setColor(this.a);
        float f2 = i5;
        canvas.drawRect(f, f2 - this.c, f + getSize(paint, charSequence, i, i2, null), f2, paint);
        paint.setColor(this.b);
        canvas.drawText(charSequence, i, i2, f, i4, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NotNull Paint paint, @Nullable CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444302340")) {
            return ((Integer) iSurgeon.surgeon$dispatch("444302340", new Object[]{this, paint, charSequence, Integer.valueOf(i), Integer.valueOf(i2), fontMetricsInt})).intValue();
        }
        kotlin.jvm.internal.i.f(paint, "paint");
        return Math.round(paint.measureText(charSequence, i, i2));
    }
}
