package com.aliexpress.component.ahe.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends ImageSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779186114")) {
            iSurgeon.surgeon$dispatch("779186114", new Object[]{this, canvas, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), paint});
            return;
        }
        try {
            Drawable drawable = getDrawable();
            drawable.getBounds();
            float f2 = (((i5 - i3) - drawable.getBounds().bottom) / 2) + i3;
            canvas.save();
            canvas.translate(f, f2);
            drawable.draw(canvas);
            canvas.restore();
        } catch (Exception unused) {
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000727098")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2000727098", new Object[]{this, paint, charSequence, Integer.valueOf(i), Integer.valueOf(i2), fontMetricsInt})).intValue();
        }
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            try {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f = fontMetrics.top - fontMetrics.ascent;
                float f2 = fontMetrics.bottom - fontMetrics.descent;
                int iHeight = bounds.height();
                float f3 = fontMetrics.descent;
                float f4 = f3 - ((f3 - fontMetrics.ascent) / 2.0f);
                float f5 = f4 - (iHeight / 2);
                float f6 = f4 + (iHeight / 2);
                fontMetricsInt.ascent = (int) f5;
                fontMetricsInt.top = (int) (f5 + f);
                fontMetricsInt.descent = (int) f6;
                fontMetricsInt.bottom = (int) (f6 + f2);
            } catch (Exception unused) {
            }
        }
        return bounds.right;
    }
}
