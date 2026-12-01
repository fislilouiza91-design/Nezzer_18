package com.aliexpress.android.moduleaidetail.ui.foldabletitle;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends ImageSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(@NotNull Canvas canvas, @Nullable CharSequence charSequence, int i12, int i13, float f12, int i14, int i15, int i16, @NotNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-299688597")) {
            iSurgeon.surgeon$dispatch("-299688597", new Object[]{this, canvas, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f12), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), paint});
            return;
        }
        i.f(canvas, "canvas");
        i.f(paint, "paint");
        Drawable drawable = getDrawable();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i17 = ((((fontMetricsInt.ascent + i15) + i15) + fontMetricsInt.descent) / 2) - (drawable.getBounds().bottom / 2);
        canvas.save();
        canvas.translate(f12, i17);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(@NotNull Paint paint, @Nullable CharSequence charSequence, int i12, int i13, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923555139")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1923555139", new Object[]{this, paint, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), fontMetricsInt})).intValue();
        }
        i.f(paint, "paint");
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i14 = bounds.bottom - bounds.top;
            int i15 = fontMetricsInt2.descent;
            int i16 = fontMetricsInt2.ascent;
            int i17 = i15 - i16;
            if (i14 > i17) {
                int i18 = (i14 - i17) / 2;
                int i19 = i16 - i18;
                fontMetricsInt.ascent = i19;
                fontMetricsInt.top = i19;
                int i22 = i15 + i18;
                fontMetricsInt.descent = i22;
                fontMetricsInt.bottom = i22;
            } else {
                fontMetricsInt.ascent = i16;
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.descent = i15;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
            }
        }
        return bounds.right;
    }
}
