package h6;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends ReplacementSpan {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f13667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f13673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f13676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f13677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f13678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13679m;

    public g(Integer num, int[] iArr, int i10, int i11, int i12, int i13, int i14, int[] iArr2, int i15, int i16, int i17, int i18) {
        this.f13667a = iArr;
        this.f13668b = i10;
        this.f13669c = i11;
        this.f13670d = i12;
        this.f13671e = i13;
        this.f13672f = i14;
        this.f13673g = iArr2;
        this.f13674h = i15;
        this.f13675i = i16;
        this.f13676j = i17;
        this.f13677k = i18;
        this.f13678l = num;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1516616571") ? ((Integer) iSurgeon.surgeon$dispatch("-1516616571", new Object[]{this})).intValue() : f6.a.i(this.f13667a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x008b  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        int iA;
        int[] iArr;
        int i15;
        int i16;
        int iK;
        int i17;
        int iG;
        int i18;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828088982")) {
            iSurgeon.surgeon$dispatch("1828088982", new Object[]{this, canvas, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(f10), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), paint});
            return;
        }
        canvas.save();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "780480340")) {
            iA = ((Integer) iSurgeon2.surgeon$dispatch("780480340", new Object[]{this, paint, charSequence, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        } else if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i[] iVarArr = (i[]) spanned.getSpans(i10, i11, i.class);
            if (iVarArr == null || iVarArr.length <= 0) {
                k[] kVarArr = (k[]) spanned.getSpans(i10, i11, k.class);
                if (kVarArr == null || kVarArr.length <= 0) {
                    j[] jVarArr = (j[]) spanned.getSpans(i10, i11, j.class);
                    if (jVarArr == null || jVarArr.length <= 0) {
                        iA = 0;
                    } else {
                        iA = jVarArr[0].a(paint);
                    }
                } else {
                    iA = kVarArr[0].a(paint);
                }
            } else {
                iA = iVarArr[0].a(paint);
            }
        } else {
            iA = 0;
        }
        if (iA != 0) {
            canvas.translate(0.0f, iA);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        boolean zIsAntiAlias = paint.isAntiAlias();
        paint.setAntiAlias(true);
        int[] iArr2 = this.f13667a;
        int[] iArr3 = this.f13673g;
        int i19 = this.f13677k;
        int i20 = this.f13675i;
        int i21 = this.f13676j;
        int i22 = this.f13674h;
        int i23 = this.f13672f;
        if (i23 != 0) {
            int color = paint.getColor();
            paint.setColor(i23);
            iArr = iArr2;
            float fMax = f10 - Math.max(0, i22);
            float f11 = i13;
            float f12 = f11 + fontMetrics.ascent;
            ISurgeon iSurgeon3 = $surgeonFlag;
            float fIntValue = (f12 - ((InstrumentAPI.support(iSurgeon3, "831671923") ? ((Integer) iSurgeon3.surgeon$dispatch("831671923", new Object[]{this})).intValue() : f6.a.k(iArr)) / 2.0f)) - Math.max(0, i21);
            float fMax2 = f10 + this.f13679m + Math.max(0, i20);
            float f13 = f11 + fontMetrics.descent;
            ISurgeon iSurgeon4 = $surgeonFlag;
            f6.a.c(canvas, paint, new RectF(fMax, fIntValue, fMax2, ((InstrumentAPI.support(iSurgeon4, "-2139663447") ? ((Integer) iSurgeon4.surgeon$dispatch("-2139663447", new Object[]{this})).intValue() : f6.a.g(iArr)) / 2.0f) + f13 + Math.max(0, i19)), iArr3);
            paint.setColor(color);
        } else {
            iArr = iArr2;
            i20 = i20;
            i21 = i21;
            i22 = i22;
        }
        int color2 = paint.getColor();
        Integer num = this.f13678l;
        if (num != null) {
            paint.setColor(num.intValue());
        }
        float f14 = i13;
        int[] iArr4 = iArr;
        canvas.drawText(charSequence, i10, i11, f10 + a(), f14, paint);
        paint.setColor(color2);
        ISurgeon iSurgeon5 = $surgeonFlag;
        int iIntValue = InstrumentAPI.support(iSurgeon5, "1201973406") ? ((Integer) iSurgeon5.surgeon$dispatch("1201973406", new Object[]{this})).intValue() : f6.a.e(iArr4);
        if (iIntValue > 0) {
            float strokeWidth = paint.getStrokeWidth();
            int color3 = paint.getColor();
            PathEffect pathEffect = paint.getPathEffect();
            paint.setStrokeWidth(iIntValue);
            paint.setColor(this.f13668b);
            if (this.f13669c != 1 || (i18 = this.f13670d) <= 0) {
                i15 = 0;
            } else {
                i15 = 0;
                paint.setPathEffect(new DashPathEffect(new float[]{i18, this.f13671e}, 0.0f));
            }
            float fA = (a() / 2.0f) + (f10 - Math.max(i15, i22));
            float f15 = f14 + fontMetrics.ascent;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "831671923")) {
                i16 = 0;
                iK = ((Integer) iSurgeon6.surgeon$dispatch("831671923", new Object[]{this})).intValue();
            } else {
                i16 = 0;
                iK = f6.a.k(iArr4);
            }
            float fMax3 = (f15 - (iK / 2.0f)) - Math.max(i16, i21);
            float fMax4 = f10 + this.f13679m + Math.max(i16, i20);
            ISurgeon iSurgeon7 = $surgeonFlag;
            float fIntValue2 = fMax4 - ((InstrumentAPI.support(iSurgeon7, "1871627002") ? ((Integer) iSurgeon7.surgeon$dispatch("1871627002", new Object[]{this})).intValue() : f6.a.j(iArr4)) / 2.0f);
            float f16 = f14 + fontMetrics.descent;
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-2139663447")) {
                i17 = 0;
                iG = ((Integer) iSurgeon8.surgeon$dispatch("-2139663447", new Object[]{this})).intValue();
            } else {
                i17 = 0;
                iG = f6.a.g(iArr4);
            }
            f6.a.d(canvas, paint, new RectF(fA, fMax3, fIntValue2, (iG / 2.0f) + f16 + Math.max(i17, i19)), iArr3, iArr4);
            paint.setStrokeWidth(strokeWidth);
            paint.setColor(color3);
            paint.setPathEffect(pathEffect);
        }
        paint.setAntiAlias(zIsAntiAlias);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591660402")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1591660402", new Object[]{this, paint, charSequence, Integer.valueOf(i10), Integer.valueOf(i11), fontMetricsInt})).intValue();
        }
        int iA = a() + ((int) paint.measureText(charSequence, i10, i11));
        ISurgeon iSurgeon2 = $surgeonFlag;
        int iIntValue = (InstrumentAPI.support(iSurgeon2, "1871627002") ? ((Integer) iSurgeon2.surgeon$dispatch("1871627002", new Object[]{this})).intValue() : f6.a.j(this.f13667a)) + iA;
        this.f13679m = iIntValue;
        return iIntValue;
    }
}
