package com.aliexpress.component.ahe.view.ai.multitext;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends ReplacementSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;
    public Typeface c;
    public int d;
    public int e;
    public int f;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-676333438") ? ((Integer) iSurgeon.surgeon$dispatch("-676333438", new Object[]{this})).intValue() : this.f;
    }

    public final void b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035198112")) {
            iSurgeon.surgeon$dispatch("-1035198112", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.f = i;
        }
    }

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267566979")) {
            iSurgeon.surgeon$dispatch("-267566979", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e = i;
        }
    }

    public final void d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136355901")) {
            iSurgeon.surgeon$dispatch("-2136355901", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d = i;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649268203")) {
            iSurgeon.surgeon$dispatch("649268203", new Object[]{this, canvas, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), paint});
            return;
        }
        Typeface typeface = paint.getTypeface();
        float textSize = paint.getTextSize();
        int color = paint.getColor();
        Typeface typeface2 = this.c;
        if (typeface2 != null) {
            paint.setTypeface(typeface2);
        }
        int i6 = this.d;
        if (i6 > 0) {
            paint.setTextSize(i6);
        }
        int i7 = this.e;
        if (i7 != 0) {
            paint.setColor(i7);
        }
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.drawText(charSequence, i, i2, f, (i4 - (((((i4 + fontMetricsInt.descent) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2))) + this.f, paint);
        paint.setTypeface(typeface);
        paint.setTextSize(textSize);
        paint.setColor(color);
    }

    public final void e(Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269379407")) {
            iSurgeon.surgeon$dispatch("1269379407", new Object[]{this, typeface});
        } else {
            this.c = typeface;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360743485")) {
            return ((Integer) iSurgeon.surgeon$dispatch("360743485", new Object[]{this, paint, charSequence, Integer.valueOf(i), Integer.valueOf(i2), fontMetricsInt})).intValue();
        }
        if (fontMetricsInt != null) {
            int i3 = this.b;
            fontMetricsInt.ascent = -i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = -i3;
            fontMetricsInt.bottom = 0;
        }
        return this.a;
    }
}
