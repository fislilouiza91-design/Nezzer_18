package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import androidx.core.content.ContextCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends ReplacementSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    @NotNull
    public final Paint j;

    @NotNull
    public final Paint k;

    @NotNull
    public final Paint l;

    @NotNull
    public final RectF m;

    @Nullable
    public final Drawable n;

    @Nullable
    public final Drawable o;

    @Nullable
    public LinearGradient p;
    public float q;

    public e(boolean z, @NotNull Context context) {
        this.a = z;
        float fA = com.aliexpress.service.utils.a.a(context, 19.0f);
        this.b = fA;
        this.c = com.aliexpress.service.utils.a.a(context, 12.0f);
        this.d = com.aliexpress.service.utils.a.a(context, 7.0f);
        this.e = fA / 2.0f;
        this.f = Color.parseColor("#F2F1FF");
        this.g = Color.parseColor("#F1F4FF");
        this.h = Color.parseColor("#5852FF");
        this.i = Color.parseColor("#C0C8D3");
        int color = Color.parseColor("#305DFF");
        this.j = new Paint(1);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(com.aliexpress.service.utils.a.a(context, 0.5f));
        this.k = paint;
        Paint paint2 = new Paint();
        paint2.setColor(color);
        paint2.setAntiAlias(true);
        this.l = paint2;
        this.m = new RectF();
        this.n = ContextCompat.c.b(context, 2131233881);
        this.o = ContextCompat.c.b(context, 2131233880);
        this.q = Float.MIN_VALUE;
    }

    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26104451")) {
            iSurgeon.surgeon$dispatch("26104451", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a = z;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(@NotNull Canvas canvas, @NotNull CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NotNull Paint paint) {
        float f2;
        RectF rectF;
        float f3;
        Paint paint2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899898359")) {
            iSurgeon.surgeon$dispatch("-899898359", new Object[]{this, canvas, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), paint});
            return;
        }
        i.f(canvas, "canvas");
        i.f(charSequence, AEDetailRichTextBannerItem.TYPE_TEXT);
        i.f(paint, "paint");
        float f4 = this.c;
        paint.setTextSize(f4);
        float fMeasureText = paint.measureText(charSequence, i, i2);
        float f5 = i3;
        float f6 = this.b;
        float f7 = f5 + f6;
        float f8 = this.d;
        float f9 = (2 * f8) + fMeasureText + f + f4;
        float f11 = 4;
        float f12 = f9 + f11;
        RectF rectF2 = this.m;
        rectF2.set(f, f5, f12, f7);
        boolean z = this.a;
        Paint paint3 = this.j;
        if (z) {
            if (this.p == null || f12 != this.q) {
                f2 = f11;
                f3 = f5;
                paint2 = paint3;
                rectF = rectF2;
                this.p = new LinearGradient(f, f3, f12, f7, this.f, this.g, Shader.TileMode.CLAMP);
                this.q = f12;
            } else {
                f2 = f11;
                rectF = rectF2;
                f3 = f5;
                paint2 = paint3;
            }
            paint2.setShader(this.p);
        } else {
            f2 = f11;
            rectF = rectF2;
            f3 = f5;
            paint2 = paint3;
            paint2.setShader(null);
            paint2.setColor(-1);
        }
        float f13 = this.e;
        canvas.drawRoundRect(rectF, f13, f13, paint2);
        Paint paint4 = this.k;
        paint4.setColor(this.a ? this.h : this.i);
        canvas.drawRoundRect(rectF, f13, f13, paint4);
        Drawable drawable = this.a ? this.o : this.n;
        if (drawable != null) {
            int i6 = (int) (f + f8);
            int i7 = (int) (((f6 - f4) / 2.0f) + f3);
            drawable.setBounds(i6, i7, ((int) f4) + i6, ((int) f4) + i7);
            drawable.draw(canvas);
        }
        Paint paint5 = this.l;
        paint5.setTextSize(f4);
        canvas.drawText(charSequence, i, i2, f + f8 + f4 + f2, i4, paint5);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NotNull Paint paint, @NotNull CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809085729")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1809085729", new Object[]{this, paint, charSequence, Integer.valueOf(i), Integer.valueOf(i2), fontMetricsInt})).intValue();
        }
        i.f(paint, "paint");
        i.f(charSequence, AEDetailRichTextBannerItem.TYPE_TEXT);
        float f = this.c;
        paint.setTextSize(f);
        return (((int) this.d) * 2) + ((int) paint.measureText(charSequence, i, i2)) + ((int) f);
    }
}
