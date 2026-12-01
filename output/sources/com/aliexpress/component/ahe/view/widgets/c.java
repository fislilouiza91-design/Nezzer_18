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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25727c = c1.c.a(7.5f);

    public c(int i12, int i13) {
        this.f25725a = i12;
        this.f25726b = i13;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(@NotNull Canvas canvas, @Nullable CharSequence charSequence, int i12, int i13, float f12, int i14, int i15, int i16, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058728132")) {
            iSurgeon.surgeon$dispatch("2058728132", new Object[]{this, canvas, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f12), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), paint});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        kotlin.jvm.internal.i.f(paint, "paint");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        paint.setColor(this.f25725a);
        float f13 = i16;
        canvas.drawRect(f12, f13 - this.f25727c, f12 + getSize(paint, charSequence, i12, i13, null), f13, paint);
        paint.setColor(this.f25726b);
        canvas.drawText(charSequence, i12, i13, f12, i15, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NotNull Paint paint, @Nullable CharSequence charSequence, int i12, int i13, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444302340")) {
            return ((Integer) iSurgeon.surgeon$dispatch("444302340", new Object[]{this, paint, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), fontMetricsInt})).intValue();
        }
        kotlin.jvm.internal.i.f(paint, "paint");
        return Math.round(paint.measureText(charSequence, i12, i13));
    }
}
