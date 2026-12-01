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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Typeface f25579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25582f;

    public a(int i12, int i13) {
        this.f25577a = i12;
        this.f25578b = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-676333438") ? ((Integer) iSurgeon.surgeon$dispatch("-676333438", new Object[]{this})).intValue() : this.f25582f;
    }

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035198112")) {
            iSurgeon.surgeon$dispatch("-1035198112", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25582f = i12;
        }
    }

    public final void c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267566979")) {
            iSurgeon.surgeon$dispatch("-267566979", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25581e = i12;
        }
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136355901")) {
            iSurgeon.surgeon$dispatch("-2136355901", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25580d = i12;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i12, int i13, float f12, int i14, int i15, int i16, @NonNull Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "649268203")) {
            iSurgeon.surgeon$dispatch("649268203", new Object[]{this, canvas, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Float.valueOf(f12), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), paint});
            return;
        }
        Typeface typeface = paint.getTypeface();
        float textSize = paint.getTextSize();
        int color = paint.getColor();
        Typeface typeface2 = this.f25579c;
        if (typeface2 != null) {
            paint.setTypeface(typeface2);
        }
        int i17 = this.f25580d;
        if (i17 > 0) {
            paint.setTextSize(i17);
        }
        int i18 = this.f25581e;
        if (i18 != 0) {
            paint.setColor(i18);
        }
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.drawText(charSequence, i12, i13, f12, (i15 - (((((i15 + fontMetricsInt.descent) + i15) + fontMetricsInt.ascent) / 2) - ((i16 + i14) / 2))) + this.f25582f, paint);
        paint.setTypeface(typeface);
        paint.setTextSize(textSize);
        paint.setColor(color);
    }

    public final void e(Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269379407")) {
            iSurgeon.surgeon$dispatch("1269379407", new Object[]{this, typeface});
        } else {
            this.f25579c = typeface;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i12, int i13, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360743485")) {
            return ((Integer) iSurgeon.surgeon$dispatch("360743485", new Object[]{this, paint, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), fontMetricsInt})).intValue();
        }
        if (fontMetricsInt != null) {
            int i14 = this.f25578b;
            fontMetricsInt.ascent = -i14;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = -i14;
            fontMetricsInt.bottom = 0;
        }
        return this.f25577a;
    }
}
