package com.airbnb.lottie.model;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;
import androidx.credentials.d1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DocumentData {
    public final float baselineShift;

    @ColorInt
    public final int color;
    public final String fontName;
    public final Justification justification;
    public final float lineHeight;
    public final float size;

    @ColorInt
    public final int strokeColor;
    public final boolean strokeOverFill;
    public final float strokeWidth;
    public final String text;
    public final int tracking;

    public enum Justification {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public DocumentData(String str, String str2, float f12, Justification justification, int i12, float f13, float f14, @ColorInt int i13, @ColorInt int i14, float f15, boolean z12) {
        this.text = str;
        this.fontName = str2;
        this.size = f12;
        this.justification = justification;
        this.tracking = i12;
        this.lineHeight = f13;
        this.baselineShift = f14;
        this.color = i13;
        this.strokeColor = i14;
        this.strokeWidth = f15;
        this.strokeOverFill = z12;
    }

    public int hashCode() {
        int iOrdinal = ((this.justification.ordinal() + (((int) (d1.a(this.text.hashCode() * 31, 31, this.fontName) + this.size)) * 31)) * 31) + this.tracking;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.lineHeight);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.color;
    }
}
